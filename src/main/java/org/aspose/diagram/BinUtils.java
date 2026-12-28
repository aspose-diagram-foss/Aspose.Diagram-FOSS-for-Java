package org.aspose.diagram;

/**
 * Class contains common utilities for binary data reading.
 */
class BinUtils {

    // Private constructor to prevent instantiation.
    private BinUtils() {
    }

    /**
     * Reads 4 bytes integer from a binary data with offset.
     *
     * @param data   The binary data.
     * @param offset The offset.
     * @return The integer.
     */
    static int readInt(byte[] data, int offset) {
        return (int) toValue(data, offset, 4);
    }

    /**
     * Horner scheme - converts binary data to long value.
     *
     * @param data   The binary data.
     * @param offset The offset.
     * @param len    The length of the value.
     * @return The long value.
     */
    static long toValue(byte[] data, int offset, int len) {
        long val = 0;
        for (int i = 0; i < len; i++) {
            // Mask with 0xFF to treat byte as unsigned.
            val = val * 256 + (data[offset + len - i - 1] & 0xFF);
        }
        return val;
    }

    /**
     * Reads signed short value from a binary data with offset.
     *
     * @param data   The binary data.
     * @param offset The offset.
     * @return The signed short value.
     */
    static short readShort(byte[] data, int offset) {
        if (data != null) {
            try (MemoryStream ms = new MemoryStream(data, offset, 2, true)) {
                BinaryReader br = new BinaryReader(ms);
                return br.readInt16();
            }
        }
        return 0;
    }
}
