package org.aspose.diagram;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * Compatibility class for System.IO.File.
 */
final class File {

    private File() {
        // static utility class - prevent instantiation
    }

    public static Stream open(String path, int mode, int access, int share) {
        try (FileInputStream in = new FileInputStream(path)) {
            return new Stream(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Stream create(String path) {
        // Truncates/creates the file and returns a writable FileStream.
        try {
            return new FileOutputStreamStream(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
