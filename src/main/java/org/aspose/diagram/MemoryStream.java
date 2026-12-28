package org.aspose.diagram;

/**
 * Compatibility class for System.IO.MemoryStream.
 */
class MemoryStream extends Stream {

    public MemoryStream() {
        super();
    }

    public MemoryStream(int capacity) {
        super();
    }

    public MemoryStream(byte[] data) {
        super(data);
    }

    /**
     * C# MemoryStream(byte[] buffer, int index, int count).
     * Copies the slice of the given array (the port's Stream is always writable,
     * so the C# 'writable' flag has no effect and is accepted for compatibility).
     */
    public MemoryStream(byte[] data, int offset, int count) {
        super(java.util.Arrays.copyOfRange(data, offset, offset + count));
    }

    /** C# MemoryStream(byte[] buffer, int index, int count, bool writable). */
    public MemoryStream(byte[] data, int offset, int count, boolean writable) {
        this(data, offset, count);
    }

    /**
     * Reads the whole input stream into memory.
     * wraps an InputStream.)
     */
    public MemoryStream(java.io.InputStream stream) {
        super();
        try {
            byte[] buf = new byte[8192];
            int n;
            while ((n = stream.read(buf)) != -1) {
                write(buf, 0, n);
            }
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public long getLength() {
        return length();
    }
}
