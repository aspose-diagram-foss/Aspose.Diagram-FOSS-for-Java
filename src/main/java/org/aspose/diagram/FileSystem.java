package org.aspose.diagram;

import java.io.IOException;
import java.util.UUID;

/**
 * Structured storage file system without using Win32.
 * Note this is not a full implementation, but a simplistic and cut down version.
 * Supports only 512 byte sectors and file size will be limited to 2Gb because of casting ints.
 * Keeps all structured storage file in memory.
 */
class FileSystem {
    // ----------------------------------------------------------------------
    // Static helpers
    // ----------------------------------------------------------------------
    /**
     * A quick check for a signature of a structured storage document.
     * Preserves the stream position.
     */
    static boolean isStructuredStorage(Stream stream) throws IOException {
        long savePos = stream.position();
        byte[] data = new byte[4];
        int bytesRead = stream.read(data, 0, 4);
        stream.position(savePos);
        return isStructuredStorage(data, bytesRead);
    }

    /**
     * A quick check for a signature of a structured storage document.
     */
    static boolean isStructuredStorage(byte[] data, int bytesRead) {
        return (bytesRead >= 4) && (data[0] == (byte) 0xd0) && (data[1] == (byte) 0xcf)
                && (data[2] == (byte) 0x11) && (data[3] == (byte) 0xe0);
    }

    // ----------------------------------------------------------------------
    // Constructors
    // ----------------------------------------------------------------------
    /**
     * Ctor. Creates a new structured storage with the specified root storage.
     */
    FileSystem(MemoryStorage root) {
        this.mRoot = root;
    }

    /**
     * Ctor. Creates a new structured storage with an empty Root storage.
     */
    FileSystem(UUID clsid) {
        this(new MemoryStorage(clsid));
    }

    /**
     * Ctor. Reads structured storage file into memory completely. Closes the file on return.
     */
    FileSystem(String fileName) throws IOException {
        Stream stream = File.open(fileName, FileMode.OPEN, FileAccess.READ, FileShare.READ_WRITE);
        try {
            load(stream);
            readData();
        } finally {
            stream.close();
        }
    }

    /**
     * Ctor. Reads structured storage header, FAT and directory into memory, but does not read the data.
     * Data is loaded automatically when you first access the Root property.
     * Does not close the stream.
     */
    FileSystem(Stream stream) throws IOException {
        load(stream);
    }

    // ----------------------------------------------------------------------
    // Private fields
    // ----------------------------------------------------------------------
    private Stream mFileSystemStream;
    private Header mHeader;
    private Fat mFat;
    private SectCollection mMiniFat;
    private DirEntryCollection mDirEntries;
    private MemoryStream mMiniStream;
    private MemoryStorage mRoot;

    // ----------------------------------------------------------------------
    // Private methods
    // ----------------------------------------------------------------------
    /**
     * Loads structured storage header, FAT and directory from a stream.
     * Note this always reads from the stream start.
     */
    private void load(Stream stream) throws IOException {
        //Debug.Assert(stream != null);
        this.mFileSystemStream = stream;
        this.mFileSystemStream.position(0);

        this.mHeader = new Header(new BinaryReader(this.mFileSystemStream, Encoding.unicode()));
        this.mFat = new Fat(this.mFileSystemStream, this.mHeader);
        this.mFat.read();
        checkZeroFat();

        this.mMiniFat = new SectCollection(readStream(this.mHeader.getSectMiniFatStart(),
                this.mHeader.getMiniFatLength(), this.mHeader.getMiniFatLength(), true));
        readDirectory();
    }

    /**
     * FIX 9530 Resiliency against FAT that consists entirely of zeroes.
     */
    private void checkZeroFat() {
        final int ENTRIES_TO_CHECK = 10;
        int maxI = Math.min(ENTRIES_TO_CHECK, this.mFat.getCount());
        for (int i = 0; i < maxI; i++) {
            if (this.mFat.get(i) != 0)
                return;
        }
        throw new InvalidOperationException("The FAT in the structured storage document seems to be corrupted.");
    }

