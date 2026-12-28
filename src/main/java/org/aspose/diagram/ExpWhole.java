package org.aspose.diagram;

class ExpWhole {

    static void writeToZip(Diagram diagram, Stream stream, int format) {
        ExpWholeImpl expImpl = new ExpWholeImpl(diagram, stream, format);
        expImpl.write();
    }

    static void writeToZip(Diagram diagram, java.io.InputStream stream, int format) {
        writeToZip(diagram, new Stream(stream), format);
    }
}
