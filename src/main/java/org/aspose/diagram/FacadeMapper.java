package org.aspose.diagram;

/**
 * It is facade behind which we define right mapper to work with.
 */
class FacadeMapper {
    // Private fields
    private Diagram m_diagram;
    private LoadOptions m_options;

    // Public constructor
    FacadeMapper(Diagram diagram, LoadOptions options) {
        this.m_diagram = diagram;
        this.m_options = options;
    }

    // Public methods

    void load(String file) throws Exception {
        m_diagram.clearChanged();
        String ext = Path.getExtension(file).toLowerCase();
        switch (ext) {
            case ".vsdx":
            case ".vstx":
            case ".vssx":
            case ".vsdm":
            case ".vstm":
            case ".vssm":
                load(file, LoadFileFormat.VSDX);
                break;
            default:
                Except.diagramException(Resource.getString("fileexterr", ext));
                break;
        }
        m_diagram.clearChanged();
    }

    void load(Stream stream) throws Exception {
        if (!stream.canSeek()) {
            Except.diagramException(Resource.getString("streamseekerr"));
        }
        stream.seek(0, SeekOrigin.BEGIN);
        load(stream, LoadFileFormat.VSDX);
    }

    void load(java.io.InputStream stream) throws Exception {
        load(new Stream(stream));
    }

    void load(String file, int format) throws Exception {
        Mapper mapper = null;
        switch (format) {
            case LoadFileFormat.VSDX:
            case LoadFileFormat.VSTX:
            case LoadFileFormat.VSSX:
            case LoadFileFormat.VSDM:
            case LoadFileFormat.VSTM:
            case LoadFileFormat.VSSM:
                VsdxOpcHelper help = new VsdxOpcHelper(file);
                mapper = new DiagramMapperVsdx(m_diagram, help, m_options);
                try (Stream stream = new FileStream(file, FileMode.OPEN, FileAccess.READ, FileShare.READWRITE)) {
                    this.loadOpenXMLKeepData(stream, m_diagram);
                }
                mapper.load();
                break;
        }
    }

    void load(java.io.InputStream stream, int format) throws Exception {
        load(new Stream(stream), format);
    }

    void load(Stream stream, int format) throws Exception {
        Mapper mapper = null;
        NonClosingStreamWrapper nonClosingStream = new NonClosingStreamWrapper(stream);
        switch (format) {
            case LoadFileFormat.VSDX:
            case LoadFileFormat.VSTX:
            case LoadFileFormat.VSSX:
            case LoadFileFormat.VSDM:
            case LoadFileFormat.VSTM:
            case LoadFileFormat.VSSM:
                MemoryStream ms = new MemoryStream();
                MiscUtils.copyStreamFromSrc(stream, ms);
                ms.setPosition(0);
                this.loadOpenXMLKeepData(ms, m_diagram);
                // Read the OPC package from the in-memory copy: the wrapper stream's
                // position is at the end after the copy above, and its inherited
                // getInputStream() would yield an empty buffer.
                mapper = new DiagramMapperVsdx(m_diagram, new VsdxOpcHelper(ms), m_options);
                mapper.load();
                break;
        }
    }

    void save(String file, int format) {
        switch (format) {
            case SaveFileFormat.VSDX:
            case SaveFileFormat.VSTX:
            case SaveFileFormat.VSSX:
            case SaveFileFormat.VSDM:
            case SaveFileFormat.VSTM:
            case SaveFileFormat.VSSM:
                Mapper mapper = new DiagramMapperVsdx(m_diagram, File.create(file), format);
                mapper.save();
                break;
        }
    }

    void save(Stream stream, int format) {
        NonClosingStreamWrapper nonClosingStream = new NonClosingStreamWrapper(stream);
        switch (format) {
            case SaveFileFormat.VSDX:
            case SaveFileFormat.VSTX:
            case SaveFileFormat.VSSX:
            case SaveFileFormat.VSDM:
            case SaveFileFormat.VSTM:
            case SaveFileFormat.VSSM:
                Mapper mapper = new DiagramMapperVsdx(m_diagram, stream, format);
                mapper.save();
                break;
        }
    }

    void save(java.io.InputStream stream, int format) {
        save(new Stream(stream), format);
    }

    void loadOpenXMLKeepData(Stream stream, Diagram diagram) {
        diagram.openXMLKeepData = new DataKeepWhole(diagram);
        diagram.openXMLKeepData.originFile = new DataKeepOriginFile();
        diagram.openXMLKeepData.originFile.loadData(stream);
    }
}
