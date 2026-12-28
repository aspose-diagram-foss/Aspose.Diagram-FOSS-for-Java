package org.aspose.diagram;

import java.io.DataOutput;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Compatibility class for System.IO.BinaryWriter.
 * Writes little-endian values (the .NET convention) to a Stream.
 */
class BinaryWriter implements DataOutput, AutoCloseable {

    private final Stream stream;

    public BinaryWriter(Stream stream, Charset charset) {
        this.stream = stream;
    }

    public Stream getBaseStream() {
        return stream;
    }

    @Override
    public void write(int b) {
        stream.write(b);
    }

    @Override
    public void write(byte[] b) {
        stream.write(b, 0, b.length);
    }

    @Override
    public void write(byte[] b, int off, int len) {
        stream.write(b, off, len);
    }

    @Override
    public void writeBoolean(boolean v) {
        write(v ? 1 : 0);
    }

    @Override
    public void writeByte(int v) {
        write(v);
    }

    @Override
    public void writeShort(int v) {
        write(v & 0xFF);
        write((v >> 8) & 0xFF);
    }

    @Override
    public void writeChar(int v) {
        writeShort(v);
    }

    @Override
    public void writeInt(int v) {
        for (int i = 0; i < 4; i++) {
            write((v >> (8 * i)) & 0xFF);
        }
    }

    @Override
    public void writeLong(long v) {
        for (int i = 0; i < 8; i++) {
            write((int) (v >> (8 * i)) & 0xFF);
        }
    }

    @Override
    public void writeFloat(float v) {
        writeInt(Float.floatToIntBits(v));
    }

    @Override
    public void writeDouble(double v) {
        writeLong(Double.doubleToLongBits(v));
    }

    @Override
    public void writeBytes(String s) {
        write(s.getBytes(StandardCharsets.US_ASCII));
    }

    @Override
    public void writeChars(String s) {
        for (int i = 0; i < s.length(); i++) {
            writeChar(s.charAt(i));
        }
    }

    @Override
    public void writeUTF(String s) {
        byte[] b = s.getBytes(StandardCharsets.UTF_8);
        writeShort(b.length);
        write(b);
    }


    public void Write(int v) {
        write(v);
    }

    public void Write(byte[] b) {
        write(b);
    }

    public void Write(byte[] b, int off, int len) {
        write(b, off, len);
    }

    @Override
    public void close() {
        // The underlying stream is owned by the caller.
    }
}
