package org.aspose.diagram;

import java.io.DataOutput;
import java.io.IOException;

/**
 * Header of a structured storage.
 */
class Header {
    // Constants
    static final int MAX_DIFAT_ENTRIES_IN_HEADER = 109;
    static final int DIFAT_IN_HEADER_OFFSET = 0x4c;
    static final int SUPPORTED_MAJOR_VERSION = 3;
    static final long SIGNATURE = 0xe11ab1a1e011cfd0L;
    static final int CLSID_LENGTH = 16;

    // Fields
    short minorVersion;
    short majorVersion;
    short sectorShift;
    short miniSectorShift;
    int csectDir;
    int csectFat;
    int sectDirStart;
    int miniSectorCutoff;
    int sectMiniFatStart;
    int csectMiniFat;
    int sectDifStart;
    int csectDif;


    int getSectDirStart() {
        return sectDirStart;
    }

    void setSectDirStart(int value) {
        sectDirStart = value;
    }

    int getSectMiniFatStart() {
        return sectMiniFatStart;
    }

    void setSectMiniFatStart(int value) {
        sectMiniFatStart = value;
    }

    int getCsectMiniFat() {
        return csectMiniFat;
    }

    void setCsectMiniFat(int value) {
        csectMiniFat = value;
    }

    /**
     * Default constructor.
     */
    Header() {
        this.minorVersion = 33;
        this.majorVersion = SUPPORTED_MAJOR_VERSION;
        this.sectorShift = 9;        // 512 byte sectors
        this.miniSectorShift = 6;    // 64 byte sectors
        this.miniSectorCutoff = 4096;
    }

    /**
     * Constructs a Header by reading from a BinaryReader (little-endian).
     *
     * @param reader BinaryReader to read the header from.
     * @throws IOException if an I/O error occurs.
     */
    Header(BinaryReader reader) throws IOException {
        long sig = reader.readLong();
        if (sig != SIGNATURE) {
            throw new IllegalStateException("This is not a structured storage file.");
        }

        // Skip CLSID because it must be zero.
        reader.readFully(new byte[CLSID_LENGTH]);

        this.minorVersion = (short) reader.readUnsignedShort();
        this.majorVersion = (short) reader.readUnsignedShort();
        if (this.majorVersion > SUPPORTED_MAJOR_VERSION) {
            throw new UnsupportedOperationException("This structured storage version is not supported.");
        }

        reader.readUnsignedShort(); // byte order
        this.sectorShift = (short) reader.readUnsignedShort();
        this.miniSectorShift = (short) reader.readUnsignedShort();
        reader.readUnsignedShort(); // reserved
        reader.readInt();           // reserved
        this.csectDir = reader.readInt();
        this.csectFat = reader.readInt();
        this.sectDirStart = reader.readInt(); // unsigned stored in int
        reader.readInt(); // signature
        this.miniSectorCutoff = reader.readInt(); // unsigned stored in int
        this.sectMiniFatStart = reader.readInt(); // unsigned stored in int
        this.csectMiniFat = reader.readInt();
        this.sectDifStart = reader.readInt(); // unsigned stored in int
        this.csectDif = reader.readInt();
    }

    /**
     * Writes the header to a DataOutput.
     *
     * @param writer DataOutput to write the header to.
     * @throws IOException if an I/O error occurs.
     */
    void write(DataOutput writer) throws IOException {
        writer.writeLong(SIGNATURE);
        writer.write(new byte[CLSID_LENGTH]);
        writer.writeShort(minorVersion);
        writer.writeShort(majorVersion);
        writer.writeShort(0xfffe); // byte order
        writer.writeShort(sectorShift);
        writer.writeShort(miniSectorShift);
        writer.writeShort(0);      // reserved
        writer.writeInt(0);        // reserved
        writer.writeInt(csectDir);
        writer.writeInt(csectFat);
        writer.writeInt(sectDirStart);
        writer.writeInt(0);        // signature
        writer.writeInt(miniSectorCutoff);
        writer.writeInt(sectMiniFatStart);
        writer.writeInt(csectMiniFat);
        writer.writeInt(sectDifStart);
        writer.writeInt(csectDif);
    }

    /**
     * Returns true if the specified stream size is to be written into fat or into mini fat.
     *
     * @param streamLength Length of the stream.
     * @return true if streamLength >= miniSectorCutoff.
     */
    boolean isBigEnoughForFat(long streamLength) {
        return (streamLength >= miniSectorCutoff);
    }

    /**
     * Gets the length of the Mini FAT in bytes.
     *
     * @return csectMiniFat multiplied by the sector size.
     */
    int getMiniFatLength() {
        return csectMiniFat * Sector.SECTOR_SIZE;
    }
}
