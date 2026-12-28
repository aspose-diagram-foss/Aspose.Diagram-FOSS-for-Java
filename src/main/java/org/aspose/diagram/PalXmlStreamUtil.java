package org.aspose.diagram;

import java.io.*;
import java.util.zip.*;
import java.util.*;

/**
 * Utility functions that simplify creating XML readers and writers over zip entries.
 */
final class PalXmlStreamUtil {

    private PalXmlStreamUtil() {
        // static utility class – prevent instantiation
    }

    /**
     * Creates and returns an XML reader for the zip entry with the specified name.
     * Returns null if the entry is not found.
     */
    static XmlTextReader createXmlReader(ZipArchive zFile, String entryName, boolean encodeMSChar) {
        ZipArchiveEntry en = zFile.getEntry(entryName);
        if (en == null) {
            for (ZipArchiveEntry item : zFile.getEntries()) {
                if (item.getFullName().equalsIgnoreCase(entryName)) {
                    en = item;
                    break;
                }
            }
        }
        if (en == null) {
            return null;
        }
        return new XmlTextReader(en.open());
    }

    /**
     * Creates an XML writer for a new entry in the zip archive.
     * The caller must close the returned writer, it finalizes the zip entry.
     */
    static XmlTextWriter createXmlWriter(String entryName, ZipArchive s, boolean encodeMSChar) {
        ZipArchiveEntry entry = s.createEntry(entryName, CompressionLevel.FASTEST);
        entry.setLastWriteTime(DateTime.now());
        XmlTextWriter wtr = new XmlTextWriter(entry.open(), new UTF8Encoding(false), false);
        wtr.setEncodeMSChar(encodeMSChar);
        return wtr;
    }

    /**
     * Java alternative overload: creates an XML writer for a new entry in a raw
     * java.util.zip.ZipOutputStream (used by the code that writes zip archives directly).
     * The caller must close the returned writer, it finalizes the zip entry.
     */
    static XmlTextWriter createXmlWriter(String entryName, java.util.zip.ZipOutputStream s, boolean encodeMSChar) {
        java.util.zip.ZipEntry entry = new java.util.zip.ZipEntry(entryName);
        entry.setTime(new java.util.Date().getTime());
        try {
            s.putNextEntry(entry);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
        XmlTextWriter wtr = new XmlTextWriter(new StreamOutputStreamBridge(s), new UTF8Encoding(false), false);
        wtr.setEncodeMSChar(encodeMSChar);
        return wtr;
    }

    /** Adapter exposing a ZipOutputStream as a org.aspose.diagram.Stream for XmlTextWriter. */
    private static final class StreamOutputStreamBridge extends Stream {
        private final java.util.zip.ZipOutputStream zos;

        StreamOutputStreamBridge(java.util.zip.ZipOutputStream zos) {
            this.zos = zos;
        }

        @Override
        public void write(byte[] b, int off, int len) {
            try {
                zos.write(b, off, len);
            } catch (java.io.IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public void write(int b) {
            try {
                zos.write(b);
            } catch (java.io.IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public void flush() {
            try {
                zos.flush();
            } catch (java.io.IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public void close() {
            try {
                zos.closeEntry();
            } catch (java.io.IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
