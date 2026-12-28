package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/**
 * Compatibility class for System.IO.Stream.
 * Canonical in-memory stream backed by a byte array. Supports both the
 * getPosition()/setPosition() accessor style and the public Position field
 */
public class Stream implements AutoCloseable {

    public long Position = 0;

    protected byte[] buffer;
    protected int length;
    private boolean closed;

    public Stream() {
        this.buffer = new byte[0];
    }

    public Stream(byte[] data) {
        this.buffer = data != null ? data : new byte[0];
        this.length = buffer.length;
    }

    public Stream(InputStream in) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int r;
            while ((r = in.read(buf)) != -1) {
                baos.write(buf, 0, r);
            }
            this.buffer = baos.toByteArray();
            this.length = buffer.length;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ---------- java-style API ----------

    public int read(byte[] b, int off, int len) {
        if (closed) {
            return -1;
        }
        int p = (int) Position;
        if (p >= length) {
            return -1;
        }
        int n = Math.min(len, length - p);
        System.arraycopy(buffer, p, b, off, n);
        Position += n;
        return n;
    }

    public int read() {
        byte[] one = new byte[1];
        return read(one, 0, 1) == 1 ? (one[0] & 0xFF) : -1;
    }

    /**
     * java.io.RandomAccessFile-compatible single-byte read.
     *
     * @return the byte read.
     */
    public byte readByte() {
        int b = read();
        if (b < 0) {
            throw new RuntimeException("Unable to read beyond the end of the stream.");
        }
        return (byte) b;
    }

    public void writeByte(byte value) {
        write(value);
    }

    public void write(byte[] b, int off, int len) {
        if (len <= 0) {
            return;
        }
        ensureCapacity((int) Position + len);
        System.arraycopy(b, off, buffer, (int) Position, len);
        Position += len;
        if (Position > length) {
            length = (int) Position;
        }
    }

    public void write(int b) {
        write(new byte[]{(byte) b}, 0, 1);
    }

    public void write(byte[] b) {
        write(b, 0, b.length);
    }

    /**
     * Returns an OutputStream view of this stream (writes append at the current position).
     *
     * @return an OutputStream view of this stream.
     */
    public java.io.OutputStream toOutputStream() {
        return new java.io.OutputStream() {
            @Override
            public void write(int b) {
                Stream.this.write(b);
            }

            @Override
            public void write(byte[] b, int off, int len) {
                Stream.this.write(b, off, len);
            }

            @Override
            public void close() {
                // Closing the stream view closes the underlying stream, so that
                // e.g. ZipOutputStream.close() flushes a file-backed stream to disk.
                Stream.this.close();
            }
        };
    }

    public long seek(long offset, int origin) {
        if (origin == SeekOrigin.Begin) {
            Position = offset;
        } else if (origin == SeekOrigin.End) {
            Position = length + offset;
        } else {
            Position += offset;
        }
        return Position;
    }

    /**
     * Absolute seek (convenience used by translated structured-storage code).
     *
     * @param offset the new absolute position
     * @return the new absolute position.
     */
    public long seek(long offset) {
        Position = offset;
        return Position;
    }

    public long position() {
        return Position;
    }

    public void position(long p) {
        Position = p;
    }

    /**
     * The current position within the stream.
     *
     * @return the current position within the stream.
     */
    public long getPosition() {
        return Position;
    }

    public void reset() {
        setPosition(0);
    }

    /**
     * Sets the current position within the stream.
     *
     * @param p the new current position within the stream.
     */
    public void setPosition(long p) {
        Position = p;
    }

    /**
     * java.io.RandomAccessFile-compatible alias used by the structured-storage port.
     *
     * @return java.io.RandomAccessFile-compatible alias used by the structured-storage port.
     */
    public long getFilePointer() {
        return Position;
    }

    public long length() {
        return length;
    }

    /**
     * The number of bytes in the stream.
     *
     * @return the number of bytes in the stream.
     */
    public long getLength() {
        return length;
    }

    /**
     * Sets the number of bytes in the stream.
     *
     * @param l the new number of bytes in the stream.
     */
    public void setLength(long l) {
        if (l > length) {
            ensureCapacity((int) l);
            Arrays.fill(buffer, length, (int) l, (byte) 0);
        }
        length = (int) l;
        if (Position > length) {
            Position = length;
        }
    }

    /**
     * The underlying byte buffer.
     *
     * @return the underlying byte buffer.
     */
    public byte[] getBuffer() {
        return buffer;
    }

    public byte[] toArray() {
        return Arrays.copyOf(buffer, length);
    }

    public byte[] toByteArray() {
        return toArray();
    }

    /**
     * Returns a view over the whole buffer, independent of the current position.
     *
     * @return a view over the whole buffer, independent of the current position.
     */
    public InputStream getInputStream() {
        return new ByteArrayInputStream(buffer, 0, length);
    }

    public void flush() {
        // Nothing to flush for an in-memory stream.
    }

    // ---------- .NET capability checks ----------

    public boolean canSeek() {
        return !closed;
    }

    public boolean canRead() {
        return !closed;
    }

    public boolean canWrite() {
        return !closed;
    }

    /**
     * Indicates whether the stream supports seeking.
     *
     * @return true if the stream supports seeking.
     */
    public boolean isCanSeek() {
        return canSeek();
    }

    /**
     * Indicates whether the stream supports reading.
     *
     * @return true if the stream supports reading.
     */
    public boolean isCanRead() {
        return canRead();
    }

    /**
     * Indicates whether the stream supports writing.
     *
     * @return true if the stream supports writing.
     */
    public boolean isCanWrite() {
        return canWrite();
    }

    @Override
    public void close() {
        closed = true;
    }

   
    public void copyTo(Stream dest) {
    	MiscUtils.copyStream(this, dest);
    }

    private void ensureCapacity(int cap) {
        if (buffer.length < cap) {
            buffer = Arrays.copyOf(buffer, Math.max(cap, buffer.length * 2 + 1));
        }
    }
}
