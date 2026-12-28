package org.aspose.diagram;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/**
 * Internal class ISFParser – parses Ink Serialized Format (ISF) streams.
 */
class ISFParser {
    private static final double DEVICE_UNITS_TO_PDF_POINTS = 72.0 / 2540.0; // HIMETRIC to PDF points
    private final BinaryReader _reader;
    private Hashtable _guidTable = new Hashtable();

    ISFParser(InputStream stream) {
        _reader = new BinaryReader(stream);
    }

    InkObject parse() {
        InkObject inkObject = new InkObject();

        // 1. Read version number (must be 0 for ISF 1.0)
        int version = readMultiByteEncodedInt();
        if (version != 0) {
            throw new DiagramException("Unsupported ISF version. Only version 1.0 (0) is supported.");
        }

        // 2. Read size of stream (from next field to end)
        long streamSize = readMultiByteEncodedLong();

        // 3. Read global ink properties
        inkObject.setGlobalProperties(readGlobalInkProperties());

        // 4. Read local properties (strokes and other local data)
        inkObject.setStrokes(readLocalProperties());

        for (Stroke stroke : inkObject.getStrokes()) {
            if (inkObject.getGlobalProperties().getDrawingAttributesTable().size() > 0 &&
                stroke.getDrawingAttributesIndex() < inkObject.getGlobalProperties().getDrawingAttributesTable().size()) {
                stroke.setAttributes(inkObject.getGlobalProperties().getDrawingAttributesTable()
                        .get(stroke.getDrawingAttributesIndex()));
            } else {
                stroke.setAttributes(new DrawingAttributes());
            }
        }

        return inkObject;
    }

    private GlobalProperties readGlobalInkProperties() {
        GlobalProperties properties = new GlobalProperties();

        // Read until we encounter the first stroke or end of global properties
        while (true) {
            int tag = readMultiByteEncodedInt();

            // Check if this is a local property tag (like stroke)
            if (isLocalPropertyTag(tag)) {
                // Put the tag back so the local properties reader can handle it
                putTagBack(tag);
                break;
            }

            switch (tag) {
                case TAG_GUID_TABLE:
                    _guidTable = readGuidTable();
                    break;

                case TAG_INK_SPACE_RECT:
                    properties.setInkSpaceRectangle(readInkSpaceRectangle());
                    break;

                case TAG_DRAW_ATTRS_BLOCK:
                    DrawingAttributes block = readDrawingAttributesBlock();
                    properties.getDrawingAttributesTable().add(block);
                    break;

                case TAG_DRAW_ATTRS_TABLE:
                    properties.setDrawingAttributesTable(readDrawingAttributesTable());
                    break;

                case TAG_STROKE_DESC_TABLE:
                    properties.setStrokeDescriptorTable(readStrokeDescriptorTable());
                    break;

                case TAG_TRANSFORM_TABLE:
                    properties.setTransformTable(readTransformTable());
                    break;

                case TAG_METRIC_TABLE:
                    properties.setMetricTable(readMetricTable());
                    break;

                case TAG_HIMETRIC_SIZE:
                    properties.setHimetricSize(readHimetricSize());
                    break;

                case TAG_STROKE_IDS:
                    properties.setStrokeIds(readStrokeIds());
                    break;

                default:
                    // Custom global property
                    if (tag >= CUSTOM_GUID_BASE_INDEX) {
                        int guidIndex = tag - CUSTOM_GUID_BASE_INDEX;
                        Guid propertyGuid;
                        if (!_guidTable.containsKey(guidIndex)) {
                            int size = readMultiByteEncodedInt();
                            _reader.getBaseStream().seek(size, SeekOrigin.Current);
                        } else {
                            propertyGuid = (Guid) _guidTable.get(guidIndex);
                            int size = readMultiByteEncodedInt();
                            byte[] data = _reader.readBytes(size);
                            properties.getCustomProperties().add(new CustomProperty(propertyGuid.getUuid(), data));
                        }
                    } else {
                        int size = readMultiByteEncodedInt();
                        _reader.getBaseStream().seek(size, SeekOrigin.Current);
                        // Known global property (not implemented in this example)
                    }
                    break;
            }
        }

        return properties;
    }

