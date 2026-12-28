package org.aspose.diagram;

/**
 * Wraps a stream for all operations except close and dispose, which
 * merely flush the stream and prevent further operations from being
 * carried out using this wrapper.
 *
 */
final class NonClosingStreamWrapper extends Stream {

    /** Stream wrapped by this wrapper */
    private Stream stream;

    /** Whether this stream has been closed or not */
    private boolean closed = false;

    /**
     * Creates a new instance of the class, wrapping the specified stream.
     *
     * @param stream The stream to wrap. Must not be null.
     * @throws ArgumentNullException if {@code stream} is null
     */
    NonClosingStreamWrapper(Stream stream) {
        if (stream == null) {
            throw new ArgumentNullException("stream");
        }
        this.stream = stream;
    }

    /**
     * Gets the underlying stream.
     *
     * @return the wrapped {@link Stream}
     */
    Stream getBaseStream() {
        return stream;
    }

    /**
     * Throws an {@link InvalidOperationException} if the wrapper is closed.
     */
    private void checkClosed() {
        if (closed) {
            throw new InvalidOperationException("Wrapper has been closed or disposed");
        }
    }

    /** {@inheritDoc} */
    @Override
    public boolean isCanRead() {
        return closed ? false : stream.isCanRead();
    }

    /** {@inheritDoc} */
    @Override
    public boolean isCanSeek() {
        return closed ? false : stream.isCanSeek();
    }

    /** {@inheritDoc} */
    @Override
    public boolean isCanWrite() {
        return closed ? false : stream.isCanWrite();
    }

    /** {@inheritDoc} */
    @Override
    public void close() {
        if (!closed) {
            stream.flush();
        }
        closed = true;
    }

    /** {@inheritDoc} */
    @Override
    public void flush() {
        checkClosed();
        stream.flush();
    }

    /** {@inheritDoc} */
    @Override
    public long getLength() {
        checkClosed();
        return stream.getLength();
    }

    /** {@inheritDoc} */
    @Override
    public long getPosition() {
        checkClosed();
        return stream.getPosition();
    }

    /** {@inheritDoc} */
    @Override
    public void setPosition(long value) {
        checkClosed();
        stream.setPosition(value);
    }

    /** {@inheritDoc} */
    @Override
    public int read(byte[] buffer, int offset, int count) {
        checkClosed();
        return stream.read(buffer, offset, count);
    }

    /** {@inheritDoc} */
    @Override
    public byte readByte() {
        checkClosed();
        return stream.readByte();
    }

    /** {@inheritDoc} */
    @Override
    public long seek(long offset, int origin) {
        checkClosed();
        return stream.seek(offset, origin);
    }

    /** {@inheritDoc} */
    @Override
    public void setLength(long value) {
        checkClosed();
        stream.setLength(value);
    }

    /** {@inheritDoc} */
    @Override
    public void write(byte[] buffer, int offset, int count) {
        checkClosed();
        stream.write(buffer, offset, count);
    }

    /** {@inheritDoc} */
    @Override
    public void writeByte(byte value) {
        checkClosed();
        stream.writeByte(value);
    }
}
