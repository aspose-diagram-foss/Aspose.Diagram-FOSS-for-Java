package org.aspose.diagram;

import java.nio.charset.StandardCharsets;

/**
 * Compatibility class for System.IO.StreamReader reading UTF-8 text from a Stream.
 */
class StreamReader implements AutoCloseable {

    private final Stream stream;
    private int peeked = -2; // -2 means "no buffered char"

    public StreamReader(Stream s) {
        this.stream = s;
    }

    /** Returns the next character without consuming it, or -1 at end of stream. */
    public int peek() {
        if (peeked == -2) {
            peeked = stream.read();
        }
        return peeked;
    }

    /** Reads the next line without the line terminator, or null at end of stream. */
    public String readLine() {
        StringBuilder sb = new StringBuilder();
        boolean got = false;
        int c;
        while ((c = readOne()) != -1) {
            got = true;
            if (c == '\n') {
                break;
            }
            if (c == '\r') {
                if (peek() == '\n') {
                    readOne();
                }
                break;
            }
            sb.append((char) c);
        }
        return got ? sb.toString() : null;
    }

    /** Reads the rest of the stream as a string. */
    public String readToEnd() {
        StringBuilder sb = new StringBuilder();
        int c;
        while ((c = readOne()) != -1) {
            sb.append((char) c);
        }
        return sb.toString();
    }

    private int readOne() {
        if (peeked != -2) {
            int c = peeked;
            peeked = -2;
            return c;
        }
        return stream.read();
    }

    @Override
    public void close() {
        // The underlying stream is owned by the caller.
    }
}
