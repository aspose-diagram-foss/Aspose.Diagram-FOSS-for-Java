package org.aspose.diagram;

/**
 * Compatibility class for System.IO.Path (subset).
 */
class Path {

    private Path() {
    }

    /**
     * Returns the extension (including the period) of the specified path,
     * or an empty string when the path has no extension.
     */
    public static String getExtension(String path) {
        if (path == null) {
            return null;
        }
        int dot = path.lastIndexOf('.');
        int sep = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
        if (dot <= sep) {
            return "";
        }
        return path.substring(dot);
    }

    /**
     * Returns the file name and extension of the specified path string.
     */
    public static String getFileName(String path) {
        if (path == null) {
            return null;
        }
        int sep = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
        return path.substring(sep + 1);
    }
}
