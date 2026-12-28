package org.aspose.diagram;

/**
 * Utility functions to deal with images.
 */
class ImageUtil {
    // No public ctor.
    private ImageUtil() {
    }

    static int getImageType(byte[] data) {
        if (data == null || data.length == 0) {
            return ImageTypeCore.UNKNOWN;
        }

        try {
            if (isStandardMetafile(data))
                return ImageTypeCore.WMF;

            if (isPlaceableMetafile(data))
                return ImageTypeCore.WMF;

            if (isEmf(data))
                return ImageTypeCore.EMF;

            if (isJpeg(data))
                return ImageTypeCore.JPEG;

            if (isPng(data))
                return ImageTypeCore.PNG;

            if (isBmp(data))
                return ImageTypeCore.BMP;

            if (isPict(data))
                return ImageTypeCore.PICT;

            if (isGif(data))
                return ImageTypeCore.GIF;

            if (isTiff(data))
                return ImageTypeCore.TIFF;
        } catch (Exception e) {
        }

        return ImageTypeCore.UNKNOWN;
    }

    static int getImageType(Stream stream) {
        // Reset stream position
        stream.setPosition(0);

        byte[] data = new byte[64];
        stream.read(data, 0, data.length);

        stream.setPosition(0);
        return getImageType(data);
    }

    static String imageTypeToString(int imageType) {
        switch (imageType) {
            case ImageTypeCore.BMP:
                return "bmp";
            case ImageTypeCore.EMF:
                return "emf";
            case ImageTypeCore.JPEG:
                return "jpeg";
            case ImageTypeCore.PNG:
                return "png";
            case ImageTypeCore.WMF:
                return "wmf";
            case ImageTypeCore.PICT:
                return "pict";
            case ImageTypeCore.GIF:
                return "gif";
            case ImageTypeCore.TIFF:
                return "tiff";
            default:
                return "";
        }
    }

    static boolean isTiff(byte[] data) {
        return TiffDataReader.isTiff(data);
    }

    static boolean isJpeg(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);

            int soi = reader.readUInt16();
            if (soi != 0xd8ff)
                return false;

