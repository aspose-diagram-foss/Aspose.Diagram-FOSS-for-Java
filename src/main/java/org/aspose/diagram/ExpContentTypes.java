package org.aspose.diagram;


import java.util.ArrayList;

/**
 */
class ExpContentTypes {
    private Diagram m_diagram;
    private int m_format;
    private XmlTextWriter m_writer;
    private ArrayList m_list;
    private ArrayList m_masterlist;
    private SortedStringList<String> m_defaultTypes = new SortedStringList<String>();
    private SortedStringList<String> m_overrideTypes = new SortedStringList<String>();

    ExpContentTypes(Diagram diagram, XmlTextWriter writer, ArrayList list, int format, ArrayList masterList) {
        this.m_format = format;
        this.m_diagram = diagram;
        this.m_writer = writer;
        this.m_list = list;
        this.m_masterlist = masterList;
        init();
    }

    private void init() {
        addImageTypes();
        if (!m_defaultTypes.containsKey("emf")) {
            m_defaultTypes.put("emf", "image/x-emf");
        }
        m_defaultTypes.put("rels", "application/vnd.openxmlformats-package.relationships+xml");
        m_defaultTypes.put("xml", "application/xml");
        addOleContentTypes();

        if (m_format == SaveFileFormat.VSDX) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.drawing.main+xml");
        } else if (m_format == SaveFileFormat.VSTX) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.template.main+xml");
        } else if (m_format == SaveFileFormat.VSSX) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.stencil.main+xml");
        } else if (m_format == SaveFileFormat.VSDM) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.drawing.macroEnabled.main+xml");
        } else if (m_format == SaveFileFormat.VSSM) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.stencil.macroEnabled.main+xml");
        } else if (m_format == SaveFileFormat.VSTM) {
            m_overrideTypes.put(VsdxConst.OpcPartName.VISIO_DOCUMENT, "application/vnd.ms-visio.template.macroEnabled.main+xml");
        }

        m_overrideTypes.put(VsdxConst.OpcPartName.DOC_CORE_PROPERTIES, "application/vnd.openxmlformats-package.core-properties+xml");
        m_overrideTypes.put(VsdxConst.OpcPartName.DOC_PROPERTIES, "application/vnd.openxmlformats-officedocument.extended-properties+xml");
        m_overrideTypes.put(VsdxConst.OpcPartName.DOC_CUSTOM_PROPERTIES, "application/vnd.openxmlformats-officedocument.custom-properties+xml");
        m_overrideTypes.put(VsdxConst.OpcPartName.MASTERS, "application/vnd.ms-visio.masters+xml");

        for (int i = 0; i < m_diagram.getMasters().size(); i++) {
            Master master = m_diagram.getMasters().get(i);
            m_overrideTypes.put("/visio/masters/master" + (i + 1) + ".xml", "application/vnd.ms-visio.master+xml");
        }

        m_overrideTypes.put(VsdxConst.OpcPartName.PAGES, "application/vnd.ms-visio.pages+xml");
        for (Page page : this.m_diagram.getPages()) {
            m_overrideTypes.put("/visio/pages/page" + (page.getIndex() + 1) + ".xml", "application/vnd.ms-visio.page+xml");
        }

        if (m_diagram.getSolutionXMLs().size() > 0) {
            m_overrideTypes.put(VsdxConst.OpcPartName.SOLUTIONS, "application/vnd.ms-visio.solutions+xml");
            for (SolutionXML solutionXML : this.m_diagram.getSolutionXMLs()) {
                m_overrideTypes.put("/visio/solutions/solution" + (solutionXML.getRelId().substring(3)) + ".xml",
                        "application/vnd.ms-visio.solution+xml");
            }
        }

        if (m_diagram.getDataConnections().size() > 0) {
            m_overrideTypes.put(VsdxConst.OpcPartName.CONNECTIONS, "application/vnd.ms-visio.connections+xml");
        }

        int count = 1;
        for (Theme theme : this.m_diagram.getThemes()) {
            if (theme.m_KeepFn == null) {
                continue;
            }
            m_overrideTypes.put("/visio/theme/theme" + count + ".xml",
                    "application/vnd.openxmlformats-officedocument.theme+xml");
            count++;
        }

        for (Page page : this.m_diagram.getPages()) {
            if (page.getPageSheet().getAnnotations().size() > 0
                    && !m_overrideTypes.containsKey(VsdxConst.OpcPartName.COMMENTS)) {
                m_overrideTypes.put(VsdxConst.OpcPartName.COMMENTS, "application/vnd.ms-visio.comments+xml");
            }
        }

        m_overrideTypes.put(VsdxConst.OpcPartName.WINDOWS, "application/vnd.ms-visio.windows+xml");
    }

    private void addShapeOleContentTypes(Shape shape, ForeignData data, boolean hasActive) {
        String sourceFullName = null;
        String extension = null;
        String application = null;

        if (data != null && data.getForeignType() != ForeignType.OBJECT && data.getForeignType() != ForeignType.INK) {
            if (shape.getShapes() != null) {
                for (Shape child : shape.getShapes()) {
                    addShapeOleContentTypes(child, child.getForeignData(), hasActive);
                }
            }
            return;
        }

        if (data != null) {
            sourceFullName = data.getObjectSourceFullName();
            if (sourceFullName == null || sourceFullName.isEmpty()) {
                extension = FileFormatUtil.fileFormatToExtension(data.getInnerFileFormatType(), ".bin");
                if (data.getInnerFileFormatType() == FileFormatType.PDF
                        || data.isNotDoc()
                        || (shape.getForeignData().getObjectType() & ObjectType.LINKED_OBJECT) != 0
                        || (data.getInnerFileFormatType() == FileFormatType.DOC
                        && (shape.getForeignData().getObjectType() & ObjectType.OLE2_NAMED) != 0)) {
                    extension = ".bin";
                }
            } else if ((shape.getForeignData().getObjectType() & ObjectType.CONTROL) != 0
                    && sourceFullName.indexOf("activeX") != -1) {
                extension = FileFormatUtil.getExtension(sourceFullName);
                hasActive = true;
            } else {
                sourceFullName = "xl/embeddings/" + FileFormatUtil.getFileName(sourceFullName);
                extension = FileFormatUtil.getExtension(sourceFullName);
                if (data.getInnerFileFormatType() == FileFormatType.PDF
                        || data.isNotDoc()
                        || (shape.getForeignData().getObjectType() & ObjectType.LINKED_OBJECT) != 0
                        || (data.getInnerFileFormatType() == FileFormatType.DOC
                        && (shape.getForeignData().getObjectType() & ObjectType.OLE2_NAMED) != 0)) {
                    extension = ".bin";
                }
            }

            switch (extension.substring(1)) {
                case "xls":
                case "xltx":
                case "xltm":
                    application = "application/vnd.ms-excel";
                    break;
                case "xlsx":
                    application = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                    break;
                case "xlsm":
                    application = "application/vnd.ms-excel.sheet.macroEnabled.12";
                    break;
                case "doc":
                case "dot":
                    application = "application/msword";
                    break;
                case "docm":
                    application = "application/vnd.ms-word.document.macroEnabled.12";
                    break;
                case "docx":
                    application = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
                    break;
                case "dotm":
                    application = "application/vnd.ms-word.template.macroEnabled.12";
                    break;
                case "dotx":
                    application = "application/vnd.openxmlformats-officedocument.wordprocessingml.template";
                    break;
                case "ppt":
                    application = "application/vnd.ms-powerpoint";
                    break;
                case "pptm":
                    application = "application/vnd.ms-powerpoint.presentation.macroEnabled.12";
                    break;
                case "pptx":
                    application = "application/vnd.openxmlformats-officedocument.presentationml.presentation";
                    break;
                case "sldx":
                    application = "application/vnd.openxmlformats-officedocument.presentationml.slide";
                    break;
                case "vsd":
                    application = OpcContentType.VSD;
                    break;
                case "vsdx":
                    application = OpcContentType.VSDX;
                    break;
                case "bin":
                    if (hasActive) {
                        application = OpcContentType.ACTIVE_X;
                    } else {
                        application = OpenXMLUtil.CONTENT_TYPE_OLE_OBJECT;
                    }
                    break;
                default:
                    // no action
                    break;
            }

            if (application != null) {
                if (hasActive && m_defaultTypes.containsKey("bin")) {
                    m_defaultTypes.remove(extension.substring(1));
                    m_defaultTypes.put(extension.substring(1), application);
                } else if (!m_defaultTypes.containsKey(extension.substring(1))) {
                    m_defaultTypes.put(extension.substring(1), application);
                }
            }
        }

        // Recursively process child shapes
        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                addShapeOleContentTypes(child, child.getForeignData(), hasActive);
            }
        }
    }

    private void addOleContentTypes() {
        int count = m_diagram.getPages().size();
        boolean hasActive = false;
        for (int i = 0; i < count; i++) {
            Page page = m_diagram.getPages().get(i);
            int sCount = page.getShapes().size();
            for (int j = 0; j < sCount; j++) {
                Shape shape = page.getShapes().get(j);
                addShapeOleContentTypes(shape, shape.getForeignData(), hasActive);
            }
        }

        count = m_diagram.getMasters().size();
        hasActive = false;
        for (int i = 0; i < count; i++) {
            Master master = m_diagram.getMasters().get(i);
            int sCount = master.getShapes().size();
            for (int j = 0; j < sCount; j++) {
                Shape shape = master.getShapes().get(j);
                addShapeOleContentTypes(shape, shape.getForeignData(), hasActive);
            }
        }
    }

    private void addImageTypes() {
        int index = -1;
        String fn = "";
        if (m_list.size() > 0) {
            for (int i = 0; i < m_list.size(); i++) {
                Object obj = m_list.get(i);
                if (obj instanceof DataRelationship) {
                    DataRelationship r = (DataRelationship) obj;
                    index = r.target.lastIndexOf('.') + 1;
                    fn = r.target.substring(index);
                } else if (obj instanceof String) {
                    String name = (String) obj;
                    index = name.lastIndexOf('.') + 1;
                    fn = name.substring(index);
                }
                if (!m_defaultTypes.containsKey(fn)) {
                    addImageInfoToContentTypeList(fn);
                }
            }
        }
        if (m_masterlist.size() > 0) {
            for (int i = 0; i < m_masterlist.size(); i++) {
                DataRelationship r = (DataRelationship) m_masterlist.get(i);
                index = r.target.lastIndexOf('.') + 1;
                fn = r.target.substring(index);
                if (!m_defaultTypes.containsKey(fn)) {
                    addImageInfoToContentTypeList(fn);
                }
            }
        }
    }

    void addImageInfoToContentTypeList(String imgFn) {
        String contentType = null;
        String suffix = null;
        try {
            suffix = imgFn;

            if ("jpeg".equals(suffix)) {
                contentType = "image/" + suffix;
            } else if ("png".equals(suffix)) {
                contentType = "image/" + suffix;
            } else if ("gif".equals(suffix)) {
                contentType = "image/" + suffix;
            } else if ("emf".equals(suffix)) {
                contentType = "image/x-emf";
            } else if ("wmf".equals(suffix)) {
                contentType = "image/x-wmf";
            } else if ("bmp".equals(suffix)) {
                contentType = "image/" + suffix;
            } else if ("tiff".equals(suffix)) {
                contentType = "image/tiff";
            }

        } catch (Exception e) {
            if (imgFn.indexOf(".jpg") != -1) {
                suffix = "jpeg";
                contentType = "image/" + suffix;
            }
        }
        if (contentType != null) {
            m_defaultTypes.put(suffix, contentType);
        }
    }

    void write() {
        m_writer.writeStartDocument(true);
        m_writer.writeStartElement("Types");
        m_writer.writeAttributeString("xmlns", null, "http://schemas.openxmlformats.org/package/2006/content-types");

        // Write default content types.
        for (java.util.Map.Entry<String, String> entry : m_defaultTypes.entrySet()) {
            writeDefault(m_writer, entry.getKey(), entry.getValue());
        }

        // Write overrides for content types.
        for (java.util.Map.Entry<String, String> entry : m_overrideTypes.entrySet()) {
            writeOverride(m_writer, entry.getKey(), entry.getValue());
        }
        m_writer.writeEndElement(); // end of root element
        m_writer.writeEndDocument();

        m_writer.flush();
    }

    private void writeDefault(XmlTextWriter writer, String extension, String contentType) {
        writer.writeStartElement("Default");
        writer.writeAttributeString("Extension", null, extension);
        writer.writeAttributeString("ContentType", null, contentType);
        writer.writeEndElement();
    }

    private void writeOverride(XmlTextWriter writer, String partName, String contentType) {
        writer.writeStartElement("Override");
        writer.writeAttributeString("PartName", partName);
        writer.writeAttributeString("ContentType", contentType);
        writer.writeEndElement();
    }
}
