package org.aspose.diagram;

final class PalStreamUtil {

    // Prevent instantiation
    private PalStreamUtil() {
    }

    /**
     * Copies the contents of a Stream to a byte array.
     *
     * @param stream the source stream (external type, assumed to provide getLength(),
     *               canSeek(), setPosition(long), read(byte[],int,int), close())
     * @param close  whether to close the stream after copying
     * @return a byte array containing the stream data
     */
    static byte[] copyStreamToByteArray(Stream stream, boolean close) {
        int length = (int) stream.getLength();
        byte[] data = null;
        if (length == 0) {
            if (stream.canSeek()) {
                stream.setPosition(0);
            }
            data = new byte[4096];
            MemoryStream dest = new MemoryStream();
            while (true) {
                int size = stream.read(data, 0, data.length);
                if (size > 0) {
                    dest.write(data, 0, size);
                } else {
                    break;
                }
            }
            return dest.toArray();
        } else {
            data = new byte[length];
            if (stream.canSeek()) {
                stream.setPosition(0);
            }
            stream.read(data, 0, length);
        }

        if (close) {
            stream.close();
        }
        return data;
    }
}
