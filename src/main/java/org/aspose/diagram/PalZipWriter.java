package org.aspose.diagram;

/**
 * Implement this class in Java manually.
 *
 * This class abstracts the ZIP library.
 */
class PalZipWriter {
    private final ZipArchive mZipFile;

    PalZipWriter(Stream dstStream) {
        this.mZipFile = new ZipArchive(dstStream, ZipArchiveMode.Create, true);
    }

    void addEntry(String fileName, Stream srcStream) {
        ZipArchiveEntry entry = mZipFile.CreateEntry(fileName, CompressionLevel.Optimal);
        try (Stream entryStream = entry.Open()) {
            srcStream.copyTo(entryStream);
        }
    }


    void finish() {
        mZipFile.Dispose();
    }
}
