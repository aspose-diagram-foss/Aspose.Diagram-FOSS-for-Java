package org.aspose.diagram;

import java.io.DataOutput;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/**
 * Directory entry in a structured storage.
 */
class DirEntry {
    /**
     * The element name in Unicode, padded with zeros to fill this byte array.
     * Terminating Unicode NULL is required.
     */
    String name;

    /**
     * Type of object. Value taken from the STGTY enumeration.
     */
    int entryType;

    /**
     * Value taken from DECOLOR enumeration.
     */
    int entryColor;

    /**
     * SID of the left-sibling of this entry in the directory tree.
     */
    long leftSib;

    /**
     * SID of the right-sibling of this entry in the directory tree.
     */
    long rightSib;

    /**
     * SID of the child acting as the root of all the children of this element (if _mse=STGTY_STORAGE or STGTY_ROOT).
     */
    long child;

    /**
     * CLSID of this storage (if _mse=STGTY_STORAGE or STGTY_ROOT).
     */
    UUID clsid;

    /**
     * User flags of this storage (if _mse=STGTY_STORAGE or STGTY_ROOT).
     */
    long userFlags;

    /**
     * Create time-stamp (if _mse=STGTY_STORAGE).
     */
    long createTime;

    /**
     * Modify time-stamp (if _mse=STGTY_STORAGE).
     */
    long modifyTime;

    /**
     * Starting SECT of the stream (if _mse=STGTY_STREAM).
     */
    long sectStart;

    /**
     * Size of stream in bytes (if _mse=STGTY_STREAM).
     */
    long size;

    /**
     * Not part of structured storage.
     * This flag is used to prevent infinite loop when reading an invalid directory with circular reference.
     * We set this after the data of the directory entry was read.
     */
    boolean isRead;

    /**
     * Length of this structure.
     */
    static final int STRUCTURE_SIZE = 128;

    /**
     * Indicated unallocated directory entry.
     */
    static final long NO_STREAM = 0xFFFFFFFFL;

    // ------------------------------------------------------------------
    // Getter/setter aliases for call sites that use property-style access.
    // ------------------------------------------------------------------

    String getName() {
        return name;
    }

    void setName(String value) {
        name = value;
    }

    int getEntryType() {
        return entryType;
    }

    void setEntryType(int value) {
        entryType = value;
    }

    int getLeftSib() {
        return (int) leftSib;
    }

    void setLeftSib(long value) {
        leftSib = value;
    }

    int getRightSib() {
        return (int) rightSib;
    }

    void setRightSib(long value) {
        rightSib = value;
    }

    int getChild() {
        return (int) child;
    }

    void setChild(int value) {
        child = value;
    }

    UUID getClsid() {
        return clsid;
    }

    void setClsid(UUID value) {
        clsid = value;
    }

    int getSectStart() {
        return (int) sectStart;
    }

    void setSectStart(int value) {
        sectStart = value;
    }

    long getSize() {
        return size;
    }

    void setSize(long value) {
        size = value;
    }

    boolean isRead() {
        return isRead;
    }

    void setRead(boolean value) {
        isRead = value;
    }

    // Private constants
    private static final int NAME_BUF_LENGTH = 64;
    private static final int CLSID_LENGTH = 16;
    private static final Charset UNICODE = Charset.forName("UTF-16LE");

    /**
     * Creates an empty directory entry.
     */
    DirEntry() {
        this.entryType = DirEntryType.INVALID;
        this.entryColor = DirEntryColor.BLACK;
        this.leftSib = NO_STREAM;
        this.rightSib = NO_STREAM;
        this.child = NO_STREAM;
        this.clsid = new UUID(0L, 0L); // Guid.Empty equivalent
    }

    /**
     * Creates a new storage directory entry.
     */
    DirEntry(String name, boolean isRoot, UUID clsid) {
        this();
        this.name = name;
        this.entryType = isRoot ? DirEntryType.ROOT : DirEntryType.STORAGE;
        this.clsid = clsid;
        // As per the clearswift mimesweeper issue and according to the spec,
        // non root storages should have zero sect start.
        this.sectStart = isRoot ? NO_STREAM : 0;
    }

    /**
     * Creates a new stream directory entry.
     */
    DirEntry(String name, int entryType, long size) {
        this();
        this.name = name;
        this.entryType = entryType;
        this.size = size;
        this.sectStart = NO_STREAM;
    }