            return true;
        }
    }

    static boolean isPng(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);

            long b1 = reader.readUInt32();
            if (b1 != 0x474e5089L)
                return false;

            long b2 = reader.readUInt32();
            if (b2 != 0x0a1a0a0dL)
                return false;

            return true;
        }
    }

    static boolean isBmp(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);

            int sig = reader.readUInt16();
            if (sig != 0x4d42)
                return false;

            long fileSize = reader.readUInt32();

            // Reserved / hotspot coordinates
            reader.readUInt32();

            long dataOffset = reader.readUInt32();
            if ((fileSize != 0) && (dataOffset > fileSize))
                return false;

            final long bmihOS21xSize = 0x0C;
            final long bmihMinOtherThenOS21xSize = 0x10;

            long bmihSize = reader.readUInt32();
            boolean isOS21x = (bmihSize == bmihOS21xSize);

            if (!isOS21x && (bmihSize < bmihMinOtherThenOS21xSize))
                return false;

            if (isOS21x) {
                reader.readUInt32();
            } else {
                reader.readInt32();
                reader.readInt32();
            }

            int planes = reader.readUInt16();
            if (planes != 1)
                return false;

            int bitsPerPixel = reader.readUInt16();
            if (bitsPerPixel != 1 && bitsPerPixel != 4 && bitsPerPixel != 8 &&
                bitsPerPixel != 16 && bitsPerPixel != 24 && bitsPerPixel != 32)
                return false;

            return true;
        }
    }

    static boolean isGif(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);
            int sig = reader.readInt32() & 0x00FFFFFF;
            return (sig == 0x00464947); // 'GIF'
        }
    }

    static boolean isPict(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);

            // Skip size field
            reader.readUInt16();

            // Skip bounding box
            reader.readUInt16();
            reader.readUInt16();
            reader.readUInt16();
            reader.readUInt16();

            short versionOperator = BitUtil.swapUInt16((short) reader.readUInt16());
            if (versionOperator == 0x0111)
                return true;

            if (versionOperator == 0x0011) {
                short versionNumber = BitUtil.swapUInt16((short) reader.readUInt16());
                if (versionNumber == 0x02ff)
                    return true;
            }

            return false;
        }
    }

    static boolean isStandardMetafile(byte[] imageBytes) {
        try (MemoryStream imageStream = new MemoryStream(imageBytes)) {
            BinaryReader reader = new BinaryReader(imageStream);

            int type = reader.readInt16();
            if ((type != 0) && (type != 1))
                return false;

            int headerSize = reader.readInt16();
            if (headerSize != 9)
                return false;

            // Version
            reader.readInt16();

            // Total size
            reader.readInt32();

            // Number of objects
            reader.readInt16();

            // Size of largest record
            reader.readInt32();

            int unused = reader.readInt16();
            if (unused != 0)
                return false;

            return true;
        }
    }

    static boolean isPlaceableMetafile(byte[] imageBytes) {
        try (MemoryStream imageStream = new MemoryStream(imageBytes)) {
            BinaryReader reader = new BinaryReader(imageStream);

            long key = reader.readUInt32();
            if (key != 0x9AC6CDD7L)
                return false;

            int handle = reader.readInt16();
            if (handle != 0)
                return false;

            return true;
        }
    }

    static boolean isEmf(byte[] imageBytes) {
        try (MemoryStream imageStream = new MemoryStream(imageBytes)) {
            BinaryReader reader = new BinaryReader(imageStream);

            long recordType = reader.readUInt32();
            if (recordType != 1)
                return false;

            // Signature ID at offset 40
            reader.getBaseStream().setPosition(40);
            long signature = reader.readUInt32();
            if (signature != 0x464D4520L)
                return false;

            return true;
        }
    }

    static byte[] repairBmpHeader(byte[] data) {
        byte[] result = new byte[data.length];
        System.arraycopy(data, 0, result, 0, result.length);
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);

            int sig = reader.readUInt16();
            if (sig != 0x4d42)
                return result;

            long fileSize = reader.readUInt32();

            // Reserved / hotspot
            reader.readUInt32();

            long dataOffset = reader.readUInt32();
            if ((fileSize != 0) &&
                (dataOffset > fileSize || (data[0x0a] == 0x36 && data[0x0c] != 0))) {
                result[11] = 0;
                result[12] = 0;
                return result;
            }

            return result;
        }
    }

    private static final byte[] pNG_SIGNATURE = new byte[]{
            (byte) 0x89, (byte) 0x50, (byte) 0x4E, (byte) 0x47,
            (byte) 0x0D, (byte) 0x0A, (byte) 0x1A, (byte) 0x0A
    };


    static byte[] extractPngFromBytes(byte[] data) {
        int position = 0;

        while (position < data.length - pNG_SIGNATURE.length) {
            if (isSequenceEqual(data, position, pNG_SIGNATURE)) {
                int endPosition = data.length;
                // int endPosition = findPngEnd(data, position); // not implemented
                if (endPosition > position) {
                    int pngLength = endPosition - position;
                    byte[] pngData = new byte[pngLength];
                    System.arraycopy(data, position, pngData, 0, pngLength);
                    return pngData;
                }
            }
            position++;
        }

        return null;
    }

    private static boolean isSequenceEqual(byte[] data, int start, byte[] sequence) {
        if (start + sequence.length > data.length)
            return false;

        for (int i = 0; i < sequence.length; i++) {
            if (data[start + i] != sequence[i])
                return false;
        }
        return true;
    }

    /**
     * Gets the current screen resolution (dots per inch).
     */
    static float getCurrentResolution() {
        float resolution = 96.0f;
        try {
            // Java alternative for Graphics.FromHwnd(IntPtr.Zero).DpiX
            resolution = java.awt.Toolkit.getDefaultToolkit().getScreenResolution();
        } catch (Exception e) {
            // ignored
        }
        return resolution;
    }

   
}