    /**
     * Recursively writes storage and its children storages and streams into the structured storage.
     * Creates directory entries and updates fat.
     *
     * @param storage      Storage to write.
     * @param storageEntry Directory entry that corresponds to this storage.
     *                    Pass null to indicate root storage.
     * @throws IOException 
     */
    private void writeStorage(MemoryStorage storage, DirEntry storageEntry) throws IOException {
        // Create root storage when given a null directory entry.
        if (storageEntry == null) {
            storageEntry = new DirEntry("Root Entry", true, storage.getClsid());
            this.mDirEntries.add(storageEntry);
        }

        // Set the pointer to the first child if there is at least one child.
        if (storage.getCount() > 0)
            storageEntry.setChild((int) this.mDirEntries.getCount());

        // Write the children.
        for (int i = 0; i < storage.getCount(); i++) {
            DirEntry childEntry;
            String itemName = (String) storage.getKey(i);
            Object item = storage.getByIndex(i);
            if (item instanceof MemoryStorage) {
                // Create directory entry and write a child storage.
                MemoryStorage childStorage = (MemoryStorage) item;
                childEntry = new DirEntry(itemName, false, childStorage.getClsid());
                this.mDirEntries.add(childEntry);
                writeStorage(childStorage, childEntry);
            } else if (item instanceof Stream) {
                // Create a directory entry and write a child stream.
                Stream childStream = (Stream) item;
                childEntry = new DirEntry(itemName, DirEntryType.STREAM, childStream.length());
                this.mDirEntries.add(childEntry);
                childEntry.setSectStart(writeStream(childStream, false));
            } else {
                throw new InvalidOperationException("Unknown object in memory storage.");
            }

            // If this is not the last child, set its right sibling to next item.
            if (i < storage.getCount() - 1)
                childEntry.setRightSib((int) this.mDirEntries.getCount());
        }
    }

    /**
     * Writes a stream into the structured storage and updates fat or mini fat structures.
     * Returns the start sector of the written data.
     * FIX15430. Allow FileStream to be written.
     *
     * @param srcStream   Source stream.
     * @param isForceFat  Force using FAT.
     * @param sectorCountOut Output parameter – number of sectors written.
     * @return Start sector.
     */
    private int writeStream(Stream srcStream, boolean isForceFat, int[] sectorCountOut) throws IOException {
        sectorCountOut[0] = 0;
        if (srcStream.length() == 0)
            return FatEntryType.END_OF_CHAIN;

        // Select fat or mini fat structures to use.
        boolean isFat = (this.mHeader.isBigEnoughForFat(srcStream.length()) || isForceFat);
        SectCollection fat = isFat ? this.mFat : this.mMiniFat;
        Stream dstStream = isFat ? this.mFileSystemStream : this.mMiniStream;
        int sectorSize = isFat ? Sector.SECTOR_SIZE : Sector.MINI_SECTOR_SIZE;

        // Remember start sector and write the stream.
        int sectStart = Sector.offsetToSector(dstStream.position(), isFat);
        srcStream.position(0);
        MiscUtils.copyStream(srcStream, dstStream);

        // Pad to sector size.
        MiscUtils.seekToNextPage(dstStream, sectorSize);

        // Update fat to include all sectors used by the stream.
        sectorCountOut[0] = MiscUtils.divUp((int) srcStream.length(), sectorSize);
        // Start from 1 because first entry in the chain is known from the directory entry.
        for (int i = 1; i < sectorCountOut[0]; i++) {
            fat.add(sectStart + i);
        }
        fat.add(FatEntryType.END_OF_CHAIN);

        return sectStart;
    }

    /**
     * Same as above, just does not return number of sectors written.
     * FIX15430. Allow FileStream to be written.
     */
    private int writeStream(Stream srcStream, boolean isForceFat) throws IOException {
        int[] dummy = new int[1];
        int startSector = writeStream(srcStream, isForceFat, dummy);
        return startSector;
    }

    /**
     * Reads all directory entries into a flat list.
     */
    private void readDirectory() throws IOException {
        // ////Debug.Assert(mHeader != null, "Header must be read before.");
        // ////Debug.Assert(mFat != null, "Fat must be read before.");

        this.mDirEntries = new DirEntryCollection();
        BinaryReader reader = new BinaryReader(this.mFileSystemStream, Encoding.unicode());
        final int DIR_ENTRIES_PER_SECTOR = Sector.SECTOR_SIZE / DirEntry.STRUCTURE_SIZE;

        // Walk the FAT to go through all directory entries.
        int sect = this.mHeader.getSectDirStart();
        while (sect != FatEntryType.END_OF_CHAIN) {
            this.mFileSystemStream.position(Sector.sectorToOffset(sect, true));

            for (int i = 0; i < DIR_ENTRIES_PER_SECTOR; i++)
                this.mDirEntries.add(new DirEntry(reader));

            // Get the next sector of the directory entry.
            sect = this.mFat.get(sect);
        }
    }

