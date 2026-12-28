package org.aspose.diagram;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Hashtable;

/**
 * Contains a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data,
 * such as Windows metafile, bitmap, or OLE data.
 */
public class ForeignData {

    // Private fields
    private int m_ForeignType = ForeignType.UNDEFINED;
    private int m_ObjectType = ObjectType.UNDEFINED;
    private int m_ShowAsIcon = ShareConst.BOOL_DEFAULT;
    private double m_ObjectWidth = ShareConst.DOUBLE_DEFAULT;
    private double m_ObjectHeight = ShareConst.DOUBLE_DEFAULT;
    private int m_MappingMode = ShareConst.INT_DEFAULT;
    private double m_ExtentX = ShareConst.DOUBLE_DEFAULT;
    private double m_ExtentY = ShareConst.DOUBLE_DEFAULT;
    private int m_CompressionType = CompressionType.NO;
    private double m_CompressionLevel = 0;
    private String m_relid;
    private Hashtable m_relMap = new Hashtable();
    private byte[] m_Value;
    private byte[] m_vsdxValue;
    private byte[] m_ImageData;
    private byte[] m_ObjectData; // for uncompress shape data
    private Node m_Node;
    private FileSystem m_CompoundFile;
    private boolean m_IsLoadingVsd = false;
    private boolean m_IsNotDoc = false;

    // Internal fields
    private int m_oleFileType = FileFormatType.UNKNOWN;
    private String m_objectSourceFullName;
    private InkObject m_InkObjectData;

    // for reading vsdx
    ForeignData() {
    }

    ForeignData(Node parent) {
        this.m_Node = new ForeignDataNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DGConst.ForeignDataConst.FOREIGN_DATA;
    }

    String getRelID() {
        return this.m_relid;
    }

    void setRelID(String value) {
        this.m_relid = value;
    }

    Hashtable getRelMap() {
        return this.m_relMap;
    }

    void setRelMap(Hashtable value) {
        this.m_relMap = value;
    }

    /**
     * Represents image of ole object as byte array.
     *
     * @return image of ole object as byte array.
     */
    public byte[] getImageData() {
        return this.m_ImageData;
    }

    /**
     * Sets the image of ole object as byte array.
     *
     * @param value the new image data.
     */
    public void setImageData(byte[] value) {
        this.m_ImageData = value;
    }
    
    byte[] getVsdxValue()
    {
    	return this.m_vsdxValue;
    }

    /**
     * Represents inkobject of ink.
     */
    InkObject getInkObjectData() {
        return this.m_InkObjectData;
    }

    void setInkObjectData(InkObject value) {
        this.m_InkObjectData = value;
    }

    /**
     * Represents embedded ole object data as byte array.
     *
     * @return embedded ole object data as byte array.
     */
    public byte[] getObjectData() {
        return this.m_ObjectData;
    }

    /**
     * Sets the embedded ole object data as byte array.
     *
     * @param value the new object data.
     */
    public void setObjectData(byte[] value) {
        this.m_ObjectData = value;
        if (this.m_ObjectData != null) {
            setInternalVsdxValue(this.m_ObjectData);
            try (MemoryStream ms = new MemoryStream(this.m_ObjectData)) {
                FileFormatInfo info = FileFormatUtil.detectFileFormat(ms);
                if (!this.m_IsNotDoc) {
                    setInnerFileFormatType(info.getFileFormatType());
                }
                String extension = FileFormatUtil.fileFormatToExtension(this.getInnerFileFormatType(), ".bin");
                if (getObjectSourceFullName() != null) {
                    int index = getObjectSourceFullName().indexOf('.');
                    if (index != -1) {
                        setObjectSourceFullName(getObjectSourceFullName().substring(0, index) + extension);
                    }
                }
            } catch (Exception e) {
            }
        }
    }

    /**
     * Data type.
     *
     * @return data type.
     */
    public int getForeignType() {
        return this.m_ForeignType;
    }

    /**
     * Sets the foreign type.
     *
     * @param value the new foreign type.
     */
    public void setForeignType(int value) {
        this.m_ForeignType = value;
    }

    /**
     * If the ForeignType attribute is "Object", the ForeignData element must also have an
     * ObjectType attribute.
     *
     * @return if the ForeignType attribute is "Object", the ForeignData element must also have an ObjectType attribute.
     */
    public int getObjectType() {
        return this.m_ObjectType;
    }

