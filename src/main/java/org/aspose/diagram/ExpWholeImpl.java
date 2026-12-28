package org.aspose.diagram;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Date;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

class ExpWholeImpl {
    private int drawId = 1;
    private int masterId = 1;
    private Diagram m_diagram = null;
    private Stream _stream = null;
    private int m_format;
    private ZipOutputStream _s = null;
    private ZipArchive _zFile = null;
    private ArrayList m_olelist = new ArrayList();
    private ArrayList m_drawinglist = new ArrayList();
    private ArrayList m_masterdrawinglist = new ArrayList();
    private Hashtable relTable = new Hashtable();
    private Hashtable imageTable = new Hashtable();

    ExpWholeImpl(Diagram diagram, Stream stream, int format) {
        this.m_format = format;
        this.m_diagram = diagram;
        this._stream = stream;
    }

    void write() {
        doPrepare();
        try {
            writeKeepData();
            writeValidation();
            writePkgRels();
            writePreviewPicture();
            writePropsApp();
            writePropsCore();
            writePropsCustom();
            writeDocumentRels();
            writeDrawings();

            if (m_diagram.getMasters().size() > 0) {
                writeMasters();
                writeMastersRels();
                writeMasterContent();
            }
            writePages();
            writePagesRels();
            writePageContent();

            if (m_diagram.getSolutionXMLs().size() > 0) {
                writeSolutions();
                writeSolutionsRels();
                writeSolutionContent();
            }
            if (m_diagram.getDataConnections().size() > 0) {
                writeDataConnections();
            }
            writeThemes();
            writeComments();
            writeDocument();
            writeWindows();

            writeContentTypes(m_drawinglist);
            try {
                _s.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } finally {
        }
    }

    private void writeKeepData() {
        if (m_diagram.getOpenXMLKeepData() == null) {
            return;
        }
        if (m_diagram.getRibbonX() != null && m_diagram.getRibbonX().length() > 0) {
            copyDir("visio/customUI/");
        }
    }

    private void writePagesRels() {
        String pkgRelsFn = "visio/pages/_rels/pages.xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writePagesRels(m_diagram.getPages(), wtr);
        wtr.close();

        for (Page page : m_diagram.getPages()) {
            masterId = 1;
            writePageMasterRels(page);
        }
    }

    private int getMaxDrawingID() {
        int max = 0;
        for (int i = 0; i < m_drawinglist.size(); i++) {
            Object obj = m_drawinglist.get(i);
            if (obj instanceof DataRelationship) {
                int id = PalFormatter.parseInt(((DataRelationship) obj).getId().substring(3));
                if (id > max) {
                    max = id;
                }
            }
        }
        return max;
    }

    private void writePageMasterRels(Page page) {
        ArrayList list = new ArrayList();

        if (m_drawinglist.size() > 0) {
            masterId = getMaxDrawingID() + 1;
        }
        DataRelationship rel = null;
        Hashtable map = new Hashtable();

        addMasterRel(list, page.getShapes(), map, rel);

        list.addAll(m_drawinglist);

        String pkgRelsFn = "visio/pages/_rels/page" + (page.getIndex() + 1) + ".xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeRelations(wtr, list);
        wtr.close();
    }

    private void addMasterRel(ArrayList list, ShapeCollection shapes, Hashtable map, DataRelationship rel) {
        if (shapes == null) {
            return;
        }
        for (int i = shapes.getCount() - 1; i >= 0; i--) {
            Shape shape = shapes.get(i);
            if (shape.getMaster() != null) {
                if (map.containsKey(shape.getMaster().getIndex())) {
                    addMasterRel(list, shape.getShapes(), map, rel);
                    continue;
                }
                rel = new DataRelationship("rId" + masterId,
                        "http://schemas.microsoft.com/visio/2010/relationships/master",
                        "../masters/master" + (shape.getMaster().getIndex() + 1) + ".xml", null);
                masterId++;
                map.put(shape.getMaster().getIndex(), rel);
                list.add(rel);
            } else {
                addMasterRel(list, shape.getShapes(), map, rel);
            }
            addMasterRel(list, shape.getShapes(), map, rel);
        }
    }

    private void writeOleRels(ArrayList list, String name) {
        String pkgRelsFn = name + ".rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeRelations(wtr, list);
        wtr.close();
    }

    private void writeValidation() {
        String fn = "visio/validation.xml";
        if (m_diagram.getValidation() != null && !m_diagram.getValidation().isDefault()) {
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            ExpValidation expValidation = new ExpValidation(m_diagram.getValidation());
            expValidation.write(wtr);
            wtr.close();
        }
    }

    private String addMasterOleObject(Master master, Shape shape, DataRelationship rel) {
        String extension = FileFormatUtil.fileFormatToExtension(shape.getForeignData().getInnerFileFormatType(), ".bin");
        if (shape.getForeignData().getInnerFileFormatType() == FileFormatType.PDF
                || ((shape.getForeignData().getObjectType() & ObjectType.LINKED_OBJECT) != 0)
                || shape.getForeignData().isNotDoc()
                || (shape.getForeignData().getInnerFileFormatType() == FileFormatType.DOC
                && (shape.getForeignData().getObjectType() & ObjectType.OLE2_NAMED) != 0)) {
            extension = ".bin";
        }
        String entryName = "visio/embeddings/OleObject" + drawId + extension;
        String olename = "../embeddings/OleObject" + drawId + extension;
        String foldername = "visio/embeddings/_rels/OleObject" + drawId + extension;
        if (extension.equals(".xlsx") || extension.equals(".docx") || extension.equals(".vsdx")
                || extension.equals(".sldx") || extension.equals(".pptx")) {
            rel = new DataRelationship("rId" + drawId, OpenXMLUtil.REL_TYPE_PACKAGE, olename, null);
        } else {
            rel = new DataRelationship("rId" + drawId, OpenXMLUtil.REL_TYPE_OLE_OBJECT, olename, null);
        }
        if (shape.getForeignData().getVsdxValue() != null) {
            writeData(_s, entryName, shape.getForeignData().getVsdxValue(), 0,
                    shape.getForeignData().getVsdxValue().length);
        } else if (shape.getForeignData().getValue() != null) {
            writeData(_s, entryName, shape.getForeignData().getValue(), 0,
                    shape.getForeignData().getValue().length);
        }
        shape.getForeignData().setRelID("rId" + drawId);
        master.getRelList().add(rel);
        return foldername;
    }

    private String addOleObject(Shape shape, DataRelationship rel) {
        String extension = FileFormatUtil.fileFormatToExtension(shape.getForeignData().getInnerFileFormatType(), ".bin");
        if (shape.getForeignData().getInnerFileFormatType() == FileFormatType.PDF
                || ((shape.getForeignData().getObjectType() & ObjectType.LINKED_OBJECT) != 0)
                || shape.getForeignData().isNotDoc()
                || (shape.getForeignData().getInnerFileFormatType() == FileFormatType.DOC
                && (shape.getForeignData().getObjectType() & ObjectType.OLE2_NAMED) != 0)) {
            extension = ".bin";
        }
        String entryName = "visio/embeddings/OleObject" + drawId + extension;
        String olename = "../embeddings/OleObject" + drawId + extension;
        String foldername = "visio/embeddings/_rels/OleObject" + drawId + extension;
        if (extension.equals(".xlsx") || extension.equals(".docx") || extension.equals(".vsdx")
                || extension.equals(".sldx") || extension.equals(".pptx")) {
            rel = new DataRelationship("rId" + drawId, OpenXMLUtil.REL_TYPE_PACKAGE, olename, null);
        } else {
            rel = new DataRelationship("rId" + drawId, OpenXMLUtil.REL_TYPE_OLE_OBJECT, olename, null);
        }
        if (shape.getForeignData().getVsdxValue() != null) {
            writeData(_s, entryName, shape.getForeignData().getVsdxValue(), 0,
                    shape.getForeignData().getVsdxValue().length);
        } else if (shape.getForeignData().getValue() != null) {
            writeData(_s, entryName, shape.getForeignData().getValue(), 0,
                    shape.getForeignData().getValue().length);
        }
        shape.getForeignData().setRelID("rId" + drawId);
        m_drawinglist.add(rel);
        return foldername;
    }

    private void writeDrawingShapes(Shape shape) {
        if (shape.getForeignData() != null && shape.getForeignData().getImageData() != null) {
            DataRelationship rel = null;
            String name = OpenXMLUtil.getImgFilename("../media/image", drawId,
                    shape.getForeignData().getImageData());
            shape.getForeignData().setRelID("rId" + drawId);

            shape.getForeignData().getRelMap().clear();
            for (Object key : shape.getForeignData().getRelMap().keySet()) {
                name = (String) key;
            }
            if (!imageTable.containsKey(name)) {
                imageTable.put(name, shape.getForeignData().getRelID());
            } else {
                shape.getForeignData().setRelID((String) imageTable.get(name));
                return;
            }

            if (!relTable.containsKey(shape.getForeignData().getRelID())) {
                if (name.length() > 0) {
                    if (shape.getForeignData().getForeignType() == ForeignType.OBJECT) {
                        String foldername = "";
                        {
                            foldername = addOleObject(shape, rel);
                        }
                        rel = new DataRelationship("rId" + drawId,
                                OpenXMLUtil.REL_TYPE_IMAGE, name, null);
                        m_drawinglist.add(name);
                        ArrayList list = new ArrayList();
                        list.add(rel);
                        writeOleRels(list, foldername);
                    } else {
                        rel = new DataRelationship("rId" + drawId,
                                OpenXMLUtil.REL_TYPE_IMAGE, name, null);
                        m_drawinglist.add(rel);
                    }
                    relTable.put(shape.getForeignData().getRelID(), shape);
                    writeImageFile(shape, drawId);
                    drawId++;
                }
            }
        } else if (shape.getForeignData() != null && shape.getForeignData().getObjectData() != null) {
            addOleObject(shape, new DataRelationship());
            drawId++;
        }
        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                writeDrawingShapes(child);
            }
        }
    }

    private void writeMasterDrawingShapes(Master master, Shape shape) {
        if (shape.getForeignData() != null && shape.getForeignData().getImageData() != null) {
            DataRelationship rel = null;
            String name = OpenXMLUtil.getImgFilename("../media/image", drawId,
                    shape.getForeignData().getImageData());
            shape.getForeignData().setRelID("rId" + drawId);

            shape.getForeignData().getRelMap().clear();
            for (Object key : shape.getForeignData().getRelMap().keySet()) {
                name = (String) key;
            }
            if (!imageTable.containsKey(name)) {
                imageTable.put(name, shape.getForeignData().getRelID());
            } else {
                shape.getForeignData().setRelID((String) imageTable.get(name));
                rel = new DataRelationship(shape.getForeignData().getRelID(),
                        "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image",
                        name, null);
                master.getRelList().add(rel);
                return;
            }

            if (!relTable.containsKey(shape.getForeignData().getRelID())) {
                if (name.length() > 0) {
                    if (shape.getForeignData().getForeignType() == ForeignType.OBJECT) {
                        String foldername = "";
                        {
                            foldername = addMasterOleObject(master, shape, rel);
                        }
                        rel = new DataRelationship("rId" + drawId,
                                OpenXMLUtil.REL_TYPE_IMAGE, name, null);
                        m_drawinglist.add(name);
                        ArrayList list = new ArrayList();
                        list.add(rel);
                        writeOleRels(list, foldername);
                    } else {
                        rel = new DataRelationship("rId" + drawId,
                                OpenXMLUtil.REL_TYPE_IMAGE, name, null);
                        m_masterdrawinglist.add(rel);
                        master.getRelList().add(rel);
                    }
                    if (shape.getForeignData().getRelID() != null) {
                        relTable.put(shape.getForeignData().getRelID(), shape);
                    }
                    writeImageFile(shape, drawId);
                    drawId++;
                }
            }
        } else if (shape.getForeignData() != null && shape.getForeignData().getObjectData() != null) {
            addMasterOleObject(master, shape, new DataRelationship());
            drawId++;
        }

        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                writeMasterDrawingShapes(master, child);
            }
        }
    }

    private void writeDrawings() {
        drawId = 1;
        for (int i = 0; i < this.m_diagram.getPages().size(); i++) {
            Page page = this.m_diagram.getPages().get(i);
            for (Shape shape : page.getShapes()) {
                writeDrawingShapes(shape);
            }
        }
        for (int i = 0; i < this.m_diagram.getMasters().size(); i++) {
            Master master = this.m_diagram.getMasters().get(i);
            master.getRelList().clear();
            for (Shape shape : master.getShapes()) {
                writeMasterDrawingShapes(master, shape);
            }
        }
    }

    private void writeImageFile(Shape shape, int id) {
        String entryName = "visio/media/image" + id + "." + ImageUtil.imageTypeToString(
                ImageUtil.getImageType(shape.getForeignData().getImageData()));
        for (Object key : shape.getForeignData().getRelMap().keySet()) {
        	String fileName = (String) key;
            entryName = "visio" + fileName.substring(2);
        }
        writeData(_s, entryName, shape.getForeignData().getImageData(), 0,
                shape.getForeignData().getImageData().length);
    }

    static void writeData(ZipOutputStream s, String entryName, byte[] data, int offset, int length) {
        try {
            ZipEntry entry = new ZipEntry(entryName);
            entry.setTime(new Date().getTime());
            s.putNextEntry(entry);
            s.write(data, offset, length);
            s.closeEntry();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void writeMastersRels() {
        String pkgRelsFn = "visio/masters/_rels/masters.xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeMastersRels(m_diagram.getMasters(), wtr);
        wtr.close();

        for (Master master : m_diagram.getMasters()) {
            writeMasterRels(master);
        }
    }

    private void writeMasterRels(Master master) {
        if (master.getRelList().size() == 0) {
            return;
        }
        String pkgRelsFn = "visio/masters/_rels/master" + (master.getIndex() + 1) + ".xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeRelations(wtr, master.getRelList());
        wtr.close();
    }

    private void writeDocumentRels() {
        String pkgRelsFn = "visio/_rels/document.xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeDocumentRels(m_diagram, wtr);
        wtr.close();
    }

    private void writeContentTypes(ArrayList list) {
        checkInterrupted();
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter("[Content_Types].xml", _s, true);
        ExpContentTypes expContent = new ExpContentTypes(this.m_diagram, wtr, list, m_format, m_masterdrawinglist);
        expContent.write();
        wtr.close();
    }

    private void writeMasters() {
        checkInterrupted();
        String fn = "visio/masters/masters.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpMasters expMasters = new ExpMasters(m_diagram.getMasters(), wtr);
        expMasters.write();
        wtr.close();
    }

    private void writeComments() {
        boolean hasComment = false;
        for (Page page : m_diagram.getPages()) {
            if (page.getPageSheet().getAnnotations().size() > 0) {
                hasComment = true;
                break;
            }
        }
        if (hasComment) {
            String fn = "visio/comments.xml";
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            ExpComments expComments = new ExpComments(this.m_diagram, wtr);
            expComments.write();
            wtr.close();
        }
    }

    private void writeThemes() {
        int count = 1;
        for (Theme theme : m_diagram.getThemes()) {
            if (theme.getKeepFn() == null) {
                continue;
            }
            String fn = "visio/theme/theme" + count + ".xml";
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            count++;
            ExpTheme expTheme = new ExpTheme(theme);
            expTheme.write(wtr);
            wtr.close();
        }
    }

    private void writeWindows() {
        checkInterrupted();
        String fn = "visio/windows.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpWindows expWindows = new ExpWindows(m_diagram.getWindows());
        expWindows.write(wtr);
        wtr.close();
    }

    private void writeDataConnections() {
        String fn = "visio/data/connections.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpDataConnections expDataConnections = new ExpDataConnections(m_diagram.getDataConnections(), wtr);
        expDataConnections.write();
        wtr.close();
    }

    private void writeMasterContent() {
        for (int i = 0; i < m_diagram.getMasters().size(); i++) {
            Master master = m_diagram.getMasters().get(i);
            String fn = "visio/masters/master" + (i + 1) + ".xml";
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            ExpMasterContent expMasterContent = new ExpMasterContent(master, wtr);
            expMasterContent.write();
            wtr.close();
        }
    }

    private void writePreviewPicture() {
        String picFn = "docProps/thumbnail.emf";
        if (m_diagram.getDocumentProps().getPreviewPicture() == null) {
            return;
        }
        try {
            ZipEntry entry = new ZipEntry(picFn);
            entry.setTime(new Date().getTime());
            _s.putNextEntry(entry);
            _s.write(m_diagram.getDocumentProps().getPreviewPicture(), 0,
                    m_diagram.getDocumentProps().getPreviewPicture().length);
            _s.closeEntry();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void writePropsApp() {
        String docPropsAppFn = "docProps/app.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(docPropsAppFn, _s, true);
        ExpDocPropsApp expDocApp = new ExpDocPropsApp(m_diagram, wtr);
        expDocApp.write();
        wtr.close();
    }

    private void writePropsCore() {
        String docPropsCoreFn = "docProps/core.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(docPropsCoreFn, _s, true);
        ExpDocPropsCore expDocCore = new ExpDocPropsCore(this.m_diagram, wtr);
        expDocCore.write();
        wtr.close();
    }

    private void writePropsCustom() {
        String docPropsCustomFn = "docProps/custom.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(docPropsCustomFn, _s, true);
        ExpDocPropsCustom expDocCust = new ExpDocPropsCustom(m_diagram, wtr);
        expDocCust.write();
        wtr.close();
    }

    private void writePageContent() {
        for (Page page : m_diagram.getPages()) {
            String fn = "visio/pages/page" + (page.getIndex() + 1) + ".xml";
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            ExpPageContent expPageContent = new ExpPageContent(m_diagram, page, wtr);
            expPageContent.write();
            wtr.close();
        }
    }

    private void writeSolutionsRels() {
        String pkgRelsFn = "visio/solutions/_rels/solutions.xml.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writeSolutionsRels(m_diagram.getSolutionXMLs(), wtr);
        wtr.close();
    }

    private void writeSolutionContent() {
        for (SolutionXML solution : m_diagram.getSolutionXMLs()) {
            String fn;
            if (solution.getRelId() != null) {
                fn = "visio/solutions/solution" + solution.getRelId().substring(3) + ".xml";
            } else {
                fn = "visio/solutions/solution" + (solution.getIndex() + 1) + ".xml";
            }
            XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
            ExpSolutionContent expSolutionContent = new ExpSolutionContent(m_diagram, solution, wtr);
            expSolutionContent.write();
            wtr.close();
        }
    }

    private void writeSolutions() {
        String fn = "visio/solutions/solutions.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpSolutions expSolutions = new ExpSolutions(m_diagram, wtr);
        expSolutions.write();
        wtr.close();
    }

    private void writePages() {
        checkInterrupted();
        String fn = "visio/pages/pages.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpPages expPages = new ExpPages(m_diagram, wtr);
        expPages.write();
        wtr.close();
    }

    private void writeDocument() {
        String fn = "visio/document.xml";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(fn, _s, true);
        ExpDocument expDocument = new ExpDocument(m_diagram, wtr);
        expDocument.write();
        wtr.close();
    }

    private void writePkgRels() {
        String pkgRelsFn = "_rels/.rels";
        XmlTextWriter wtr = PalXmlStreamUtil.createXmlWriter(pkgRelsFn, _s, true);
        ExpRelationships.writePkgRels(m_diagram, wtr);
        wtr.close();
    }

    private void copyAndUpdateRelFile(String originRelFn, String newRelFn) {
        if (_zFile == null) {
            return;
        }
        
    }

    private void copyDir(String dir) {
        doCopy(dir, dir, true);
    }

    private void copyDir(String dir, String excludeEntryName) {
        doCopy(dir, dir, true, excludeEntryName);
    }

    private void copyEntry(String entryName, String newEntryName) {
        doCopy(entryName, newEntryName, false);
    }

    private void doCopy(String entryName, String newEntryName, boolean isDir) {
        doCopy(entryName, newEntryName, isDir, null);
    }

    private void doCopy(String entryName, String newEntryName, boolean isDir, String excludeEntryName) {
        if (_zFile == null) {
            return;
        }
        Enumeration<? extends ZipEntry> entries = _zFile.entries();
        while (entries.hasMoreElements()) {
            ZipEntry en = entries.nextElement();
            if (!isDir && !en.getName().equals(entryName)) {
                continue;
            }
            if (isDir && !en.getName().startsWith(entryName)) {
                continue;
            }
            if (excludeEntryName != null && en.getName().indexOf(excludeEntryName) != -1) {
                continue;
            }

            if (isDir) {
                newEntryName = en.getName();
            }
            if (en.getName().endsWith("/")) {
                continue;
            }

            if (newEntryName.endsWith(".rels")) {
                copyAndUpdateRelFile(en.getName(), newEntryName);
            } else {
                copyData(en, newEntryName);
            }
        }
    }

    private void copyData(ZipEntry originEntry, String newEntryName) {
        try {
            ZipEntry newEn = new ZipEntry(newEntryName);
            newEn.setTime(new Date().getTime());
            _s.putNextEntry(newEn);
            try (InputStream ins = _zFile.getInputStream(originEntry)) {
                byte[] buffer = new byte[1024];
                int readLen;
                while ((readLen = ins.read(buffer)) != -1) {
                    _s.write(buffer, 0, readLen);
                }
            }
            _s.closeEntry();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkInterrupted() {
        try {
            m_diagram.checkInterrupted();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void doPrepare() {
        if (m_diagram.getOpenXMLKeepData() != null && m_diagram.getOpenXMLKeepData().originFile != null) {
            _zFile = m_diagram.getOpenXMLKeepData().originFile.zFile;
        }
        _s = new ZipOutputStream(_stream.toOutputStream());
    }
}