    private List<Stroke> readLocalProperties() {
        List<Stroke> strokes = new ArrayList<Stroke>();
        int currentDrawingAttrIndex = 0;
        int currentStrokeDescIndex = 0;
        int currentTransformIndex = 0;
        int currentMetricIndex = 0;

        while (_reader.getBaseStream().getPosition() < _reader.getBaseStream().getLength()) {
            int tag = readMultiByteEncodedInt();

            switch (tag) {
                case TAG_DIDX:
                    currentDrawingAttrIndex = readMultiByteEncodedInt();
                    break;

                case TAG_SIDX:
                    currentStrokeDescIndex = readMultiByteEncodedInt();
                    break;

                case TAG_TIDX:
                    currentTransformIndex = readMultiByteEncodedInt();
                    break;

                case TAG_MIDX:
                    currentMetricIndex = readMultiByteEncodedInt();
                    break;

                case TAG_STROKE:
                    Stroke stroke = readStroke(currentStrokeDescIndex);
                    stroke.setDrawingAttributesIndex(currentDrawingAttrIndex);
                    stroke.setTransformIndex(currentTransformIndex);
                    stroke.setMetricIndex(currentMetricIndex);
                    strokes.add(stroke);
                    break;

                default:
                    // Unknown local property
                    throw new UnsupportedOperationException("Local property tag not implemented");
            }
        }

        return strokes;
    }

    private Stroke readStroke(int strokeDescriptorIndex) {
        Stroke stroke = new Stroke();
        int strokeSize = readMultiByteEncodedInt();
        long strokeEndPos = _reader.getBaseStream().getPosition() + strokeSize;

        stroke.setPointCount(readMultiByteEncodedInt());

        // Read point data (X, Y)
        stroke.setXCoordinates(readCompressedCoordinates(stroke.getPointCount()));
        stroke.setYCoordinates(readCompressedCoordinates(stroke.getPointCount()));

        for (int i = 0; i < stroke.getPointCount(); i++) {
            stroke.getPoints().add(new PointInk(
                    stroke.getXCoordinates().get(i) * DEVICE_UNITS_TO_PDF_POINTS,
                    stroke.getYCoordinates().get(i) * DEVICE_UNITS_TO_PDF_POINTS));
        }

        // Read stroke properties if any
        while (_reader.getBaseStream().getPosition() < strokeEndPos) {
            int propertyTag = readMultiByteEncodedInt();
            int propertySize = readMultiByteEncodedInt();
            byte[] propertyData = _reader.readBytes(propertySize);
            stroke.getProperties().add(new StrokeProperty(propertyTag, propertyData));
        }

        _reader.getBaseStream().seek(strokeEndPos, SeekOrigin.Begin);
        return stroke;
    }

    private Hashtable readGuidTable() {
        Hashtable table = new Hashtable();
        int tableSize = readMultiByteEncodedInt();
        int guidCount = tableSize / 16; // Each GUID is 16 bytes

        for (int i = 0; i < guidCount; i++) {
            byte[] guidBytes = _reader.readBytes(16);
            Guid guid = new Guid(guidBytes);
            table.put(i + CUSTOM_GUID_BASE_INDEX, guid);
        }

        return table;
    }

    private RectangleInk readInkSpaceRectangle() {
        int left = readMultiByteEncodedSignedInt();
        int top = readMultiByteEncodedSignedInt();
        int right = readMultiByteEncodedSignedInt();
        int bottom = readMultiByteEncodedSignedInt();
        return new RectangleInk(left, top, right, bottom);
    }

