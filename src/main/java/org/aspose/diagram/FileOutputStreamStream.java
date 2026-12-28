package org.aspose.diagram;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * A write-through Stream backed by a java.io.FileOutputStream.
 * Used by File.create(String) so that saved packages actually reach disk;
 * closing the stream (which happens when the ZipOutputStream over it closes)
 * flushes and closes the underlying file.
 */
class FileOutputStreamStream extends Stream {

    private final FileOutputStream fos;

    public FileOutputStreamStream(String path) throws IOException {
        this.fos = new FileOutputStream(path);
    }

    @Override
    public void write(byte[] b, int off, int len) {
        try {
            fos.write(b, off, len);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void flush() {
        try {
            fos.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() {
        try {
            fos.flush();
            fos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        super.close();
    }
}
