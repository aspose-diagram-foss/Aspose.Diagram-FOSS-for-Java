package org.aspose.diagram;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * Compatibility class for System.IO.FileStream.
 * Reads the whole file into memory on construction.
 */
class FileStream extends Stream {

    public FileStream(String fileName, int mode, int access, int share) {
        super();
        byte[] buf = new byte[4096];
        int r;
        try (FileInputStream in = new FileInputStream(fileName)) {
            while ((r = in.read(buf)) != -1) {
                write(buf, 0, r);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Position = 0;
    }
}