    /**
     * Reads the specified number of bytes from the beginning of the specified stream.
     *
     * @param sectStart      Start sector.
     * @param streamLength   Full length of the stream as specified in the dir entry.
     * @param lengthToRead   Length of the stream to read.
     * @param isForceFat     True to force reading from FAT. False to let the code decide whether to read from FAT or MiniFAT.
     * @return MemoryStream containing the read data.
     */
    private MemoryStream readStream(
            int sectStart,
            int streamLength,
            int lengthToRead,
            boolean isForceFat) throws IOException {
        lengthToRead = Math.min(streamLength, lengthToRead);

        // SPEED Specify length to reduce the number of memory allocations.
        MemoryStream dstStream = new MemoryStream(lengthToRead);
        dstStream.setLength(lengthToRead);

        // Select main or mini fat structures.
        boolean isFat = (isForceFat || this.mHeader.isBigEnoughForFat(streamLength));

        if (!isFat) {
            // Read mini stream if present and not loaded.
            DirEntry rootEntry = this.mDirEntries.get(0);
            if ((rootEntry.getSectStart() != DirEntry.NO_STREAM) && (this.mMiniStream == null))
                this.mMiniStream = readStream(rootEntry.getSectStart(),
                        (int) rootEntry.getSize(), (int) rootEntry.getSize(), true);

            // RK Resiliency. Reading from mini stream is requested, but mini fat or mini stream is
            // missing, therefore return without reading.
            if ((this.mHeader.getMiniFatLength() == 0) || (this.mMiniStream == null)) {
                dstStream.setLength(0);
                return dstStream;
            }
        }

        SectCollection fat = isFat ? this.mFat : this.mMiniFat;
        Stream srcStream = isFat ? this.mFileSystemStream : this.mMiniStream;
        int sectorSize = isFat ? Sector.SECTOR_SIZE : Sector.MINI_SECTOR_SIZE;

        // Maintain dstPos to know where to write in the destination memory stream.
        int dstPos = 0;
        // Maintain srcPos to avoid unnecessary seeks when sectors are continious to speed up reading.
        long srcPos = srcStream.position();
        // Walk the fat and read all sectors of the stream.
        int sect = sectStart;
        while (sect != FatEntryType.END_OF_CHAIN) {
            long newSrcPos = Sector.sectorToOffset(sect, isFat);
            if (srcPos != newSrcPos)
                srcStream.position(srcPos = newSrcPos);

            int bytesRemaining = lengthToRead - dstPos;
            // Normally this is not needed because loop terminated at the end of chain marker.
            // However I've seen an invalid document that has no end marker.
            if (bytesRemaining == 0)
                break;

            int bytesToRead = Math.min(sectorSize, bytesRemaining);
            int bytesRead = srcStream.read(dstStream.getBuffer(), dstPos, bytesToRead);

            // This should not happen, but this does happen.
            // For example in defect 1049 there are 511 bytes instead of 512 at the end of the file.
            //if (bytesRead != bytesToRead)
            //    Debug.WriteLine("The structured file is probably corrupt. Cannot read all data that was expected, but okay to continue.");

            // FIX 1049 - penning document in Aspose.Words fails with 'Object reference not set to an instance of an object.' exception.
            // Used to add number of bytes read, but should add number of bytes that we intended to read.
            // The file was shorter by 1 byte than expected.
            dstPos += bytesToRead;
            srcPos += bytesToRead;

            sect = fat.get(sect);
        }

        return dstStream;
    }

    /**
     * Loads content of all streams and storages into memory.
     */
    private void readData() throws IOException {
        readData(this.mDirEntries.get(0), null);
    }

    /**
     * Recursively reads content of all streams and storages into memory starting from the specified
     * directory entry.
     *
     * @param dirEntry Directory entry.
     * @param parent   Parent storage (may be null for root).
     */
    private void readData(DirEntry dirEntry, MemoryStorage parent) throws IOException {
        // FIX 1045 - Document hangs up Aspose.Words when opened.
        // Lets allow reading structured storage files with circular references in the directory
        // because this is what MS Word allows to do.
        if (dirEntry.isRead()) {
            // Debug.WriteLine("The structured storage file seems to be corrupt. This directory entry was already read, ignoring.");
            return;
        } else {
            dirEntry.setRead(true);
        }

        switch (dirEntry.getEntryType()) {
            case DirEntryType.ROOT:
            case DirEntryType.STORAGE: {
                MemoryStorage storage = new MemoryStorage(dirEntry.getClsid());
                // FIX 11915. Prevent reading Root Entry more than once while reading corrupted files.
                if ((dirEntry.getEntryType() == DirEntryType.ROOT) && (this.mRoot == null))
                    this.mRoot = storage;
                else
                    parent.add(dirEntry.getName(), storage);

                // Recursion. Read all children if they are present.
                DirEntry child = this.mDirEntries.getSafe(dirEntry, dirEntry.getChild());
                if (child != null)
                    readData(child, storage);

                break;
            }
            case DirEntryType.STREAM: {
                parent.add(dirEntry.getName(),
                        readStream(dirEntry.getSectStart(), (int) dirEntry.getSize(),
                                (int) dirEntry.getSize(), false));
                break;
            }
            case DirEntryType.INVALID:
                // This seems to be all zeroes, skip such entries.
                return;
            default:
                throw new InvalidOperationException("Unknown type of directory entry in the structured storage.");
        }

        // Read all siblings from left and right completely and add them to the current parent storage.
        DirEntry left = this.mDirEntries.getSafe(dirEntry, dirEntry.getLeftSib());
        if (left != null)
            readData(left, parent);

        DirEntry right = this.mDirEntries.getSafe(dirEntry, dirEntry.getRightSib());
        if (right != null)
            readData(right, parent);
    }

