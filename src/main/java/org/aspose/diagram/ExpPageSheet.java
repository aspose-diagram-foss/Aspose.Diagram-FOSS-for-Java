package org.aspose.diagram;

class ExpPageSheet {
    private PageSheet m_pageSheet;
    private XmlTextWriter m_writer;

    ExpPageSheet(PageSheet ps, XmlTextWriter writer) {
        this.m_pageSheet = ps;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(PageSheetConst.PAGE_SHEET);
        saveAttributes(m_pageSheet);

        writeXForm();
        writePageProps();
        writeThemeProps();
        writeRulerGrid();
        writePageLayout();
        writePrintProps();
        writeScratch();
        writeConnections();
        writeConnectionABCDs();
        writeAct();
        writeLayer();
        writeUsers();
        writeProps();
        writeHyperlinks();
        writeSmartTagDefs();
        writeAnnotations();
        writeForeignData();
        m_writer.writeEndElement();
    }

    private void saveAttributes(PageSheet pageSheet) {
        m_writer.writeAttribute(PageSheetConst.UNIQUE_ID, pageSheet.getUniqueID());
        if (m_pageSheet.getFillStyle() != null) {
            m_writer.writeAttribute(PageSheetConst.FILL_STYLE, pageSheet.getFillStyle().getID());
        }
        if (m_pageSheet.getLineStyle() != null) {
            m_writer.writeAttribute(PageSheetConst.LINE_STYLE, pageSheet.getLineStyle().getID());
        }
        if (m_pageSheet.getTextStyle() != null) {
            m_writer.writeAttribute(PageSheetConst.TEXT_STYLE, pageSheet.getTextStyle().getID());
        }
    }

    private void writePageProps() {
        ExpPageProps expPageProps = new ExpPageProps(m_pageSheet.getPageProps(), m_writer);
        expPageProps.write();
    }

    private void writeXForm() {
        ExpXForm expXform = new ExpXForm(m_pageSheet.getXForm(), m_writer);
        expXform.write();
    }

    private void writeRulerGrid() {
        if (m_pageSheet.getRulerGrid().isDefault()) {
            return;
        }
        ExpRulerGrid expRulerGrid = new ExpRulerGrid(m_pageSheet.getRulerGrid(), m_writer);
        expRulerGrid.write();
    }

    private void writePageLayout() {
        ExpPageLayout expPageLayout = new ExpPageLayout(m_pageSheet.getPageLayout(), m_writer);
        expPageLayout.write();
    }

    private void writePrintProps() {
        ExpPrintProps expPrintProps = new ExpPrintProps(m_pageSheet.getPrintProps(), m_writer);
        expPrintProps.write();
    }

    private void writeScratch() {
        if (m_pageSheet.getScratchs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ScratchConst.SCRATCH);
        for (Scratch scratch : m_pageSheet.getScratchs()) {
            ExpScratch expDoc = new ExpScratch(scratch, m_writer);
            expDoc.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnections() {
        if (m_pageSheet.getConnections().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionConst.CONNECTION);

        for (Connection con : m_pageSheet.getConnections()) {
            ExpConnection expCon = new ExpConnection(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnectionABCDs() {
        if (m_pageSheet.getConnectionABCDs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionABCDConst.CONNECTION_ABCD);
        for (ConnectionABCD con : m_pageSheet.getConnectionABCDs()) {
            ExpConnectionABCD expCon = new ExpConnectionABCD(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeAct() {
        if (m_pageSheet.getActs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ActConst.ACTION_VSDX);
        for (Act act : m_pageSheet.getActs()) {
            ExpAct expAct = new ExpAct(act, m_writer);
            expAct.write();
        }
        m_writer.writeEndElement();
    }

    void writeLayer() {
        if (m_pageSheet.getLayers().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.LayerConst.LAYER);

        for (Layer layer : m_pageSheet.getLayers()) {
            ExpLayer expLayer = new ExpLayer(layer, m_writer);
            expLayer.write();
        }
        m_writer.writeEndElement();
    }

    void writeUsers() {
        if (m_pageSheet.getUsers().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.UserConst.USER);

        for (User user : m_pageSheet.getUsers()) {
            ExpUser expUser = new ExpUser(user, m_writer, null);
            expUser.write();
        }
        m_writer.writeEndElement();
    }

    void writeProps() {
        if (m_pageSheet.getProps().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.PropConst.PROPERTY);
        for (Prop prop : m_pageSheet.getProps()) {
            ExpProp expProp = new ExpProp(prop, m_writer, null);
            expProp.write();
        }
        m_writer.writeEndElement();
    }

    void writeHyperlinks() {
        if (m_pageSheet.getHyperlinks().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.HyperlinkConst.HYPERLINK);
        for (Hyperlink link : m_pageSheet.getHyperlinks()) {
            ExpHyperlink expHyperlink = new ExpHyperlink(link, m_writer);
            expHyperlink.write();
        }
        m_writer.writeEndElement();
    }

    private void writeThemeProps() {
        ExpThemeProps expCon = new ExpThemeProps(m_pageSheet.getThemeProps(), m_writer);
        expCon.write();
    }

    void writeSmartTagDefs() {
        if (m_pageSheet.getSmartTagDefs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.SmartTagDefConst.SMART_TAG_DEF);
        for (SmartTagDef def : m_pageSheet.getSmartTagDefs()) {
            ExpSmartTagDef expSmartTagDef = new ExpSmartTagDef(def, m_writer);
            expSmartTagDef.write();
        }
        m_writer.writeEndElement();
    }

    void writeAnnotations() {
        if (m_pageSheet.getAnnotations().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.AnnotationConst.ANNOTATION);
        for (Annotation an : m_pageSheet.getAnnotations()) {
            ExpAnnotation expAn = new ExpAnnotation(an, m_writer);
            expAn.write();
        }
        m_writer.writeEndElement();
    }

    private void writeForeignData() {
        ExpForeignData expForeignData = new ExpForeignData(m_pageSheet.getForeignData(), m_writer);
        expForeignData.write();
    }
}
