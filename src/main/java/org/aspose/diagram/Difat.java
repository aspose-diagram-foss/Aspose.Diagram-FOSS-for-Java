package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Double-indirection FAT - basically FAT of FAT in a structured storage.
 */
class Difat {
    // No ctor.
    private Difat() {
    }

    /**
     * Reads and returns DIFAT entries from the header and from extra DIFAT sectors (if present).
     *
     * @param stream        Structured storage we are reading.
     * @param difatEntries  Number of DIFAT entries (number of FAT sectors).
     * @param sectDifStart  First DIFAT sector (will be end of chain if DIFAT fits into the header).
     * @param difatSectors  Number of difat sectors.
     * @return SectCollection containing the DIFAT entries.
     */
    static SectCollection read(Stream stream, int difatEntries, int sectDifStart, int difatSectors) {
        // Create a stream to read difat into.
        MemoryStream difatStream = new MemoryStream();

        // Used to copy between source and difat streams.
        byte[] buf = new byte[Sector.SECTOR_SIZE];

        // Read DIFAT from the header
        stream.Position = Header.DIFAT_IN_HEADER_OFFSET;
        int lengthInHeader = Math.min(difatEntries, Header.MAX_DIFAT_ENTRIES_IN_HEADER) * Sector.ENTRY_SIZE;
        stream.read(buf, 0, lengthInHeader);
        difatStream.write(buf, 0, lengthInHeader);

        // Read additional DIFAT sectors (if present).
        int difatSect = sectDifStart;
        for (int i = 0; i < difatSectors; i++) {
            stream.Position = Sector.sectorToOffset(difatSect, true);
            stream.read(buf, 0, Sector.SECTOR_SIZE);

            // Last entry in the DIFAT sector is used to find the next DIFAT sector so exclude it.
            int chainPos = Sector.DIFAT_ENTRIES_IN_SECTOR * Sector.ENTRY_SIZE;
            difatStream.write(buf, 0, chainPos);

            // Retrieve next DIFAT sect from the last entry in the buffer.
            difatSect = (buf[chainPos] & 0xFF)
                    | ((buf[chainPos + 1] & 0xFF) << 8)
                    | ((buf[chainPos + 2] & 0xFF) << 16)
                    | ((buf[chainPos + 3] & 0xFF) << 24);
        }

        return new SectCollection(difatStream);
    }

    /**
     * Writes DIFAT to the header and to extra DIFAT sectors (if needed) at the current position in the stream.
     *
     * @param stream        Where to write difat to.
     * @param sectFatStart  First FAT sector. Note that FAT must be in consecutive sectors.
     * @param difatEntries  Number of DIFAT entries (FAT sectors).
     * @param header        Updated Header fields {@code SectDifStart} and {@code CsectDif}.
     */
    static void write(
            Stream stream,
            int sectFatStart,
            int difatEntries,
            Header header) {

        int sectFat = sectFatStart;

        BinaryWriter writer = new BinaryWriter(stream, Encoding.Unicode);

        // Write DIFAT sects into the header
        long savePos = stream.Position;
        stream.Position = Header.DIFAT_IN_HEADER_OFFSET;
        int difatEntriesInHeader = Math.min(difatEntries, Header.MAX_DIFAT_ENTRIES_IN_HEADER);
        for (int i = 0; i < difatEntriesInHeader; i++) {
            writer.Write((int) sectFat);
            sectFat++;
        }
        Sector.padFreeSect(writer);
        stream.Position = savePos;

        // Write remaining DIFAT into sectors.
        int remainingDifatEntries = difatEntries - difatEntriesInHeader;
        if (remainingDifatEntries > 0) {
            header.sectDifStart = Sector.offsetToSector(stream.Position, true);
            header.csectDif = 0;

            // Loop to create as many DIFAT sectors as needed.
            while (remainingDifatEntries > 0) {
                int difatEntriesInSector = Math.min(remainingDifatEntries, Sector.DIFAT_ENTRIES_IN_SECTOR);
                for (int i = 0; i < difatEntriesInSector; i++) {
                    writer.Write((int) sectFat);
                    sectFat++;
                }
                Sector.padFreeSect(writer);

                remainingDifatEntries -= difatEntriesInSector;
                header.csectDif++;

                // Rewrite the last entry in the DIFAT sector to chain it to the next DIFAT sector.
                stream.Position -= Sector.ENTRY_SIZE;
                if (remainingDifatEntries > 0) {
                    int nextDifatSect = Sector.offsetToSector(stream.Position, true) + 1;
                    writer.Write((int) nextDifatSect);
                } else {
                    writer.Write(FatEntryType.END_OF_CHAIN);
                }
            }
        } else {
            header.sectDifStart = FatEntryType.END_OF_CHAIN;
            header.csectDif = 0;
        }
    }
}
