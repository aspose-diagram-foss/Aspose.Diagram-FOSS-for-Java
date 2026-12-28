package org.aspose.diagram;

/**
 * Bit utility functions.
 * Functions that operate on bits within values of integral types.
 */
class BitUtil {

    // No public ctor.
    private BitUtil() {
    }

    /**
     * Changes byte order.
     *
     * @param value unsigned 16‑bit value (represented as short)
     * @return byte‑swapped unsigned 16‑bit value (as short)
     */
    static short swapUInt16(short value) {
        return (short) (((value & 0x00FF) << 8) | ((value & 0xFF00) >>> 8));
    }
}