    /**
     * Sets the object type.
     *
     * @param value the new object type.
     */
    public void setObjectType(int value) {
        this.m_ObjectType = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is an OLE2 embedded object.
     *
     * @return this attribute is only meaningful if the foreign data is an OLE2 embedded object.
     */
    public int getShowAsIcon() {
        return this.m_ShowAsIcon;
    }

    /**
     * Sets the show as icon.
     *
     * @param value the new show as icon.
     */
    public void setShowAsIcon(int value) {
        this.m_ShowAsIcon = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is an OLE2 embedded object. The value
     * expresses the width of the object in page units.
     *
     * @return this attribute is only meaningful if the foreign data is an OLE2 embedded object. The value expresses the width of the object in page units.
     */
    public double getObjectWidth() {
        return this.m_ObjectWidth;
    }

    /**
     * Sets the object width.
     *
     * @param value the new object width.
     */
    public void setObjectWidth(double value) {
        this.m_ObjectWidth = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is an OLE2 embedded object. The value
     * expresses the height of the object in page units.
     *
     * @return this attribute is only meaningful if the foreign data is an OLE2 embedded object. The value expresses the height of the object in page units.
     */
    public double getObjectHeight() {
        return this.m_ObjectHeight;
    }

    /**
     * Sets the object height.
     *
     * @param value the new object height.
     */
    public void setObjectHeight(double value) {
        this.m_ObjectHeight = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is a metafile. The value indicates the
     * metafile mapping mode.
     *
     * @return this attribute is only meaningful if the foreign data is a metafile. The value indicates the metafile mapping mode.
     */
    public int getMappingMode() {
        return this.m_MappingMode;
    }

    /**
     * Sets the mapping mode.
     *
     * @param value the new mapping mode.
     */
    public void setMappingMode(int value) {
        this.m_MappingMode = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is a metafile. The value indicates the
     * horizontal extent of the metafile.
     *
     * @return this attribute is only meaningful if the foreign data is a metafile. The value indicates the horizontal extent of the metafile.
     */
    public double getExtentX() {
        return this.m_ExtentX;
    }

    /**
     * Sets the extent x.
     *
     * @param value the new extent x.
     */
    public void setExtentX(double value) {
        this.m_ExtentX = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is a metafile. The value indicates the
     * vertical extent of the metafile.
     *
     * @return this attribute is only meaningful if the foreign data is a metafile. The value indicates the vertical extent of the metafile.
     */
    public double getExtentY() {
        return this.m_ExtentY;
    }

    /**
     * Sets the extent y.
     *
     * @param value the new extent y.
     */
    public void setExtentY(double value) {
        this.m_ExtentY = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is a raster-based foreign object, such
     * as a DIB, JPG, PNG, TIFF, or GIF file. The value indicates the type of compression applied
     * to the file.
     *
     * @return this attribute is only meaningful if the foreign data is a raster-based foreign object, such as a DIB, JPG, PNG, TIFF, or GIF file. The value indicates the type of compression applied to the file.
     */
    public int getCompressionType() {
        return this.m_CompressionType;
    }

    /**
     * Sets the compression type.
     *
     * @param value the new compression type.
     */
    public void setCompressionType(int value) {
        this.m_CompressionType = value;
    }

    /**
     * This attribute is only meaningful if the foreign data is a raster-based foreign object, such
     * as a DIB, JPG, PNG, TIFF, or GIF file. The value indicates the level of compression applied
     * to the file. Compression level is measured in hundreds of a percent.
     *
     * @return this attribute is only meaningful if the foreign data is a raster-based foreign object, such as a DIB, JPG, PNG, TIFF, or GIF file. The value indicates the level of compression applied to the file. Compression level is measured in hundreds of a percent.
     */
    public double getCompressionLevel() {
        return this.m_CompressionLevel;
    }

    /**
     * Sets the compression level.
     *
     * @param value the new compression level.
     */
    public void setCompressionLevel(double value) {
        this.m_CompressionLevel = value;
    }

    /**
     * Contains a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data,
     * such as Windows metafile, bitmap, or OLE data.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     */
    public byte[] getValue() {
        return this.m_Value;
    }

    /**
     * Sets a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     *
     * @param value the new MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     */
    public void setValue(byte[] value) {
        this.m_Value = value;
        setPictureData();
    }

    /**
     * Gets and sets the file type of the embedded ole object data.
     */
    int getInnerFileFormatType() {
        initSettings();
        return this.m_oleFileType;
    }

    void setInnerFileFormatType(int value) {
        this.m_oleFileType = value;
    }

    /**
     * Returns the source full name of the source file for the linked OLE object.
     * Only supports setting the source full name when the file type is OleFileType.Unknown.
     * Such as wav file ,avi file..etc..
     *
     * @return the source full name of the source file for the linked OLE object. Only supports setting the source full name when the file type is OleFileType.Unknown. Such as wav file ,avi file..etc..
     */
    public String getObjectSourceFullName() {
        return this.m_objectSourceFullName;
    }

    /**
     * Sets the source full name of the source file for the linked OLE object. Only supports setting the source full name when the file type is OleFileType.Unknown. Such as wav file ,avi file..etc..
     *
     * @param value the new source full name of the source file for the linked OLE object. Only supports setting the source full name when the file type is OleFileType.Unknown. Such as wav file ,avi file..etc..
     */
    public void setObjectSourceFullName(String value) {
        this.m_objectSourceFullName = value;
    }
    
    
    boolean isNotDoc() {
        return this.m_IsNotDoc;
    }

    // ------------------------------------------------------------------------
    // Additional methods
    // ------------------------------------------------------------------------
    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_ForeignType == ForeignType.UNDEFINED &&
               m_ObjectType == ObjectType.UNDEFINED &&
               m_ShowAsIcon == ShareConst.BOOL_DEFAULT &&
               m_ObjectWidth == ShareConst.DOUBLE_DEFAULT &&
               m_ObjectHeight == ShareConst.DOUBLE_DEFAULT &&
               m_MappingMode == ShareConst.INT_DEFAULT &&
               m_ExtentX == ShareConst.DOUBLE_DEFAULT &&
               m_ExtentY == ShareConst.DOUBLE_DEFAULT &&
               m_CompressionType == CompressionType.NO &&
               m_CompressionLevel == 0 &&
               m_Value == null;
    }

    private byte[] toOle10NativeData() {
        if (this.getObjectSourceFullName() == null || this.getObjectSourceFullName().isEmpty()) {
            if (this.m_ObjectData == null || this.m_ObjectData.length == 0) {
                return new byte[0];
            }
            int length = this.m_ObjectData.length;
            byte[] data = new byte[length + 4];
            System.arraycopy(ByteBuffer.allocate(4).putInt(length).array(), 0, data, 0, 4);
            System.arraycopy(this.m_ObjectData, 0, data, 4, this.m_ObjectData.length);
            return data;
        } else {
            String sourceName = this.getObjectSourceFullName();
            int index = sourceName.lastIndexOf('\\');
            String fileName1 = sourceName.substring(index + 1);

            byte[] byteFileName1 = fileName1.getBytes(Charset.defaultCharset());
            byte[] byteSourceName = sourceName.getBytes(Charset.defaultCharset());
            int length = byteSourceName.length * 2 + byteFileName1.length + 19 + this.m_ObjectData.length;
            byte[] data = new byte[length + 4];

            System.arraycopy(ByteBuffer.allocate(4).putInt(length).array(), 0, data, 0, 4);
            int pos = 4;
            data[pos] = 2;
            pos += 2;

            System.arraycopy(byteFileName1, 0, data, pos, byteFileName1.length);
            pos += byteFileName1.length + 1;

            System.arraycopy(byteSourceName, 0, data, pos, byteSourceName.length);
            pos += byteSourceName.length + 1;

            data[pos + 2] = 3;
            pos += 4;
            System.arraycopy(ByteBuffer.allocate(4).putInt(byteSourceName.length + 1).array(), 0, data, pos, 4);
            pos += 4;

            System.arraycopy(byteSourceName, 0, data, pos, byteSourceName.length);
            pos += byteSourceName.length + 1;

            System.arraycopy(ByteBuffer.allocate(4).putInt(this.m_ObjectData.length).array(), 0, data, pos, 4);
            pos += 4;

            System.arraycopy(this.m_ObjectData, 0, data, pos, this.m_ObjectData.length);
            return data;
        }
    }

    private void setOle10NativeContent(MemoryStream ole10Data) {
        byte[] data = ole10Data.toArray();
        if (data.length == 0) {
            return;
        }

        int totalLength = BinUtils.readInt(data, 0);
        int header1 = BinUtils.readShort(data, 4);

        if (header1 != 2) {
            int contentLength = totalLength;
            byte[] content = new byte[contentLength];
            System.arraycopy(data, 4, content, 0, contentLength);
            this.m_ObjectData = content;
            return;
        } else {
            int pos = 6;
            int[] posHolder = new int[]{pos};
            String filename1 = readAsciizString(data, posHolder);
            pos = posHolder[0];
            this.m_objectSourceFullName = readAsciizString(data, new int[]{pos});
            pos = posHolder[0];
            pos += 8;
            skipAsciiString(data, new int[]{pos});
            if (pos >= data.length - 4) {
                return;
            }
            int contentLength = BinUtils.readInt(data, pos);
            pos += 4;

            byte[] content = new byte[contentLength];
            System.arraycopy(data, pos, content, 0, contentLength);
            this.m_ObjectData = content;
        }
    }

    void setInternalVsdxValue(byte[] value) {
        this.m_vsdxValue = new byte[value.length];
        System.arraycopy(value, 0, this.m_vsdxValue, 0, value.length);
    }

    void setInternalValue(byte[] value) {
        this.m_Value = value;
    }

    void setInternalObjectData(byte[] value) throws IOException {
        this.m_ObjectData = value;
        if (FileFormatUtil.isCompundFile(value)) {
            MemoryStream ms = new MemoryStream(value);
            FileSystem fs = new FileSystem(ms);
            FileFormatInfo info = FileFormatUtil.getFileType(null, null, fs.getRoot());
            MemoryStorage memoryStorage = fs.getRoot();
            this.m_oleFileType = info.getFileFormatType();
            switch (info.getFileFormatType()) {
                case FileFormatType.OLE10_NATIVE:
                    ms = memoryStorage.getStream("\u0001Ole10Native");
                    setOle10NativeContent(ms);
                    break;
                case FileFormatType.DOC:
                    memoryStorage.remove("\u0001Ole");
                    break;
                case FileFormatType.UNKNOWN:
                    ms = memoryStorage.getStream("CONTENTS");
                    if (ms != null) {
                        this.m_ObjectData = ms.toArray();
                    }
                    break;
                default:
                    // No action needed
                    break;
            }
        }
    }

    private void setForeignType() {
        int type = ImageUtil.getImageType(this.m_Value);
        switch (type) {
            case ImageTypeCore.BMP:
                this.setForeignType(ForeignType.BITMAP);
                break;
            case ImageTypeCore.EMF:
            case ImageTypeCore.WMF:
                this.setForeignType(ForeignType.ENH_METAFILE);
                break;
            case ImageTypeCore.JPEG:
                this.setForeignType(ForeignType.BITMAP);
                this.setCompressionType(CompressionType.JPEG);
                this.setCompressionLevel(0.05);
                break;
            case ImageTypeCore.PNG:
                this.setForeignType(ForeignType.BITMAP);
                this.setCompressionType(CompressionType.PNG);
                break;
            case ImageTypeCore.GIF:
                this.setForeignType(ForeignType.BITMAP);
                this.setCompressionType(CompressionType.GIF);
                break;
            case ImageTypeCore.TIFF:
                this.setForeignType(ForeignType.BITMAP);
                this.setCompressionType(CompressionType.TIFF);
                break;
            default:
                // No action needed
                break;
        }
    }

    private static String readAsciizString(byte[] data, int[] posHolder) {
        int pos = posHolder[0];
        int index = pos;
        boolean hasUnicode = false;
        while (true) {
            if ((data[pos] & 0xFF) > 127) {
                hasUnicode = true;
            }
            if (data[pos++] == 0) {
                break;
            }
        }
        int length = pos - index - 1;
        String result;
        if (hasUnicode) {
            result = new String(data, index, length, Charset.defaultCharset());
        } else {
            result = new String(data, index, length, StandardCharsets.US_ASCII);
        }
        posHolder[0] = pos;
        return result;
    }

    private static void skipAsciiString(byte[] data, int[] posHolder) {
        int pos = posHolder[0];
        while (true) {
            if (data[pos++] == 0) {
                break;
            }
        }
        posHolder[0] = pos;
    }

    private void copyImageData(MemoryStream olePres) {
        if (olePres.getLength() < 102) {
            return;
        }
        byte[] data = olePres.getBuffer();
        int num = 102;
        if (data[0] == (byte) 0xFF && data[1] == (byte) 0xFF && data[2] == (byte) 0xFF && data[3] == (byte) 0xFF
                && data[4] == (byte) 0x03 && data[17] == (byte) 0xFF && data[18] == (byte) 0xFF
                && data[40] == (byte) 0x01 && data[42] == (byte) 0x09 && data[102] != (byte) 0x01
                && data[106] != (byte) 0x6C) {
            num = 40; 
        }

        this.m_ImageData = new byte[(int) olePres.getLength() - num];
        byte[] test = new byte[(int) olePres.getLength() - num];
        System.arraycopy(olePres.getBuffer(), num, this.m_ImageData, 0, (int) olePres.getLength() - num);

        int j = 0;
        for (int i = 0; i < m_ImageData.length - 8; i++) {
            if ((m_ImageData[i] == 0x16 && m_ImageData[i + 1] == 0x10 && m_ImageData[i + 2] == 0x00 && m_ImageData[i + 3] == 0x00
                    && m_ImageData[i + 10] == 0x57 && m_ImageData[i + 11] == 0x4D && m_ImageData[i + 12] == 0x46 && m_ImageData[i + 13] == 0x43)
                    || (m_ImageData[i] == 0x2C && m_ImageData[i + 1] == 0x07 && m_ImageData[i + 2] == 0x00 && m_ImageData[i + 3] == 0x00)
                    || (m_ImageData[i] == 0x72 && m_ImageData[i + 1] == 0x07 && m_ImageData[i + 2] == 0x00 && m_ImageData[i + 3] == 0x00)
                    || (m_ImageData[i] != 0x0a && m_ImageData[i] != 0x0b && m_ImageData[i] != 0x12
                    && m_ImageData[i + 2] == 0x00 && m_ImageData[i + 3] == 0x00 && m_ImageData[i + 4] == 0x26
                    && m_ImageData[i + 5] == 0x06 && m_ImageData[i + 6] == 0x0F && m_ImageData[i + 7] == 0x00
                    && m_ImageData[i + 8] != 0x16)) {
                i += 44;
            }

            if (i < m_ImageData.length) {
                test[j] = m_ImageData[i];
                j++;
            }
        }

        if (test.length > 0 && test[0] != 1 && test[0] != (byte) 0xFF) {
            m_ImageData = null;
            return;
        }
        m_ImageData = new byte[test.length];
        System.arraycopy(test, 0, m_ImageData, 0, m_ImageData.length);
    }

    private void setPictureData() {
        try {
            byte[] temp = this.m_Value;
            try (MemoryStream ms = new MemoryStream(this.m_Value)) {
                if (m_Value[0] == 0x42 && m_Value[1] == 0x4D) {
                    m_Value = ImageUtil.repairBmpHeader(m_Value);
                }

                FileSystem fileSystem = new FileSystem(ms);
                MemoryStorage root = fileSystem.getRoot();
                MemoryStream OlePres = root.getStream("\u0002OlePres000");
                MemoryStream OlePresN = root.getStream("\u0002OlePres001");
                MemoryStream Ole10Native = root.getStream("\u0001Ole10Native");
                MemoryStream pkg = root.getStream("Package");
                MemoryStream o = root.getStream("\u0001CompObj");
                MemoryStream le = root.getStream("\u0001Ole");
                MemoryStream visioStream = root.getStream("VisioDocument");
                MemoryStream contents = root.getStream("CONTENTS");

                if (visioStream != null) {
                    this.m_ObjectData = visioStream.toArray();
                    return;
                }

                if (root.getStream("WordDocument") != null) {
                    MemoryStream word = root.getStream("WordDocument");
                    if (OlePres != null) {
                        byte[] data = OlePres.toArray();
                        if (data[0] == (byte) 0xFF && data[1] == (byte) 0xFF && data[2] == (byte) 0xFF && data[3] == (byte) 0xFF) {
                            byte[] pngByte = ImageUtil.extractPngFromBytes(word.toArray());
                            if (pngByte != null) {
                                System.arraycopy(pngByte, 0, this.m_ImageData, 0, pngByte.length);
                                this.m_IsNotDoc = true;
                            } else {
                                this.m_oleFileType = FileFormatType.DOC;
                            }
                        } else {
                            this.m_oleFileType = FileFormatType.DOC;
                        }
                        this.m_ObjectData = this.m_Value;
                    } else {
                        this.m_oleFileType = FileFormatType.DOC;
                        this.m_ObjectData = this.m_Value;
                    }
                }

                if (pkg != null) {
                    setObjectData(pkg.toArray()); 
                }
                if (contents != null && OlePres != null) {
                    setObjectData(contents.toArray());
                    if (this.getInnerFileFormatType() == FileFormatType.PDF) {
                        setInternalVsdxValue(temp);
                    }
                }
                if (OlePres != null) {
                    if (!this.m_IsNotDoc) {
                        copyImageData(OlePres);
                        if (OlePresN != null) {
                            copyImageData(OlePresN);
                        }
                    }
                } else if (Ole10Native != null) {
                    byte[] data = Ole10Native.getBuffer();
                    int totalLength = BinUtils.readInt(data, 0);
                    int header1 = BinUtils.readShort(data, 4);
                    if (header1 != 2) {
                        this.m_ImageData = new byte[data.length - 4];
                        System.arraycopy(data, 4, this.m_ImageData, 0, data.length - 4);
                    } else {
                        int pos = 6;
                        int[] posHolder = new int[]{pos};
                        String filename1 = readAsciizString(data, posHolder);
                        pos = posHolder[0];
                        this.m_objectSourceFullName = readAsciizString(data, new int[]{pos});
                        pos += 8;
                        skipAsciiString(data, new int[]{pos});
                        if (pos >= data.length - 4) {
                            return;
                        }
                        int contentLength = BinUtils.readInt(data, pos);
                        pos += 4;
                        if (contentLength < 0 || contentLength > data.length) {
                            contentLength = totalLength;
                            byte[] content0 = new byte[contentLength];
                            System.arraycopy(data, 4, content0, 0, contentLength);
                            this.m_ObjectData = content0;
                            return;
                        }
                        byte[] content = new byte[contentLength];
                        System.arraycopy(data, pos, content, 0, contentLength);
                        this.m_ObjectData = content;
                    }
                }
            }
        } catch (Exception e) {
            this.m_ImageData = this.m_Value;
            if (this.getForeignType() == ForeignType.INK && this.m_ObjectData == null) {
                this.m_ObjectData = this.m_Value;
                this.m_ImageData = null;
            }
        }
    }

    private void initSettings() {
        FileFormatInfo info = null;
        if (this.m_oleFileType != FileFormatType.UNKNOWN) {
            return;
        }

        if (this.m_objectSourceFullName != null) {
            this.setInnerFileFormatType(FileFormatUtil.extensionToFileFormatFormat(
                    Path.getExtension(this.m_objectSourceFullName).substring(1), FileFormatType.UNKNOWN));
        } else if (this.m_ObjectData != null) {
            try (MemoryStream ms = new MemoryStream(this.m_ObjectData)) {
                info = FileFormatUtil.detectFileFormat(ms);
                this.setInnerFileFormatType(info.getFileFormatType());
            } catch (Exception e) {
                // ignore
            }
        } else {
            this.setInnerFileFormatType(FileFormatType.UNKNOWN);
        }
    }

    // ------------------------------------------------------------------------
    // Clone implementation
    // ------------------------------------------------------------------------
    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        ForeignData copy = new ForeignData(getNode());
        copy.m_CompressionLevel = this.m_CompressionLevel;
        copy.m_CompressionType = this.m_CompressionType;
        copy.m_ExtentX = this.m_ExtentX;
        copy.m_ExtentY = this.m_ExtentY;
        copy.m_ForeignType = this.m_ForeignType;
        if (this.getValue() != null) {
            copy.m_Value = new byte[this.getValue().length];
            System.arraycopy(this.getValue(), 0, copy.m_Value, 0, this.getValue().length);
        }
        copy.m_MappingMode = this.m_MappingMode;
        copy.m_ShowAsIcon = this.m_ShowAsIcon;

        return copy;
    }

    // ------------------------------------------------------------------------
    // Nested class ForeignDataNode
    // ------------------------------------------------------------------------
    static class ForeignDataNode extends Node {
        private ForeignData m_obj;

        ForeignDataNode(ForeignData obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ForeignDataNode(ForeignData obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
