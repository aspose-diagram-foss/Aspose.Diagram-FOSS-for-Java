package org.aspose.diagram;


class DataKeepOriginFile {
    Stream data = null;
    ZipArchive zFile = null;

    void loadData(Stream s) {
        long len = s.getLength();
        if (len > Integer.MAX_VALUE) {
            throw new DiagramException("File Size is too large to process...");
        }

        int ilen = (int) len;

        data = new MemoryStream(ilen);

        byte[] buffer = new byte[1024];
        int readLen;
        do {
            readLen = s.read(buffer, 0, buffer.length);
            data.write(buffer, 0, readLen);
        } while (readLen > 0);

        data.setPosition(0);

        zFile = new ZipArchive(data, ZipArchiveMode.READ, true);
    }

    void close() {
        data = null;
    }
}
