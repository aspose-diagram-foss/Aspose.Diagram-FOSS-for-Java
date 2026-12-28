package org.aspose.diagram;

/**
 * Structured storage sector related constants and functions.
 */
class Sector {

    /** Normal sector size. */
    static final int SECTOR_SIZE = 512;
    /** Mini stream sector size. */
    static final int MINI_SECTOR_SIZE = 64;
    /** Size of one entry (sect) in fat or in difat. */
    static final int ENTRY_SIZE = 4;
    /** How many entries in a FAT sector. */
    static final int FAT_ENTRIES_IN_SECTOR = SECTOR_SIZE / ENTRY_SIZE;
    /** One entry at the end is used to chain to next DIFAT block. */
    static final int DIFAT_ENTRIES_IN_SECTOR = FAT_ENTRIES_IN_SECTOR - 1;

    /**
     * Converts sector index into offset in the structured storage.
     */
    static long sectorToOffset(int sect, boolean isNormalSector) {
        if (isNormalSector) {
            return ((long) (sect + 1) * SECTOR_SIZE);
        } else {
            return ((long) sect * MINI_SECTOR_SIZE);
        }
    }

    /**
     * Converts offset back to sector index.
     */
    static int offsetToSector(long offset, boolean isNormalSector) {
        if (isNormalSector) {
            return (int) ((offset / SECTOR_SIZE) - 1);
        } else {
            return (int) (offset / MINI_SECTOR_SIZE);
        }
    }

    /**
     * Writes free sector FAT entries to pad to sector size.
     */
    static void padFreeSect(BinaryWriter writer) {
        while (writer.getBaseStream().getPosition() % SECTOR_SIZE != 0) {
            writer.write(FatEntryType.FREE_SECT);
        }
    }
}
