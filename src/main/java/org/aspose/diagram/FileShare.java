package org.aspose.diagram;

/**
 * Compatibility class for System.IO.FileShare (an enum in .NET).
 */
final class FileShare {
    private FileShare() { /* prevent instantiation */ }

    public static final int None = 0;
    public static final int Read = 1;
    public static final int Write = 2;
    public static final int ReadWrite = 3;
    public static final int Delete = 4;
    public static final int Inheritable = 16;

    public static final int NONE = None;
    public static final int READ = Read;
    public static final int WRITE = Write;
    public static final int READ_WRITE = ReadWrite;
    public static final int READWRITE = ReadWrite;
    public static final int DELETE = Delete;
}