    /**
     * Reads a directory entry.
     */
    DirEntry(BinaryReader reader) throws IOException {
        int startPos = (int) reader.getFilePointer();

        byte[] nameBuf = new byte[NAME_BUF_LENGTH];
        reader.readFully(nameBuf);


        if (nameBuf.length < NAME_BUF_LENGTH) {
            return;
        }

        int nameByteCount = reader.readUnsignedShort();
        if (nameByteCount > 0) {
            if (nameByteCount > nameBuf.length) {
                this.name = new String(nameBuf, UNICODE);
            } else {
                // Exclude zero terminator.
                this.name = new String(nameBuf, 0, nameByteCount - 2, UNICODE);
            }
        } else {
            this.name = null;
        }

        this.entryType = reader.readUnsignedByte();

        if (this.entryType == DirEntryType.INVALID) {
            reader.seek(startPos + STRUCTURE_SIZE);
            return;
        }

        this.entryColor = reader.readUnsignedByte();
        this.leftSib = Integer.toUnsignedLong(reader.readInt());
        this.rightSib = Integer.toUnsignedLong(reader.readInt());
        this.child = Integer.toUnsignedLong(reader.readInt());

        byte[] guidBytes = new byte[CLSID_LENGTH];
        reader.readFully(guidBytes);
        this.clsid = bytesToUUID(guidBytes);

        this.userFlags = Integer.toUnsignedLong(reader.readInt());
        this.createTime = reader.readLong();
        this.modifyTime = reader.readLong();
        this.sectStart = Integer.toUnsignedLong(reader.readInt());
        this.size = Integer.toUnsignedLong(reader.readInt());
        reader.readInt(); // Padding
    }

    /**
     * Writes the directory entry.
     */
    void write(DataOutput writer) throws IOException {
        // Name is a fixed array buffer that contains a Unicode string with zero terminator and the rest are zeroes.
        byte[] nameBuf = new byte[NAME_BUF_LENGTH];
        int nameByteCount;
        if (this.name != null && !this.name.isEmpty()) {
            // Convert full name to Unicode (UTF16LE).
            byte[] allNameBuf = this.name.getBytes(UNICODE);

            // We must have space for the name plus zero terminator in the fixed‑size buffer.
            if (allNameBuf.length > NAME_BUF_LENGTH - 2) {
                throw new IllegalStateException(String.format(
                        "The name '%s' is too long for writing to structured storage.", this.name));
            }

            System.arraycopy(allNameBuf, 0, nameBuf, 0, allNameBuf.length);

            // The number of bytes must include 16 bit zero terminator.
            nameByteCount = allNameBuf.length + 2;
        } else {
            nameByteCount = 0;
        }

        writer.write(nameBuf);
        writer.writeShort(nameByteCount);
        writer.writeByte(this.entryType);
        writer.writeByte(this.entryColor);
        writer.writeInt((int) this.leftSib);
        writer.writeInt((int) this.rightSib);
        writer.writeInt((int) this.child);
        writer.write(uuidToBytes(this.clsid));
        writer.writeInt((int) this.userFlags);
        writer.writeLong(this.createTime);
        writer.writeLong(this.modifyTime);
        writer.writeInt((int) this.sectStart);
        writer.writeInt((int) this.size);
        writer.writeInt(0); // Padding
    }

    // Helper: convert 16 byte array to UUID
    private static UUID bytesToUUID(byte[] bytes) {
        ByteBuffer bb = ByteBuffer.wrap(bytes);
        long most = bb.getLong();
        long least = bb.getLong();
        return new UUID(most, least);
    }

    // Helper: convert UUID to 16 byte array
    private static byte[] uuidToBytes(UUID uuid) {
        ByteBuffer bb = ByteBuffer.allocate(16);
        bb.putLong(uuid.getMostSignificantBits());
        bb.putLong(uuid.getLeastSignificantBits());
        return bb.array();
    }
}

/**
 * Directory entry type.
 */
final class DirEntryType {
    private DirEntryType() { }
    static final int INVALID = 0; // unknown storage type
    static final int ROOT = 5; // element is a root storage
    static final int STORAGE = 1; // element is a storage object
    static final int STREAM = 2; // element is a stream object
}

/**
 * Directory entry color for binary tree stuff. I don't really use it.
 */
final class DirEntryColor {
    private DirEntryColor() { }
    static final int BLACK = 0;
    static final int RED = 1;
}