    private DrawingAttributes readDrawingAttributesBlock() {
        int blockSize = readMultiByteEncodedInt();
        long blockEndPos = _reader.getBaseStream().getPosition() + blockSize;

        List<DrawingAttribute> attributes = new ArrayList<DrawingAttribute>();

        while (_reader.getBaseStream().getPosition() < blockEndPos) {
            int propertyTag = _reader.readByte();

            switch (propertyTag) {
                case TAG_COLORREF:
                    byte[] colorBytes = _reader.readBytes(4);
                    attributes.add(new DrawingAttribute(propertyTag,
                            BitConverter.toInt32(colorBytes, 0)));
                    break;
                case TAG_PEN_WIDTH:
                    attributes.add(new DrawingAttribute(propertyTag, readFloat()));
                    break;
                case TAG_PEN_HEIGHT:
                    attributes.add(new DrawingAttribute(propertyTag, readFloat()));
                    break;
                case TAG_PEN_TIP:
                    attributes.add(new DrawingAttribute(propertyTag,
                            (int) _reader.readByte()));
                    break;
                case TAG_DRAWING_FLAGS:
                    attributes.add(new DrawingAttribute(propertyTag, readMultiByteEncodedInt()));
                    break;
                case 0x48:
                    colorBytes = _reader.readBytes(4);
                    attributes.add(new DrawingAttribute(propertyTag,
                            BitConverter.toInt32(colorBytes, 0)));
                    break;
                case 0x90:
                    attributes.add(new DrawingAttribute(propertyTag,
                            (int) _reader.readByte()));
                    break;
                case 0x45:
                    attributes.add(new DrawingAttribute(propertyTag, readMultiByteEncodedInt()));
                    break;
                case 0x46:
                    attributes.add(new DrawingAttribute(propertyTag, readMultiByteEncodedInt()));
                    break;
                default:
                    int size = readMultiByteEncodedInt();
                    byte[] data = _reader.readBytes(size);
                    attributes.add(new DrawingAttribute(propertyTag, data));
                    break;
            }
        }

        _reader.getBaseStream().seek(blockEndPos, SeekOrigin.Begin);
        return DrawingAttributes.fromTagList(attributes);
    }

    private List<DrawingAttributes> readDrawingAttributesTable() {
        List<DrawingAttributes> table = new ArrayList<DrawingAttributes>();
        int tableSize = readMultiByteEncodedInt();
        long tableEndPos = _reader.getBaseStream().getPosition() + tableSize;

        while (_reader.getBaseStream().getPosition() < tableEndPos) {
            table.add(readDrawingAttributesBlock());
        }

        _reader.getBaseStream().seek(tableEndPos, SeekOrigin.Begin);
        return table;
    }

    private List<StrokeDescriptorBlock> readStrokeDescriptorTable() {
        List<StrokeDescriptorBlock> table = new ArrayList<StrokeDescriptorBlock>();
        int tableSize = readMultiByteEncodedInt();
        long tableEndPos = _reader.getBaseStream().getPosition() + tableSize;

        while (_reader.getBaseStream().getPosition() < tableEndPos) {
            int blockSize = readMultiByteEncodedInt();
            StrokeDescriptorBlock block = new StrokeDescriptorBlock();

            if (blockSize > 0) {
                long blockEndPos = _reader.getBaseStream().getPosition() + blockSize;

                int nextTag = peekNextTag();
                if (nextTag == TAG_NO_X) {
                    readMultiByteEncodedInt(); // consume
                    block.setHasXData(false);
                }

                nextTag = peekNextTag();
                if (nextTag == TAG_NO_Y) {
                    readMultiByteEncodedInt(); // consume
                    block.setHasYData(false);
                }

                while (_reader.getBaseStream().getPosition() < blockEndPos) {
                    int tag = peekNextTag();

                    if (tag == TAG_BUTTONS) {
                        readMultiByteEncodedInt(); // consume
                        block.setButtonCount(readMultiByteEncodedInt());

                        for (int i = 0; i < block.getButtonCount(); i++) {
                            int buttonTag = readMultiByteEncodedInt();
                            block.getButtonTags().add(buttonTag);
                        }
                    } else if (tag == TAG_STROKE_PROPERTY_LIST) {
                        readMultiByteEncodedInt(); // consume

                        while (_reader.getBaseStream().getPosition() < blockEndPos) {
                            int propertyTag = readMultiByteEncodedInt();
                            block.getStrokePropertyTags().add(propertyTag);
                        }
                    } else {
                        int propertyTag = readMultiByteEncodedInt();
                        block.getPacketProperties().add(propertyTag);
                    }
                }
            }

            table.add(block);
        }

        _reader.getBaseStream().seek(tableEndPos, SeekOrigin.Begin);
        return table;
    }

