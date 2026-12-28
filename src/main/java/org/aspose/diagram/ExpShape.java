package org.aspose.diagram;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 */
class ExpShape {
    private Shape m_shape;
    private XmlTextWriter m_writer;

    ExpShape(Shape shape, XmlTextWriter writer) {
        this.m_shape = shape;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(ShapeConst.SHAPE);
        saveAttributes();
        writeXForm();
        writeAct();
        writeEvent();
        writeLine();
        writeGradientLine();
        writeFill();
        writeGradientFill();
        writeXForm1D();
        writeTextBlock();
        writeTextXForm();
        writeUser();
        writeLayerMem();
        writeAlign();
        writeProtection();
        writeHelp();
        writeMisc();
        writeImage();
        writeGroup();
        writeLayout();
        writeForeign();
        writeControl();
        writeProp();
        writeScratchs();
        writeField();
        writeTab();
        writeHyperlink();
        writeThemeProps();
        writeConnections();
        writeConnectionABCDs();
        writePara();
        writeChar();
        writeGeom();
        writeText();
        writeData1();
        writeData2();
        writeData3();
        writeForeignData();
        writeSmartTagDefs();
        writeShapes();

        m_writer.writeEndElement();
    }

    void writeShapes() {
        if (m_shape.getShapes() != null && !m_shape.getShapes().isDefault()) {
            m_writer.writeStartElement(ShapeConst.SHAPES);
            saveShape();
            m_writer.writeEndElement();
        }
    }

    void saveShape() {
        for (Shape shape : m_shape.getShapes()) {
            new ExpShape(shape, m_writer).write();
        }
    }

    void writeScratchs() {
        if (m_shape.getScratchs() == null || m_shape.getScratchs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ScratchConst.SCRATCH);
        for (Scratch scratch : m_shape.getScratchs()) {
            ExpScratch expDoc = new ExpScratch(scratch, m_writer);
            expDoc.write();
        }
        m_writer.writeEndElement();
    }

    void writeSmartTagDefs() {
        if (m_shape.getSmartTagDefs() == null || m_shape.getSmartTagDefs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ACTION_TAG);
        for (SmartTagDef def : m_shape.getSmartTagDefs()) {
            ExpSmartTagDef expSmartTagDef = new ExpSmartTagDef(def, m_writer);
            expSmartTagDef.write();
        }
        m_writer.writeEndElement();
    }

    void writeAct() {
        if (m_shape.getActs() == null || m_shape.getActs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ActConst.ACTION_VSDX);
        for (Act act : m_shape.getActs()) {
            ExpAct expAct = new ExpAct(act, m_writer);
            expAct.write();
        }
        m_writer.writeEndElement();
    }

    void writeChar() {
        if (m_shape.getChars() == null || m_shape.getChars().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.CharConst.CHAR_VSDX);
        for (Char ch : m_shape.getChars()) {
            if (ch.getFontName().getValue().equals("")) {
                new ShapeManipulationHelper(this.m_shape).setFontNames(this.m_shape.getDiagram(), ch);
            }
            // net51521
            if (!ch.getFont().getUfe().isDefault()) {
                String f = ch.getFont().getUfe().getF();
                if (MiscUtils.isNumber(f)) {
                    ch.getFont().getUfe().setF("");
                }
            }
            ExpChar expChar = new ExpChar(ch, m_writer);
            expChar.write();
        }
        m_writer.writeEndElement();
    }