    // ----------------------------------------------------------------------
    // Public API
    // ----------------------------------------------------------------------
    /**
     * Saves structured storage to a file.
     *
     * @param fileName Destination file name.
     */
    void save(String fileName) throws IOException {
        Stream stream = File.create(fileName);
        try {
            save(stream);
        } finally {
            stream.close();
        }
    }

    /**
     * Saves structured storage to a stream. Note this always writes at the stream start.
     *
     * @param stream Destination stream.
     */
    void save(Stream stream) throws IOException {
        // Debug.Assert(stream != null);
        this.mFileSystemStream = stream;
        // Reserve space for the header
        this.mFileSystemStream.position(Sector.SECTOR_SIZE);

        // Create control structures.
        this.mHeader = new Header();
        this.mFat = new Fat(this.mFileSystemStream, this.mHeader);
        this.mMiniFat = new SectCollection();
        this.mMiniStream = new MemoryStream();

        // Build flat dirEntries from the storage tree and at the same time write streams and update fats.
        this.mDirEntries = new DirEntryCollection();
        writeStorage(this.mRoot, null);

        // Write mini stream and minifat. Its start is recorded in the root directory entry.
        if (this.mMiniStream.length() > 0) {
            this.mDirEntries.get(0).setSectStart(writeStream(this.mMiniStream, true));
            this.mDirEntries.get(0).setSize(this.mMiniStream.length());

            int csectMiniFat;
            this.mHeader.setSectMiniFatStart(writeStream(this.mMiniFat.toMemoryStream(), true, new int[1]));
            csectMiniFat = MiscUtils.divUp(this.mMiniFat.getCount() * 4, Sector.SECTOR_SIZE);
            this.mHeader.setCsectMiniFat(csectMiniFat);
        } else {
            this.mHeader.setSectMiniFatStart(FatEntryType.END_OF_CHAIN);
        }

        // Write directory.
        this.mHeader.setSectDirStart(writeStream(this.mDirEntries.toMemoryStream(), true));

        this.mFat.write();

        // Finally write the header
        this.mFileSystemStream.position(0);
        this.mHeader.write(new BinaryWriter(this.mFileSystemStream, Encoding.unicode()));

        this.mFileSystemStream.position(this.mFileSystemStream.length());
    }

    /**
     * Returns true if the structured storage contains the specified storage or stream. Case sensitive compare.
     *
     * @param name Name to look for.
     * @return true if present.
     */
    boolean containsInRootStorage(String name) {
        return (this.mDirEntries.getEntryInRoot(name) != null);
    }

    /**
     * Reads just the first sector of the first stream that matches this name.
     * Use this for things like file format detection without loading all storage into memory.
     *
     * @param streamName Name of the stream.
     * @return MemoryStream containing the first sector.
     * @throws IOException 
     */
    MemoryStream readOneSectorFromStreamInRootStorage(String streamName) throws IOException {
        DirEntry dirEntry = this.mDirEntries.getEntryInRoot(streamName);
        if (dirEntry == null)
            throw new InvalidOperationException(String.format("Cannot find directory entry %s.", streamName));

        return readStream(dirEntry.getSectStart(), (int) dirEntry.getSize(),
                Sector.SECTOR_SIZE, false);
    }

    /**
     * Access to the in‑memory version of the structured storage.
     *
     * @return Root storage (may trigger lazy loading).
     */
    MemoryStorage getRoot() throws IOException {
        // RK This is delay reading introduced for detecting DOC file format without loading all data.
        if (this.mRoot == null)
            readData();

        return this.mRoot;
    }

    /**
     * Exposed for unit testing only.
     *
     * @return Fat structure.
     */
    Fat getFat() {
        return this.mFat;
    }
}
