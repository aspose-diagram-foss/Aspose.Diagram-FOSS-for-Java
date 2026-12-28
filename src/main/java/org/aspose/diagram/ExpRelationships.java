package org.aspose.diagram;

import java.util.ArrayList;

/**
 */
class ExpRelationships {

    static void writePkgRels(Diagram diagram, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;

        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.openxmlformats.org/package/2006/relationships/metadata/core-properties",
                "docProps/core.xml", null);
        list.add(rel);

        if (diagram.getDocumentProps() != null && diagram.getDocumentProps().getPreviewPicture() != null) {
            rel = new DataRelationship("rId" + startRid++,
                    "http://schemas.openxmlformats.org/package/2006/relationships/metadata/thumbnail",
                    "docProps/thumbnail.emf", null);
            list.add(rel);
        }
        if (diagram.getRibbonX() != null && diagram.getRibbonX().length() > 0) {
            rel = new DataRelationship("rId" + startRid++,
                    "http://schemas.microsoft.com/office/2007/relationships/ui/extensibility",
                    "visio/customUI/customUI1.xml", null);
            list.add(rel);
        }
        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.microsoft.com/visio/2010/relationships/document",
                "visio/document.xml", null);
        list.add(rel);

        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.openxmlformats.org/officeDocument/2006/relationships/custom-properties",
                "docProps/custom.xml", null);
        list.add(rel);

        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.openxmlformats.org/officeDocument/2006/relationships/extended-properties",
                "docProps/app.xml", null);
        list.add(rel);

        writeRelations(writer, list);
    }

    static void writeDocumentRels(Diagram diagram, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;

        if (diagram.getMasters() != null && diagram.getMasters().size() > 0) {
            rel = new DataRelationship("rId" + startRid++,
                    "http://schemas.microsoft.com/visio/2010/relationships/masters",
                    "masters/masters.xml", null);
            list.add(rel);
        }

        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.microsoft.com/visio/2010/relationships/pages",
                "pages/pages.xml", null);
        list.add(rel);

        rel = new DataRelationship("rId" + startRid++,
                "http://schemas.microsoft.com/visio/2010/relationships/windows",
                "windows.xml", null);
        list.add(rel);

        if (diagram.getSolutionXMLs() != null && diagram.getSolutionXMLs().size() > 0) {
            rel = new DataRelationship("rId" + startRid++,
                    "http://schemas.microsoft.com/visio/2010/relationships/solutions",
                    "solutions/solutions.xml", null);
            list.add(rel);
        }

        if (diagram.getPages() != null && diagram.getPages().haveComments()) {
            rel = new DataRelationship("rId" + startRid++,
                    "http://schemas.microsoft.com/visio/2010/relationships/comments",
                    "comments.xml", null);
            list.add(rel);
        }

        if (diagram.getThemes() != null && diagram.getThemes().size() > 0) {
            int count = 1;
            for (Theme theme : diagram.getThemes()) {
                if (theme.m_KeepFn == null) {
                    continue;
                }
                rel = new DataRelationship("rId" + startRid++,
                        "http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme",
                        "theme/theme" + (count++) + ".xml", null);
                list.add(rel);
            }
        }

        if (diagram.getOpenXMLKeepData() != null && diagram.getOpenXMLKeepData().hasValidation) {
            rel = new DataRelationship("rId" + startRid++,
                    VsdxConst.VALIDATION,
                    "validation.xml", null);
            list.add(rel);
        }

        if (diagram.getDataConnections() != null && diagram.getDataConnections().size() > 0) {
            rel = new DataRelationship("rId" + startRid++,
                    VsdxConst.DATA_CONNECTIONS,
                    "data/connections.xml", null);
            list.add(rel);
        }

        writeRelations(writer, list);
    }

    static void writeMastersRels(MasterCollection masters, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;

        for (Master master : masters) {
            rel = new DataRelationship(master.getRelId(),
                    "http://schemas.microsoft.com/visio/2010/relationships/master",
                    "master" + startRid + ".xml", null);
            startRid++;
            list.add(rel);
        }

        writeRelations(writer, list);
    }

    static void writePageMasterRels(Page page, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;


        writeRelations(writer, list);
    }

    static void writeSolutionsRels(SolutionXMLCollection solutions, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;

        for (SolutionXML solution : solutions) {
            rel = new DataRelationship("rId" + startRid,
                    "http://schemas.microsoft.com/visio/2010/relationships/solution",
                    "solution" + startRid + ".xml", null);
            startRid++;
            list.add(rel);
        }

        writeRelations(writer, list);
    }

    static void writePagesRels(PageCollection pages, XmlTextWriter writer) {
        ArrayList<DataRelationship> list = new ArrayList<DataRelationship>();

        int startRid = 1;
        DataRelationship rel = null;

        for (Page page : pages) {
            rel = new DataRelationship("rId" + startRid,
                    "http://schemas.microsoft.com/visio/2010/relationships/page",
                    "page" + startRid + ".xml", null);
            startRid++;
            list.add(rel);
        }

        writeRelations(writer, list);
    }

    static void writeRelations(XmlTextWriter writer, ArrayList<DataRelationship> relList) {
        writer.writeStartDocument(true);
        writer.writeStartElement("Relationships");
        writer.writeAttributeString(null, "xmlns", null,
                "http://schemas.openxmlformats.org/package/2006/relationships");

        for (int i = 0; i < relList.size(); i++) {
            DataRelationship rel = relList.get(i);
            writeOneRelationship(writer, rel);
        }

        writer.writeEndElement(); // end of root element
        writer.writeEndDocument();
        writer.flush();
    }

    static void writeOneRelationship(XmlTextWriter writer, DataRelationship rel) {
        writer.writeStartElement("Relationship");
        writer.writeAttributeString("Id", rel.id);
        writer.writeAttributeString("Type", rel.type);
        writer.writeAttributeString("Target", OpenXMLUtil.encodeString(rel.target));
        if (rel.targetMode != null && rel.targetMode.length() != 0) {
            writer.writeAttributeString("TargetMode", rel.targetMode);
        }
        writer.writeEndElement();
    }
}
