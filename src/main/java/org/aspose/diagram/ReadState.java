package org.aspose.diagram;

/**
 * Compatibility class for System.Xml.ReadState (an enum in .NET).
 */
final class ReadState {
    private ReadState() { /* prevent instantiation */ }

    public static final int Initial = 0;
    public static final int Interactive = 1;
    public static final int Error = 2;
    public static final int EndOfFile = 3;
    public static final int Closed = 4;

    public static final int INITIAL = Initial;
    public static final int INTERACTIVE = Interactive;
    public static final int ERROR = Error;
    public static final int END_OF_FILE = EndOfFile;
    public static final int CLOSED = Closed;
}
