package org.aspose.diagram;

import java.io.IOException;
import java.util.zip.ZipOutputStream;

/**
 * Compatibility class for System.IO.Compression.ZipArchiveEntry.
 * Either a read entry backed by in-memory data, or a write entry writing
 * into the archive's ZipOutputStream.
 */
class ZipArchiveEntry {

    private final String name;
    private final byte[] data;      // non-null for READ entries
    private final ZipOutputStream zos; // non-null for CREATE entries

    /** READ entry. */
    ZipArchiveEntry(String name, byte[] data) {
        this.name = name;
        this.data = data;
        this.zos = null;
    }

    /** CREATE entry (already open in the ZipOutputStream). */
    ZipArchiveEntry(ZipOutputStream zos) {
        this.name = null;
        this.data = null;
        this.zos = zos;
    }

    public String getName() {
        return name;
    }

    public String getFullName() {
        return name;
    }

    public long getLength() {
        if (data != null) {
            return data.length;
        }
        return 0;
    }

    public DateTime getLastWriteTime() {
        return DateTime.now();
    }

    public void setLastWriteTime(DateTime value) {
        // The timestamp is applied by the writer when the entry is created.
    }

    /**
     * Opens the entry for reading (READ entries) or writing (CREATE entries).
     * The returned Stream implements AutoCloseable; closing a CREATE entry
     * finalizes it in the archive.
     */
    public Stream open() {
        if (data != null) {
            return new MemoryStream(data);
        }
        return new ZipEntryStream(zos);
    }

    public Stream Open() {
        return open();
    }

    /** Stream that forwards writes into the open zip entry. */
    private static class ZipEntryStream extends Stream {

        private final ZipOutputStream zos;

        ZipEntryStream(ZipOutputStream zos) {
            super();
            this.zos = zos;
        }

        @Override
        public void write(byte[] b, int off, int len) {
            if (len <= 0) {
                return;
            }
            try {
                zos.write(b, off, len);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            length += len;
            Position += len;
        }

        @Override
        public void close() {
            try {
                zos.closeEntry();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