    private List<TransformBlock> readTransformTable() {
        List<TransformBlock> table = new ArrayList<TransformBlock>();
        int tableSize = readMultiByteEncodedInt();
        long tableEndPos = _reader.getBaseStream().getPosition() + tableSize;

        while (_reader.getBaseStream().getPosition() < tableEndPos) {
            int tag = readMultiByteEncodedInt();
            TransformBlock block = new TransformBlock();
            block.setTag(tag);
            switch (tag) {
                case TAG_TRANSFORM:
                    block.setM11(readFloat());
                    block.setM12(readFloat());
                    block.setM21(readFloat());
                    block.setM22(readFloat());
                    block.setDX(readFloat());
                    block.setDY(readFloat());
                    break;
                case TAG_TRANSFORM_ISOTROPIC_SCALE:
                    float value = readFloat();
                    block.setM11(value);
                    block.setM22(value);
                    break;
                case TAG_TRANSFORM_ANISOTROPIC_SCALE:
                    block.setM11(readFloat());
                    block.setM22(readFloat());
                    break;
                case TAG_TRANSFORM_ROTATE:
                    block.setAngle(readMultiByteEncodedInt() / 100f);
                    break;
                case TAG_TRANSFORM_TRANSLATE:
                    block.setDX(readFloat());
                    block.setDY(readFloat());
                    break;
                case TAG_TRANSFORM_SCALE_AND_TRANSLATE:
                    block.setM11(readFloat());
                    block.setM22(readFloat());
                    block.setDX(readFloat());
                    block.setDY(readFloat());
                    break;
                default:
                    throw new DiagramException("Unknown transform tag");
            }
            table.add(block);
        }

        _reader.getBaseStream().seek(tableEndPos, SeekOrigin.Begin);
        return table;
    }

    private List<MetricBlock> readMetricTable() {
        List<MetricBlock> table = new ArrayList<MetricBlock>();
        int tableSize = readMultiByteEncodedInt();
        long tableEndPos = _reader.getBaseStream().getPosition() + tableSize;

        while (_reader.getBaseStream().getPosition() < tableEndPos) {
            int blockSize = readMultiByteEncodedInt();
            MetricBlock block = new MetricBlock();
            long blockEndPos = _reader.getBaseStream().getPosition() + blockSize;

            while (_reader.getBaseStream().getPosition() < blockEndPos) {
                int propertyTag = readMultiByteEncodedInt();
                int entrySize = readMultiByteEncodedInt();
                MetricBlockEntry entry = new MetricBlockEntry();
                entry.setPropertyTag(propertyTag);
                entry.setLogicalMin(readMultiByteEncodedSignedInt());
                entry.setLogicalMax(readMultiByteEncodedSignedInt());
                entry.setUnits(_reader.readByte());
                entry.setResolution(readFloat());
                block.getEntries().add(entry);
            }

            table.add(block);
        }

        _reader.getBaseStream().seek(tableEndPos, SeekOrigin.Begin);
        return table;
    }

    private SizeInk readHimetricSize() {
        int size = readMultiByteEncodedInt(); // ignored
        int width = readMultiByteEncodedInt();
        int height = readMultiByteEncodedInt();
        return new SizeInk(width, height);
    }

    private List<Integer> readStrokeIds() {
        int count = readMultiByteEncodedInt();
        List<Integer> ids = new ArrayList<Integer>(count);
        for (int i = 0; i < count; i++) {
            ids.add(readMultiByteEncodedInt());
        }
        return ids;
    }

    private List<Integer> readCompressedCoordinates(int count) {
        List<Integer> coordinates = new ArrayList<Integer>(count);
        byte compressionType = _reader.readByte();

        if ((compressionType & 0xc0) == 0x00) { // PACKET_BIT_PACK
            int cBits = compressionType & 0x1f;
            boolean isDeltaDelta = (compressionType & 0x20) != 0;
            int totalBits = cBits * count;
            int totalBytes = (totalBits + 7) / 8;
            byte[] packed = _reader.readBytes(totalBytes);
            BitReader bitReader = new BitReader(packed);

            if (isDeltaDelta) {
                int x0 = readMultiByteEncodedInt();
                int dx = readSignedBits(bitReader, cBits);
                coordinates.add(x0);
                coordinates.add(x0 + dx);
                for (int i = 2; i < count; i++) {
                    int ddx = readSignedBits(bitReader, cBits);
                    int xi = 2 * coordinates.get(i - 1) - coordinates.get(i - 2) + ddx;
                    coordinates.add(xi);
                }
            } else {
                for (int i = 0; i < count; i++) {
                    coordinates.add(readSignedBits(bitReader, cBits));
                }
            }
        } else {
            throw new DiagramException("Unsupported compression type");
        }

        return coordinates;
    }

