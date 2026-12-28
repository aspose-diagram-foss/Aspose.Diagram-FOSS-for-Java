package org.aspose.diagram;

/**
 * Compatibility class for System.BitConverter (little-endian).
 */
final class BitConverter {

    private BitConverter() {
        // static utility class - prevent instantiation
    }

    public static int toInt32(byte[] b, int offset) {
        return (b[offset] & 0xFF)
                | (b[offset + 1] & 0xFF) << 8
                | (b[offset + 2] & 0xFF) << 16
                | (b[offset + 3] & 0xFF) << 24;
    }

    public static long toInt64(byte[] b, int offset) {
        long v = 0;
        for (int i = 0; i < 8; i++) {
            v |= (long) (b[offset + i] & 0xFF) << (8 * i);
        }
        return v;
    }

    public static float toSingle(byte[] b, int offset) {
        return Float.intBitsToFloat(toInt32(b, offset));
    }

    public static double toDouble(byte[] b, int offset) {
        return Double.longBitsToDouble(toInt64(b, offset));
    }

    public static byte[] getBytes(int v) {
        return new byte[]{
            (byte) v, (byte) (v >>> 8), (byte) (v >>> 16), (byte) (v >>> 24)
        };
    }

    public static byte[] getBytes(long v) {
        byte[] b = new byte[8];
        for (int i = 0; i < 8; i++) {
            b[i] = (byte) (v >>> (8 * i));
        }
        return b;
    }

    public static byte[] getBytes(float v) {
        return getBytes(Float.floatToIntBits(v));
    }
}
