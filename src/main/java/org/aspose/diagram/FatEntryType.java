package org.aspose.diagram;

/**
 * Special codes for FAT entries.
 */
class FatEntryType {
    /** denotes a DIFAT sector in a FAT */
    static final int DIF_SECT = 0xFFFFFFFC;
    /** denotes a FAT sector in a FAT */
    static final int FAT_SECT = 0xFFFFFFFD;
    /** end of a virtual stream chain */
    static final int END_OF_CHAIN = 0xFFFFFFFE;
    /** unallocated sector */
    static final int FREE_SECT = 0xFFFFFFFF;
}
