package org.aspose.diagram;

import java.util.ArrayList;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * Typed collection of structured storage directory entries.
 * <p>
 * There is no load method here because reading directory is done sector by sector.
 * </p>
 */
class DirEntryCollection {
    // Backing field for the collection
    private final ArrayList mItems = new ArrayList();

    /**
     * Indexer getter – returns the DirEntry at the given index.
     *
     * @param index zero‑based index
     * @return DirEntry at the index
     */
    DirEntry get(int index) {
        return (DirEntry) mItems.get(index);
    }

    /**
     * Indexer setter – sets the DirEntry at the given index.
     *
     * @param index zero‑based index
     * @param value DirEntry to store
     */
    void set(int index, DirEntry value) {
        mItems.set(index, value);
    }

    /**
     * Gets the number of items in the collection.
     *
     * @return count of entries
     */
    int getCount() {
        return mItems.size();
    }

    /**
     * Adds a DirEntry to the collection.
     *
     * @param dirEntry entry to add
     */
    void add(DirEntry dirEntry) {
        mItems.add(dirEntry);
    }

    /**
     * Finds an entry with the specified name among the direct children of the root storage.
     *
     * @param name entry name to search for
     * @return matching DirEntry or null
     */
    DirEntry getEntryInRoot(String name) {
        DirEntry child = getSafe(this.get(0), this.get(0).getChild());
        return findEntryInSiblings(child, name);
    }

    /**
     * Recursively searches sibling entries for a matching name.
     *
     * @param entry starting entry
     * @param name  name to match
     * @return matching DirEntry or null
     */
    private DirEntry findEntryInSiblings(DirEntry entry, String name) {
        if (entry.getName().equals(name))
            return entry;

        DirEntry left = getSafe(entry, entry.getLeftSib());
        if (left != null) {
            DirEntry result = findEntryInSiblings(left, name);
            if (result != null)
                return result;
        }

        DirEntry right = getSafe(entry, entry.getRightSib());
        if (right != null) {
            DirEntry result = findEntryInSiblings(right, name);
            if (result != null)
                return result;
        }

        return null;
    }

    /**
     * Gets a dir entry if index is not a NoStream value and if index is within the range.
     * Otherwise returns null.
     * FIX 15829 - added checking that item's child is not item itself, so preventing endless looping.
     *
     * @param parentEntry parent entry (may be null)
     * @param childIndex  index of the child
     * @return DirEntry or null
     */
    DirEntry getSafe(DirEntry parentEntry, int childIndex) {
        if (childIndex != DirEntry.NO_STREAM
                && childIndex >= 0
                && childIndex < mItems.size()
                && parentEntry != this.get(childIndex)) {
            return this.get(childIndex);
        } else {
            return null;
        }
    }

    /**
     * Saves directory into a stream, pads it with empty directory entries to a sector boundary.
     *
     * @return MemoryStream containing the serialized directory
     * @throws IOException 
     */
    MemoryStream toMemoryStream() throws IOException {
        MemoryStream stream = new MemoryStream();
        BinaryWriter writer = new BinaryWriter(stream, Encoding.UNICODE);

        for (int i = 0; i < mItems.size(); i++) {
            this.get(i).write(writer);
        }

        // Pad with empty dir entries to the sector boundary.
        DirEntry emptyDirEntry = new DirEntry();
        while (stream.getLength() % Sector.SECTOR_SIZE != 0) {
            emptyDirEntry.write(writer);
        }

        return stream;
    }
}