    void writeUser() {
        if (m_shape.getUsers() == null || m_shape.getUsers().size() == 0) {
            return;
        }
        User masterUser = null;
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.UserConst.USER);
        for (User user : m_shape.getUsers()) {
            if (m_shape.getMasterShape() != null && m_shape.getMasterShape().getUsers() != null) {
                masterUser = m_shape.getMasterShape().getUsers().getUserByName(user.getName());
            }
            ExpUser expUser = new ExpUser(user, m_writer, masterUser);
            expUser.write();
        }
        m_writer.writeEndElement();
    }

    void writeProp() {
        Prop masterProp = null;
        if (m_shape.getProps() == null || m_shape.getProps().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.PropConst.PROPERTY);
        for (Prop prop : m_shape.getProps()) {
            if (m_shape.getMasterShape() != null && m_shape.getMasterShape().getProps() != null) {
                masterProp = m_shape.getMasterShape().getProps().getPropByName(prop.getName());
            }
            ExpProp expProp = new ExpProp(prop, m_writer, masterProp);
            expProp.write();
        }
        m_writer.writeEndElement();
    }

    void writeHyperlink() {
        if (m_shape.getHyperlinks() == null || m_shape.getHyperlinks().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.HyperlinkConst.HYPERLINK);
        for (Hyperlink link : m_shape.getHyperlinks()) {
            ExpHyperlink expHyperlink = new ExpHyperlink(link, m_writer);
            expHyperlink.write();
        }
        m_writer.writeEndElement();
    }

    void writeThemeProps() {
        if (m_shape.getThemeProps() == null) {
            return;
        }
        ExpThemeProps expCon = new ExpThemeProps(m_shape.getThemeProps(), m_writer);
        expCon.write();
    }

    void writeControl() {
        if (m_shape.getControls() == null || m_shape.getControls().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ControlConst.CONTROL);
        for (Control control : m_shape.getControls()) {
            ExpControl expControl = new ExpControl(control, m_writer);
            expControl.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnections() {
        if (m_shape.getConnections() == null || m_shape.getConnections().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionConst.CONNECTION);

        for (Connection con : m_shape.getConnections()) {
            ExpConnection expCon = new ExpConnection(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnectionABCDs() {
        if (m_shape.getConnectionABCDs() == null || m_shape.getConnectionABCDs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionABCDConst.CONNECTION_ABCD);

        for (ConnectionABCD con : m_shape.getConnectionABCDs()) {
            ExpConnectionABCD expCon = new ExpConnectionABCD(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeField() {
        if (m_shape.getFields() == null || m_shape.getFields().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.FieldConst.FIELD);
        m_shape.calculateFiedsValue();
        for (Field field : m_shape.getFields()) {
            ExpField expField = new ExpField(field, m_writer);
            expField.write();
        }
        m_writer.writeEndElement();
    }

    void writePara() {
        if (m_shape.getParas() == null || m_shape.getParas().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ParaConst.PARA_VSDX);
        for (Para para : m_shape.getParas()) {
            ExpPara expPara = new ExpPara(para, m_writer);
            expPara.write();
        }
        m_writer.writeEndElement();
    }

    void writeForeignData() {
        new ExpForeignData(m_shape.getForeignData(), m_writer).write();
    }

    void writeForeign() {
        if (m_shape.getForeign() == null) {
            return;
        }
        new ExpForeign(m_shape.getForeign(), m_writer).write();
    }

    void writeData1() {
        if (m_shape.getData1() == null || m_shape.getData1().length() == 0) {
            return;
        }
        m_writer.writeElementString(DGConst.DATA1, m_shape.getData1());
    }

    void writeData2() {
        if (m_shape.getData2() == null || m_shape.getData2().length() == 0) {
            return;
        }
        m_writer.writeElementString(DGConst.DATA2, m_shape.getData2());
    }

    void writeData3() {
        if (m_shape.getData3() == null || m_shape.getData3().length() == 0) {
            return;
        }
        m_writer.writeElementString(DGConst.DATA3, m_shape.getData3());
    }

    void writeTab() {
        if (m_shape.getTabsCollection() == null || m_shape.getTabsCollection().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.TabsConst.TABS);
        for (int i = 0; i < m_shape.getTabsCollection().size(); i++) {
            TabCollection tabs = m_shape.getTabsCollection().get(i);
            if (tabs.size() == 0) {
                m_writer.writeStartElement(VsdxConst.ROW);
                m_writer.writeAttribute(DGConst.IX, 0);
                m_writer.writeEndElement();
            } else {
                m_writer.writeStartElement(VsdxConst.ROW);
                m_writer.writeAttribute(DGConst.IX, tabs.getIX());
                for (int j = 0; j < tabs.size(); j++) {
                    Tab tab = tabs.get(j);
                    ExpTab expTab = new ExpTab(tab, m_writer);
                    expTab.write(j);
                }
                m_writer.writeEndElement();
            }
        }
        m_writer.writeEndElement();
    }

    void writeXForm() {
        if (m_shape.getXForm() == null) {
            return;
        }
        new ExpXForm(m_shape.getXForm(), m_writer).write();
    }

    void writeLine() {
        if (m_shape.getLine() == null) {
            return;
        }
        if (m_shape.isConnector() && m_shape.getLine().getLineColor().getUfe().getF().length() > 5000) {
            m_shape.getLine().getLineColor().getUfe().setF("");
        }
        new ExpLine(m_shape.getLine(), m_writer).write();
    }

    void writeEvent() {
        if (m_shape.getEvent() == null) {
            return;
        }
        new ExpEvent(m_shape.getEvent(), m_writer).write();
    }

    void writeFill() {
        if (m_shape.getFill() == null) {
            return;
        }
        new ExpFill(m_shape.getFill(), m_writer).write();
    }

    void writeGradientFill() {
        if (m_shape.getFill() == null || m_shape.getFill().getGradientFill() == null) {
            return;
        }
        new ExpGradientFill(m_shape.getFill().getGradientFill(), m_writer).write();
    }

    void writeGradientLine() {
        if (m_shape.getLine() == null || m_shape.getLine().getGradientLine() == null) {
            return;
        }
        new ExpLineGradient(m_shape.getLine().getGradientLine(), m_writer).write();
    }

    void writeXForm1D() {
        if (m_shape.getXForm1D() == null) {
            return;
        }
        new ExpXForm1D(m_shape.getXForm1D(), m_writer).write();
    }

    void writeTextBlock() {
        if (m_shape.getTextBlock() == null) {
            return;
        }
        new ExpTextBlock(m_shape.getTextBlock(), m_writer).write();
    }

    void writeTextXForm() {
        if (m_shape.getTextXForm() == null) {
            return;
        }
        new ExpTextXForm(m_shape.getTextXForm(), m_writer).write();
    }

    void writeLayerMem() {
        if (m_shape.getLayerMem() == null) {
            return;
        }
        new ExpLayerMem(m_shape.getLayerMem(), m_writer).write();
    }

    void writeAlign() {
        if (m_shape.getAlign() == null) {
            return;
        }
        new ExpAlign(m_shape.getAlign(), m_writer).write();
    }

    void writeProtection() {
        if (m_shape.getProtection() == null) {
            return;
        }
        new ExpProtection(m_shape.getProtection(), m_writer).write();
    }

    void writeHelp() {
        if (m_shape.getHelp() == null) {
            return;
        }
        new ExpHelp(m_shape.getHelp(), m_writer).write();
    }

    void writeMisc() {
        if (m_shape.getMisc() == null) {
            return;
        }
        new ExpMisc(m_shape.getMisc(), m_writer).write();
    }

    void writeImage() {
        if (m_shape.getImage() == null) {
            return;
        }
        new ExpImage(m_shape.getImage(), m_writer).write();
    }

    void writeGroup() {
        if (m_shape.getGroup() == null) {
            return;
        }
        new ExpGroup(m_shape.getGroup(), m_writer).write();
    }

    private String replaceRelationship(Shape shape, String formula) {
        if (shape.getPage() == null || shape.getPage().getShapes() == null) {
            return formula;
        }

        HashMap<String, Long> nameToId = new HashMap<>();

        for (Shape s : shape.getPage().getShapes()) {
            if (s.getName() != null && !s.getName().isEmpty()) {
                nameToId.putIfAbsent(s.getName(), s.getID());
            }
            if (s.getNameU() != null && !s.getNameU().isEmpty()) {
                nameToId.putIfAbsent(s.getNameU(), s.getID());
            }
        }

        Pattern pattern = Pattern.compile("([-\'\\w\\s/().]+?)!SheetRef");
        Matcher matcher = pattern.matcher(formula);
        ArrayList<MatchResult> matches = new ArrayList<>();
        while (matcher.find()) {
            matches.add(matcher.toMatchResult());
        }

        for (int i = matches.size() - 1; i >= 0; i--) {
            MatchResult m = matches.get(i);
            String before = m.group(1);

            if (before.matches("^ Sheet\\.\\d+ $")) {
                continue;
            }

            String shapeName = before.trim();
            if (shapeName.startsWith("'") && shapeName.endsWith("'")) {
                shapeName = shapeName.substring(1, shapeName.length() - 1);
            }

            if (nameToId.containsKey(shapeName)) {
                long id = nameToId.get(shapeName);
                String replacement = "Sheet." + MiscUtils.longToString(id) + "!SheetRef";
                formula = formula.substring(0, m.start()) + replacement + formula.substring(m.end());
            }
        }

        return formula;
    }

    void writeLayout() {
        if (m_shape.getLayout() == null) {
            return;
        }
        new ExpLayout(m_shape.getLayout(), m_writer).write();
    }

    void writeGeom() {
        if (m_shape.getGeoms() == null) {
            return;
        }
        Geom masterGeom = null;
        for (Geom geom : m_shape.getGeoms()) {
            if (m_shape.getMasterShape() != null) {
                masterGeom = m_shape.getMasterShape().getGeoms().getGeom(geom.getIX());
            }
            new ExpGeom(geom, m_writer, masterGeom).write();
        }
    }

    void writeText() {
        if (m_shape.getText() == null) {
            return;
        }
        if (!m_shape.getText().isDefault() || m_shape.isHasText()) {
            new ExpText(m_shape.getText(), m_writer).write();
        }
    }

    private void saveAttributes() {
        if (m_shape.getID() == 4294967295L && m_shape.getDel() == BOOL.TRUE && m_shape.getName().length() == 0 && m_shape.getMasterShape() == null) {
            return;
        }
        m_writer.writeAttribute(ShapeConst.ID, m_shape.getID());
        m_writer.writeBoolAttribute(ShapeConst.DEL, m_shape.getDel());

        if (m_shape.getNameU().length() != 0) {
            m_writer.writeAttributeString(ShapeConst.NAME_U, m_shape.getNameU());
        }
        if (m_shape.getName().length() != 0) {
            m_writer.writeAttributeString(ShapeConst.NAME, m_shape.getName());
        } else {
            if (m_shape.getNameU().length() != 0) {
                m_writer.writeAttributeString(ShapeConst.NAME, m_shape.getNameU());
            }
        }
        m_writer.writeAttributeString(ShapeConst.TYPE, MiscUtils.typeValueToString(m_shape.getType()));

        if (m_shape.getLineStyle() != null) {
            m_writer.writeAttribute(ShapeConst.LINE_STYLE, m_shape.getLineStyle().getID());
        }
        if (m_shape.getFillStyle() != null) {
            m_writer.writeAttribute(ShapeConst.FILL_STYLE, m_shape.getFillStyle().getID());
        }
        if (m_shape.getTextStyle() != null) {
            m_writer.writeAttribute(ShapeConst.TEXT_STYLE, m_shape.getTextStyle().getID());
        }
        m_writer.writeAttribute(ShapeConst.UNIQUE_ID, m_shape.getUniqueID());
        saveMasterAndMasterShape();
    }

    void saveMasterAndMasterShape() {
        boolean writeMaster = false;
        if (m_shape.getMaster() != null) {
            if (((m_shape.getParentShape() == null || (m_shape.getParentShape().getMaster() != null && m_shape.getParentShape().getMaster().getID() != m_shape.getMaster().getID())))
                    || (m_shape.getParentShape() != null && m_shape.getParentShape().getMaster() == null)
                    || ((m_shape.getParentShape() == null || (m_shape.getParentShape().getType() != TypeValue.GROUP && m_shape.getParentShape().getMaster() == null)) && m_shape.getMasterShape() != null && m_shape.getMasterShape().getID() == m_shape.getMaster().getShapes().get(0).getID())) {
                m_writer.writeAttribute(ShapeConst.MASTER, m_shape.getMaster().getID());
                writeMaster = true;
            }
        }

        if (m_shape.getMasterShape() != null && !writeMaster && (m_shape.getParentShape() != null || (m_shape.getType() != TypeValue.GROUP && m_shape.getType() != TypeValue.FOREIGN))) {
            if (m_shape.getMaster() == null || (m_shape.getParentShape() != null && (m_shape.getParentShape().getType() == TypeValue.GROUP || m_shape.getParentShape().getMaster() != null)) || m_shape.getMasterShape().getID() != m_shape.getMaster().getShapes().get(0).getID()) {
                m_writer.writeAttribute(ShapeConst.MASTER_SHAPE, m_shape.getMasterShape().getID());

                if (m_shape.getParentShape() == null) {
                    if (m_shape.getLineStyle() == null && m_shape.getMasterShape().getLineStyle() != null) {
                        m_writer.writeAttribute(ShapeConst.LINE_STYLE, m_shape.getMasterShape().getLineStyle().getID());
                    }
                    if (m_shape.getFillStyle() == null && m_shape.getMasterShape().getFillStyle() != null) {
                        m_writer.writeAttribute(ShapeConst.FILL_STYLE, m_shape.getMasterShape().getFillStyle().getID());
                    }
                    if (m_shape.getTextStyle() == null && m_shape.getMasterShape().getTextStyle() != null) {
                        m_writer.writeAttribute(ShapeConst.TEXT_STYLE, m_shape.getMasterShape().getTextStyle().getID());
                    }
                }
            }
        }
    }
}
