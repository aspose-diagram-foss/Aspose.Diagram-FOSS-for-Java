package org.aspose.diagram;

import java.util.Hashtable;
import java.util.UUID;
import java.io.ByteArrayOutputStream;

/**
 * When I read all structured storage into memory, I read it into MemoryStream and MemoryStorage objects.
 * This represents a directory that can contain other files (streams and storages).
 * The key is the name of the element.
 *
 */
class MemoryStorage extends Hashtable<String, Object> {

    private UUID mClsid = new UUID(0L, 0L); // equivalent to Guid.Empty

    /**
     * Creates a storage with an empty guid.
     */
    MemoryStorage() {
        this(new UUID(0L, 0L));
    }

    /**
     * Creates a storage with a specified guid.
     */
    MemoryStorage(UUID clsid) {
        super();
        mClsid = clsid;
    }

    void add(String name, ByteArrayOutputStream stream) {
        super.put(name, stream);
    }

    void add(String name, Stream stream) {
        super.put(name, stream);
    }

    void add(String name, MemoryStorage storage) {
        super.put(name, storage);
    }

    /** Number of contained streams/storages. */
    int getCount() {
        return super.size();
    }

    /** Key at the specified index (iteration order of the underlying Hashtable). */
    String getKey(int index) {
        int i = 0;
        for (String key : super.keySet()) {
            if (i++ == index)
                return key;
        }
        throw new IndexOutOfBoundsException();
    }

    /** Value at the specified index (iteration order of the underlying Hashtable). */
    Object getByIndex(int index) {
        int i = 0;
        for (Object value : super.values()) {
            if (i++ == index)
                return value;
        }
        throw new IndexOutOfBoundsException();
    }

    void removeMemoryStream(String name) {
        if (!super.containsKey(name)) {
            throw new IllegalStateException(String.format("Cannot find stream '%s' in the storage.", name));
        }
        super.remove(name);
    }

    /**
     * Gets a stream by the specified name or null. Sets the stream position to 0.
     */
    MemoryStream getStream(String name) {
        Object value = this.get(name);
        if (value == null) {
            return null;
        }
        if (value instanceof MemoryStream) {
            MemoryStream result = (MemoryStream) value;
            result.setPosition(0);
            return result;
        }
        if (value instanceof ByteArrayOutputStream) {
            ByteArrayOutputStream baos = (ByteArrayOutputStream) value;
            MemoryStream result = new MemoryStream(baos.toByteArray());
            result.setPosition(0);
            return result;
        }
        throw new IllegalStateException("Unknown stream type in the storage.");
    }

    /**
     * Gets a stream by the specified name or throws. Sets the stream position to 0.
     */
    MemoryStream fetchStream(String name) {
        MemoryStream result = getStream(name);
        if (result == null) {
            throw new IllegalStateException(String.format("Cannot find stream '%s' in the storage.", name));
        }
        return result;
    }

    MemoryStorage getStorage(String name) {
        return (MemoryStorage) this.get(name);
    }

    MemoryStorage fetchStorage(String name) {
        MemoryStorage result = getStorage(name);
        if (result == null) {
            throw new IllegalStateException(String.format("Cannot find storage '%s'.", name));
        }
        return result;
    }

    UUID getClsid() {
        return mClsid;
    }

    void setClsid(UUID value) {
        mClsid = value;
    }
}
