package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/**
 * Implement this class in Java manually.

This class abstracts the ZIP library.
 */
class PalZipReader {
    private final ZipArchive mZipFile;
    private final Iterator<ZipArchiveEntry> mZipEntriesEnumerator;
    private ZipArchiveEntry mCurrentEntry;

    /**
     * Constructs a PalZipReader from the given stream.
     */
    PalZipReader(Stream stream) {
        this.mZipFile = new ZipArchive(stream, ZipArchiveMode.READ, true);
        this.mZipEntriesEnumerator = this.mZipFile.getEntries().iterator();
    }

    /**
     * Moves to the next entry in the ZIP archive.
     */
    boolean moveToNextEntry() {
        if (this.mZipEntriesEnumerator.hasNext()) {
            this.mCurrentEntry = this.mZipEntriesEnumerator.next();
            return true;
        }
        return false;
    }

    /**
     * Gets the file name of the current ZIP entry.
     */
    String getEntryFileName() {
        return getCurrentEntry().getFullName();
    }

    /**
     * Extracts the content of the current ZIP entry into a new memory stream.
     * The returned stream's position is set to the beginning.
     */
    Stream extractEntryToStream() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (Stream entryStream = getCurrentEntry().open()) {
            byte[] buffer = new byte[8192];
            int len;
            while ((len = entryStream.read(buffer, 0, buffer.length)) != -1) {
                baos.write(buffer, 0, len);
            }
        }
        return new Stream(baos.toByteArray());
    }

    /**
     * Gets the current ZIP entry.
     */
    private ZipArchiveEntry getCurrentEntry() {
        return this.mCurrentEntry;
    }
}
