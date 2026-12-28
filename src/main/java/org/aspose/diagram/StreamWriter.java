package org.aspose.diagram;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/**
 * Compatibility class for System.IO.StreamWriter.
 */
class StreamWriter implements AutoCloseable {

    private final OutputStreamWriter writer;

    public StreamWriter(String path) {
        try {
            this.writer = new OutputStreamWriter(new FileOutputStream(path), Charset.defaultCharset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public StreamWriter(java.io.OutputStream stream) {
        this.writer = new OutputStreamWriter(stream, Charset.defaultCharset());
    }

    public void writeLine(String value) {
        try {
            writer.write(value);
            writer.write(System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void write(String value) {
        try {
            writer.write(value);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void flush() {
        try {
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
