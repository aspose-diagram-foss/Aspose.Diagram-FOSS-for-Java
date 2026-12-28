package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/**
 * Compatibility class for System.IO.BinaryReader.
 * Reads little-endian values (the .NET convention) from a Stream.
 * Implements DataInput so it can be passed to the structured-storage code
 * no method throws a checked exception (I/O failures become RuntimeExceptions,
 * matching the .NET exception model).
 */
class BinaryReader implements DataInput {

    private final Stream baseStream;
    private final Charset charset;

    public BinaryReader(Stream stream) {
        this(stream, StandardCharsets.UTF_8);
    }

    public BinaryReader(Stream stream, Charset charset) {
        this.baseStream = stream;
        this.charset = charset;
    }

    public BinaryReader(InputStream stream) {
        this(new MemoryStream(stream));
    }

    public BinaryReader(InputStream stream, Charset charset) {
        this(new MemoryStream(stream), charset);
    }

    public Stream getBaseStream() {
        return baseStream;
    }

    /** java.io.RandomAccessFile-compatible alias used by the structured-storage port. */
    public long getFilePointer() {
        return baseStream.getFilePointer();
    }

    /** java.io.RandomAccessFile-compatible alias used by the structured-storage port. */
    public void seek(long pos) {
        baseStream.seek(pos);
    }

    // ---------- DataInput (little-endian, unchecked) ----------

    @Override
    public void readFully(byte[] b) {
        readFully(b, 0, b.length);
    }

    @Override
    public void readFully(byte[] b, int off, int len) {
        int r = baseStream.read(b, off, len);
        if (r < len) {
            throw new RuntimeException("Unable to read beyond the end of the stream.");
        }
    }

    @Override
    public int skipBytes(int n) {
        long pos = baseStream.getFilePointer();
        baseStream.seek(pos + n);
        return n;
    }

    @Override
    public boolean readBoolean() {
        return readByte() != 0;
    }

    @Override
    public byte readByte() {
        int b = baseStream.read();
        if (b < 0) {
            throw new RuntimeException("Unable to read beyond the end of the stream.");
        }
        return (byte) b;
    }

    @Override
    public int readUnsignedByte() {
        int b = baseStream.read();
        if (b < 0) {
            throw new RuntimeException("Unable to read beyond the end of the stream.");
        }
        return b;
    }

    @Override
    public short readShort() {
        return readInt16();
    }

    @Override
    public int readUnsignedShort() {
        return readUInt16();
    }

    @Override
    public char readChar() {
        return (char) readUInt16();
    }

    @Override
    public int readInt() {
        return readInt32();
    }

    @Override
    public long readLong() {
        return readInt64();
    }

    @Override
    public float readFloat() {
        return Float.intBitsToFloat(readInt32());
    }

    @Override
    public double readDouble() {
        return Double.longBitsToDouble(readInt64());
    }

    @Override
    public String readLine() {
        StringBuilder sb = new StringBuilder();
        int b;
        while ((b = baseStream.read()) >= 0) {
            if (b == '\n') {
                break;
            }
            if (b != '\r') {
                sb.append((char) b);
            }
        }
        return sb.length() == 0 && b < 0 ? null : sb.toString();
    }

    @Override
    public String readUTF() {
        int len = readUInt16();
        byte[] buf = readBytes(len);
        try {
            return new DataInputStream(new ByteArrayInputStream(buf)).readUTF();
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    // ---------- .NET-style helpers ----------

    public byte[] readBytes(int count) {
        byte[] buf = new byte[count];
        int r = baseStream.read(buf, 0, count);
        return r == count ? buf : Arrays.copyOf(buf, Math.max(r, 0));
    }

    public short readInt16() {
        int b0 = baseStream.read();
        int b1 = baseStream.read();
        return (short) (b0 | b1 << 8);
    }

    public int readUInt16() {
        return readInt16() & 0xFFFF;
    }

    public int readInt32() {
        int b0 = baseStream.read();
        int b1 = baseStream.read();
        int b2 = baseStream.read();
        int b3 = baseStream.read();
        return b0 | b1 << 8 | b2 << 16 | b3 << 24;
    }

    public long readUInt32() {
        return readInt32() & 0xFFFFFFFFL;
    }

    public long readInt64() {
        long v = 0;
        for (int i = 0; i < 8; i++) {
            v |= (long) (baseStream.read() & 0xFF) << (8 * i);
        }
        return v;
    }
}
