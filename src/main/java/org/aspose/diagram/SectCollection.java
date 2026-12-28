package org.aspose.diagram;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/**
 * This is a collection of SECTs.
 * SECT is a UInt32 that is used as an index into a FAT and can
 * also be converted into offset in the structured storage file.
 */
class SectCollection {
    private final ArrayList<Integer> mItems = new ArrayList<Integer>();

    SectCollection() {
    }

    /**
     * Constructs a SectCollection from an InputStream.
     * The stream is read from the beginning; the number of entries is calculated
     * from the stream length divided by {@code Sector.ENTRY_SIZE}.
     *
     * @param stream the input stream containing the SECT data
     */
    SectCollection(InputStream stream) {
        try {
            read(stream, (int) stream.available() / Sector.ENTRY_SIZE);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Constructs a SectCollection from a Stream.
     * The stream is read from the beginning; the number of entries is calculated
     * from the stream length divided by {@code Sector.ENTRY_SIZE}.
     *
     * @param stream the stream containing the SECT data
     */
    SectCollection(Stream stream) {
        stream.setPosition(0);
        read(stream, (int) (stream.length() / Sector.ENTRY_SIZE));
    }

    /**
     * Reads {@code entries} SECT values from the given Stream (little-endian).
     *
     * @param stream  the input stream
     * @param entries number of SECT entries to read
     */
    void read(Stream stream, int entries) {
        byte[] buffer = new byte[Sector.ENTRY_SIZE];
        for (int i = 0; i < entries; i++) {
            stream.read(buffer, 0, Sector.ENTRY_SIZE);
            mItems.add(BitConverter.toInt32(buffer, 0));
        }
    }

    /**
     * Reads {@code entries} SECT values from the given stream (little-endian).
     *
     * @param stream  the input stream
     * @param entries number of SECT entries to read
     */
    void read(InputStream stream, int entries) {
        byte[] buffer = new byte[Sector.ENTRY_SIZE];
        try {
            for (int i = 0; i < entries; i++) {
                int r = 0;
                while (r < Sector.ENTRY_SIZE) {
                    int n = stream.read(buffer, r, Sector.ENTRY_SIZE - r);
                    if (n < 0) {
                        break;
                    }
                    r += n;
                }
                if (r < Sector.ENTRY_SIZE) {
                    break;
                }
                mItems.add(BitConverter.toInt32(buffer, 0));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Serialises the collection to a {@link MemoryStream}.
     *
     * @return a memory stream containing the SECT values
     */
    MemoryStream toMemoryStream() {
        MemoryStream stream = new MemoryStream(mItems.size() * Sector.ENTRY_SIZE);
        BinaryWriter writer = new BinaryWriter(stream, Encoding.UTF8);
        for (int i = 0; i < mItems.size(); i++) {
            writer.writeInt(get(i));
        }
        return stream;
    }

    void add(int value) {
        mItems.add(value);
    }

    int get(int index) {
        return mItems.get(index);
    }

    void set(int index, int value) {
        mItems.set(index, value);
    }

    int getCount() {
        return mItems.size();
    }
}
