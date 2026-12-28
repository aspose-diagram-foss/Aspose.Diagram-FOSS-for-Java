package org.aspose.diagram;

/**
 * Represents the FAT in a structured storage file.
 */
class Fat extends SectCollection {
    private final Stream mStream;
    private final Header mHeader;

    /**
     * Constructor.
     *
     * @param stream the underlying stream
     * @param header the file header
     */
    Fat(Stream stream, Header header) {
        this.mStream = stream;
        this.mHeader = header;
    }

    /**
     * Reads all FAT entries from the structured storage.
     */
    void read() {
        SectCollection difat = Difat.read(
                mStream,
                mHeader.csectFat,
                mHeader.sectDifStart,
                mHeader.csectDif);

        // Cache each FAT sector to read FAT entries from it, not from the stream.
        byte[] fatCache = new byte[Sector.SECTOR_SIZE];
        BinaryReader fatReader = new BinaryReader(new MemoryStream(fatCache), Encoding.Unicode);

        for (int difatIdx = 0; difatIdx < mHeader.csectFat; difatIdx++) {
            mStream.seek(Sector.sectorToOffset(difat.get(difatIdx), true));
            mStream.read(fatCache, 0, Sector.SECTOR_SIZE);

            // Reset reader to start of cache
            fatReader.getBaseStream().setPosition(0);

            for (int fatIdx = 0; fatIdx < Sector.FAT_ENTRIES_IN_SECTOR; fatIdx++) {
                this.add((int) fatReader.readUInt32());
            }
        }
    }

    /**
     * Dumps the FAT entries to a log file (debug only).
     */
    void dump() {
        try (StreamWriter w = new StreamWriter("D:\\x.log")) {
            for (int i = 0; i < this.getCount(); i++) {
                w.writeLine(String.format("%d %d 0x%08X", i, this.get(i), this.get(i)));
            }
        }
    }

    /**
     * Writes FAT and DIFAT and updates the header.
     */
    void write() {
        MemoryStream srcStream = super.toMemoryStream();
        BinaryWriter writer = new BinaryWriter(mStream, Encoding.Unicode);

        // Remember where the FAT starts in the file.
        int sectFatStart = Sector.offsetToSector(mStream.getFilePointer(), true);

        // The goal is to make sure that the FAT contains an entry for every sector in the file.
        int fatEntriesForData = super.getCount();
        int fatEntriesForFat = MiscUtils.divUp(fatEntriesForData, Sector.FAT_ENTRIES_IN_SECTOR);

        // FIX 1016 – recalculate required number of FAT sectors.
        fatEntriesForFat = MiscUtils.divUp(fatEntriesForData + fatEntriesForFat, Sector.FAT_ENTRIES_IN_SECTOR);

        // Write FAT entries for data
        mStream.write(srcStream.getBuffer(), 0, (int) srcStream.length());

        // Write FAT entries for FAT itself
        for (int i = 0; i < fatEntriesForFat; i++) {
            writer.write((int) FatEntryType.FAT_SECT);
        }

        // Determine whether DIFAT sectors are needed.
        int difatEntries = MiscUtils.divUp(fatEntriesForData + fatEntriesForFat, Sector.FAT_ENTRIES_IN_SECTOR);
        if (difatEntries > Header.MAX_DIFAT_ENTRIES_IN_HEADER) {
            // Need DIFAT.
            int fatEntriesForDifat = MiscUtils.divUp(
                    difatEntries - Header.MAX_DIFAT_ENTRIES_IN_HEADER,
                    Sector.DIFAT_ENTRIES_IN_SECTOR);

            // Write FAT entries for DIFAT sectors (required by some tests)
            for (int i = 0; i < fatEntriesForDifat; i++) {
                writer.write((int) FatEntryType.FAT_SECT);
            }

            // Write FAT entries for DIFAT
            for (int i = 0; i < fatEntriesForDifat; i++) {
                writer.write((int) FatEntryType.DIF_SECT);
            }

            difatEntries = MiscUtils.divUp(
                    fatEntriesForData + fatEntriesForFat + fatEntriesForDifat,
                    Sector.FAT_ENTRIES_IN_SECTOR);
        }

        // Update header
        mHeader.csectFat = difatEntries;

        // Pad free sectors
        Sector.padFreeSect(writer);

        // Write DIFAT
        Difat.write(mStream, sectFatStart, difatEntries, mHeader);
    }
}