    private int readSignedBits(BitReader bitReader, int bitCount) {
        int raw = bitReader.readBits(bitCount);
        if ((raw & (1 << (bitCount - 1))) != 0) {
            raw |= (-1 << bitCount);
        }
        return raw;
    }

    private int readMultiByteEncodedInt() {
        int result = 0;
        int shift = 0;
        byte b;
        do {
            b = _reader.readByte();
            result |= (b & 0x7F) << shift;
            shift += 7;
        } while ((b & 0x80) != 0);
        return result;
    }

    private int readMultiByteEncodedSignedInt() {
        int unsignedValue = readMultiByteEncodedInt();
        boolean isNegative = (unsignedValue & 1) != 0;
        int absoluteValue = unsignedValue >> 1;
        return isNegative ? -absoluteValue : absoluteValue;
    }

    private long readMultiByteEncodedLong() {
        long result = 0;
        int shift = 0;
        byte b;
        do {
            b = _reader.readByte();
            result |= ((long) (b & 0x7F)) << shift;
            shift += 7;
        } while ((b & 0x80) != 0);
        return result;
    }

    private float readFloat() {
        byte[] bytes = _reader.readBytes(4);
        return BitConverter.toSingle(bytes, 0);
    }

    private int peekNextTag() {
        long currentPos = _reader.getBaseStream().getPosition();
        int tag = readMultiByteEncodedInt();
        _reader.getBaseStream().seek(currentPos, SeekOrigin.Begin);
        return tag;
    }

    private void putTagBack(int tag) {
        // Simplified implementation: move back one byte
        long target = _reader.getBaseStream().getPosition() - 1;
        _reader.getBaseStream().seek(target, SeekOrigin.Begin);
    }

    private boolean isLocalPropertyTag(int tag) {
        return tag == TAG_STROKE || tag == TAG_DIDX || tag == TAG_SIDX ||
               tag == TAG_TIDX || tag == TAG_MIDX;
    }

    // Constants from the specification
    private static final int TAG_INK_SPACE_RECT = 0;
    private static final int TAG_GUID_TABLE = 1;
    private static final int TAG_DRAW_ATTRS_TABLE = 2;
    private static final int TAG_DRAW_ATTRS_BLOCK = 3;
    private static final int TAG_STROKE_DESC_TABLE = 4;
    private static final int TAG_STROKE_DESC_BLOCK = 5;
    private static final int TAG_BUTTONS = 6;
    private static final int TAG_NO_X = 7;
    private static final int TAG_NO_Y = 8;
    private static final int TAG_DIDX = 9;
    private static final int TAG_STROKE = 10;
    private static final int TAG_STROKE_PROPERTY_LIST = 11;
    private static final int TAG_POINT_PROPERTY = 12;
    private static final int TAG_SIDX = 13;
    private static final int TAG_TRANSFORM_TABLE = 15;
    private static final int TAG_TRANSFORM = 16;
    private static final int TAG_TRANSFORM_ISOTROPIC_SCALE = 17;
    private static final int TAG_TRANSFORM_ANISOTROPIC_SCALE = 18;
    private static final int TAG_TRANSFORM_ROTATE = 19;
    private static final int TAG_TRANSFORM_TRANSLATE = 20;
    private static final int TAG_TRANSFORM_SCALE_AND_TRANSLATE = 21;
    private static final int TAG_TIDX = 23;
    private static final int TAG_METRIC_TABLE = 24;
    private static final int TAG_METRIC_BLOCK = 25;
    private static final int TAG_MIDX = 26;
    private static final int TAG_PEN_WIDTH = 19;
    private static final int TAG_COLORREF = 18;
    static final int TAG_PEN_HEIGHT = 20;
    static final int TAG_PEN_TIP = 21;
    static final int TAG_DRAWING_FLAGS = 22;
    private static final int TAG_PERSISTENT_FORMAT = 28;
    private static final int TAG_HIMETRIC_SIZE = 29;
    private static final int TAG_STROKE_IDS = 30;
    private static final int CUSTOM_GUID_BASE_INDEX = 100;
    private static final int MAX_BAB_INDEX = 47;
    private static final int DEFAULT_BAB_INDEX = 0;
}
