package org.aspose.diagram;

/**
 * Helper class for reading bits from a byte array.
 */
class BitReader {
    private final byte[] _data;
    private int _bitPosition;

    BitReader(byte[] data) {
        _data = data;
        _bitPosition = 0;
    }

    int readBits(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            int byteIndex = _bitPosition / 8;
            int bitIndex = _bitPosition % 8;
            int bit = (_data[byteIndex] >> (7 - bitIndex)) & 1;
            value = (value << 1) | bit;
            _bitPosition++;
        }
        return value;
    }
}
