package org.aspose.diagram;

/**
 * Write StyleSheet for vsdx
 */
class ExpStyleSheet {
    private StyleSheet m_styleSheet;
    private XmlTextWriter m_writer;

    ExpStyleSheet(StyleSheet styleSheet, XmlTextWriter writer) {
        this.m_styleSheet = styleSheet;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(StyleSheetConst.STYLE_SHEET);
        saveAttributes();

        // write style prop
        writeStyleProp();

        // write line
        writeLine();
        writeGradientLine();

        // write fill
        writeFill();
        writeGradientFill();

        // write event
        writeEvent();

        // write TextBlock
        writeTextBlock();

        // write protection
        writeProtection();

        // write misc
        writeMisc();

        // write RulerGrid
        writeRulerGrid();

        // write PrintProps
        writePrintProps();

        // write Image
        writeImage();

        // write Group
        writeGroup();

        // write Layout
        writeLayout();

        // write PageLayout
        writePageLayout();

        // write ThemeProps
        writeThemeProps();

        // write Chars
        writeChars();

        // write Paras
        writeParas();

        // write Tabs
        writeTabs();

        // write Connections
        writeConnections();

        // write Connections (ABCD)
        writeConnectionABCDs();

        // write ForeignData
        writeForeignData();
        m_writer.writeEndElement();
    }

    private void writeForeignData() {
        ExpForeignData expData = new ExpForeignData(m_styleSheet.getForeignData(), m_writer);
        expData.write();
    }

    private void writePrintProps() {
        ExpPrintProps expPrintProps = new ExpPrintProps(m_styleSheet.getPrintProps(), m_writer);
        expPrintProps.write();
    }

    private void writeConnectionABCDs() {
        if (m_styleSheet.getConnectionABCDs().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionABCDConst.CONNECTION_ABCD);
        m_writer.writeEndElement();
        for (ConnectionABCD con : m_styleSheet.getConnectionABCDs()) {
            writeConnectionABCD(con);
        }
    }

    private void writeConnectionABCD(ConnectionABCD con) {
        ExpConnectionABCD expCon = new ExpConnectionABCD(con, m_writer);
        expCon.write();
    }

    private void writeConnections() {
        if (m_styleSheet.getConnections().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ConnectionConst.CONNECTION);
        m_writer.writeEndElement();
        for (Connection con : m_styleSheet.getConnections()) {
            writeConnection(con);
        }
    }

    private void writeConnection(Connection con) {
        ExpConnection expCon = new ExpConnection(con, m_writer);
        expCon.write();
    }

    private void writeTabs() {
        if (m_styleSheet.getTabsCollection().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.TabsConst.TABS);

        for (int i = 0; i < m_styleSheet.getTabsCollection().size(); i++) {
            TabCollection tabs = m_styleSheet.getTabsCollection().get(i);
            if (tabs.size() == 0) {
                m_writer.writeStartElement(VsdxConst.ROW);
                m_writer.writeAttribute(DGConst.IX, 0);
                m_writer.writeEndElement();
            } else {
                for (int j = 0; j < tabs.size(); j++) {
                    Tab tab = tabs.get(j);
                    writeTab(tab, j);
                }
            }
        }
        m_writer.writeEndElement();
    }

    private void writeTab(Tab tab, int num) {
        ExpTab expTab = new ExpTab(tab, m_writer);
        expTab.write(num);
    }

    private void writeParas() {
        if (m_styleSheet.getParas().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.ParaConst.PARA_VSDX);

        for (Para pr : m_styleSheet.getParas()) {
            writePara(pr);
        }
        m_writer.writeEndElement();
    }

    private void writePara(Para pr) {
        ExpPara expPara = new ExpPara(pr, m_writer);
        expPara.write();
    }

    private void writeChars() {
        if (m_styleSheet.getChars().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.CharConst.CHAR_VSDX);

        for (Char ch : m_styleSheet.getChars()) {
            if (!ch.getFont().getUfe().isDefault()) {
                String f = ch.getFont().getUfe().getF();
                if (MiscUtils.isNumber(f)) {
                    ch.getFont().getUfe().setF("");
                }
            }
            writeChar(ch);
        }
        m_writer.writeEndElement();
    }

    private void writeChar(Char ch) {
        ExpChar expChar = new ExpChar(ch, m_writer);
        expChar.write();
    }

    private void writePageLayout() {
        writeResizePage();
        writeEnableGrid();
        writeDynamicsOff();
        writeCtrlAsInput();
        writePlaceStyle();
        writeRouteStyle();
        writePlaceDepth();
        writePlowCode();
        writeLineJumpCode();
        writeLineJumpStyle();
        writePageLineJumpDirX();
        writePageLineJumpDirY();
        writeLineToNodeX();
        writeLineToNodeY();
        writeBlockSizeX();
        writeBlockSizeY();
        writeAvenueSizeX();
        writeAvenueSizeY();
        writeLineToLineX();
        writeLineToLineY();
        writeLineJumpFactorX();
        writeLineJumpFactorY();
        writLineAdjustFrom();
        writePageLineAdjustTo();
        writePlaceFlip();
        writeLineRouteExt();
        writePageShapeSplit();
    }

    private void writeThemeProps() {
        ExpThemeProps expCon = new ExpThemeProps(m_styleSheet.getThemeProps(), m_writer);
        expCon.write();
    }

    private void writeLayout() {
        writeShapePermeableX();
        writeShapePermeableY();
        writeShapePermeablePlace();
        writeShapeFixedCode();
        writeShapePlowCode();
        writeShapeRouteStyle();
        writeConFixedCode();
        writeConLineJumpCode();
        writeConLineJumpStyle();
        writeConLineJumpDirX();
        writeConLineJumpDirY();
        writeShapePlaceFlip();
        writeConLineRouteExt();
        writeShapeSplit();
        writeShapeSplittable();
    }

    private void writeGroup() {
        writeSelectMode();
        writeDisplayMode();
        writeIsDropTarget();
        writeIsSnapTarget();
        writeIsTextEditTarget();
        writeDontMoveChildren();
    }

    private void writeImage() {
        writeGamma();
        writeContrast();
        writeBrightness();
        writeSharpen();
        writeBlur();
        writeDenoise();
        writeTransparency();
    }

    private void writeRulerGrid() {
        writeXRulerDensity();
        writeYRulerDensity();
        writeXRulerOrigin();
        writeYRulerOrigin();
        writeXGridDensity();
        writeYGridDensity();
        writeXGridSpacing();
        writeYGridSpacing();
        writeXGridOrigin();
        writeYGridOrigin();
    }

    private void writeMisc() {
        writeNoObjHandles();
        writeNonPrinting();
        writeNoCtlHandles();
        writeNoAlignBox();
        writeUpdateAlignBox();
        writeHideText();
        writeDynFeedback();
        writeGlueType();
        writeWalkPreference();
        writeBegTrigger();
        writeEndTrigger();
        writObjType();
        writeComment();
        writeIsDropSource();
        writeNoLiveDynamics();
        writeLangID();
        writeShapeKeywords();
        writeDropOnPageScale();
        writeLocalizeMerge();
        writeCalendar();
    }

    private void writeProtection() {
        writeLockWidth();
        writeLockHeight();
        writeLockMoveX();
        writeLockMoveY();
        writeLockAspect();
        writeLockDelete();
        writeLockBegin();
        writeLockEnd();
        writeLockRotate();
        writeLockCrop();
        writeLockVtxEdit();
        writeLockTextEdit();
        writeLockFormat();
        writeLockGroup();
        writeLockCalcWH();
        writeLockSelect();
        writeLockCustProp();
        writeLockFromGroupFormat();
        writeLockThemeColors();
        writeLockThemeEffects();
        writeLockThemeConnectors();
    }

    private void writeStyleProp() {
        writeEnableLineProps();
        writeEnableFillProps();
        writeEnableTextProps();
        writeHideForApply();
    }

    private void writeLine() {
        new ExpLine(m_styleSheet.getLine(), m_writer).write();
    }

    private void writeGradientLine() {
        new ExpLineGradient(m_styleSheet.getLine().getGradientLine(), m_writer).write();
    }

    private void writeFill() {
        new ExpFill(m_styleSheet.getFill(), m_writer).write();
    }

    private void writeGradientFill() {
        new ExpGradientFill(m_styleSheet.getFill().getGradientFill(), m_writer).write();
    }

    private void writeEvent() {
        new ExpEvent(m_styleSheet.getEvent(), m_writer).write();
    }

    private void writeTextBlock() {
        writeLeftMargin();
        writeRightMargin();
        writeTopMargin();
        writeBottomMargin();
        writeVerticalAlign();
        writeTextBkgnd();
        writeDefaultTabStop();
        writeTextDirection();
        writeTextBkgndTrans();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(StyleSheetConst.ID, m_styleSheet.getID());
        m_writer.writeAttributeString(StyleSheetConst.NAME, m_styleSheet.getName());
        m_writer.writeAttributeString(StyleSheetConst.NAME_U, m_styleSheet.getNameU());
        if (m_styleSheet.getLineStyle() != null) {
            m_writer.writeAttribute(StyleSheetConst.LINE_STYLE, m_styleSheet.getLineStyle().getID());
        }
        if (m_styleSheet.getFillStyle() != null) {
            m_writer.writeAttribute(StyleSheetConst.FILL_STYLE, m_styleSheet.getFillStyle().getID());
        }
        if (m_styleSheet.getTextStyle() != null) {
            m_writer.writeAttribute(StyleSheetConst.TEXT_STYLE, m_styleSheet.getTextStyle().getID());
        }
    }

    // ----- WriteStyleProp -----
    void writeEnableLineProps() {
        m_writer.saveValue(DGConst.StylePropConst.ENABLE_LINE_PROPS, m_styleSheet.getStyleProp().getEnableLineProps());
    }

    void writeEnableFillProps() {
        m_writer.saveValue(DGConst.StylePropConst.ENABLE_FILL_PROPS, m_styleSheet.getStyleProp().getEnableFillProps());
    }

    void writeEnableTextProps() {
        m_writer.saveValue(DGConst.StylePropConst.ENABLE_TEXT_PROPS, m_styleSheet.getStyleProp().getEnableTextProps());
    }

    void writeHideForApply() {
        m_writer.saveValue(DGConst.StylePropConst.HIDE_FOR_APPLY, m_styleSheet.getStyleProp().getHideForApply());
    }

    // ----- Write text block -----
    void writeLeftMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.LEFT_MARGIN, m_styleSheet.getTextBlock().getLeftMargin());
    }

    void writeRightMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.RIGHT_MARGIN, m_styleSheet.getTextBlock().getRightMargin());
    }

    void writeTopMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.TOP_MARGIN, m_styleSheet.getTextBlock().getTopMargin());
    }

    void writeBottomMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.BOTTOM_MARGIN, m_styleSheet.getTextBlock().getBottomMargin());
    }

    void writeVerticalAlign() {
        m_writer.saveValue(DGConst.TextBlockConst.VERTICAL_ALIGN,
                m_styleSheet.getTextBlock().getVerticalAlign().getUfe(),
                (int) m_styleSheet.getTextBlock().getVerticalAlign().getValue());
    }

    void writeTextBkgnd() {
        m_writer.saveValue(DGConst.TextBlockConst.TEXT_BKGND, m_styleSheet.getTextBlock().getTextBkgnd());
    }

    void writeDefaultTabStop() {
        m_writer.saveValue(DGConst.TextBlockConst.DEFAULT_TAB_STOP, m_styleSheet.getTextBlock().getDefaultTabStop());
    }

    void writeTextDirection() {
        m_writer.saveValue(DGConst.TextBlockConst.TEXT_DIRECTION,
                m_styleSheet.getTextBlock().getTextDirection().getUfe(),
                (int) m_styleSheet.getTextBlock().getTextDirection().getValue());
    }

    void writeTextBkgndTrans() {
        m_writer.saveValue(DGConst.TextBlockConst.TEXT_BKGND_TRANS, m_styleSheet.getTextBlock().getTextBkgndTrans());
    }

    // ----- Write Protection -----
    void writeLockWidth() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_WIDTH, m_styleSheet.getProtection().getLockWidth());
    }

    void writeLockHeight() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_HEIGHT, m_styleSheet.getProtection().getLockHeight());
    }

    void writeLockMoveX() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_MOVE_X, m_styleSheet.getProtection().getLockMoveX());
    }

    void writeLockMoveY() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_MOVE_Y, m_styleSheet.getProtection().getLockMoveY());
    }

    void writeLockAspect() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_ASPECT, m_styleSheet.getProtection().getLockAspect());
    }

    void writeLockDelete() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_DELETE, m_styleSheet.getProtection().getLockDelete());
    }

    void writeLockBegin() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_BEGIN, m_styleSheet.getProtection().getLockBegin());
    }

    void writeLockEnd() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_END, m_styleSheet.getProtection().getLockEnd());
    }

    void writeLockRotate() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_ROTATE, m_styleSheet.getProtection().getLockRotate());
    }

    void writeLockCrop() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CROP, m_styleSheet.getProtection().getLockCrop());
    }

    void writeLockVtxEdit() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_VTX_EDIT, m_styleSheet.getProtection().getLockVtxEdit());
    }

    void writeLockTextEdit() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_TEXT_EDIT, m_styleSheet.getProtection().getLockTextEdit());
    }

    void writeLockFormat() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_FORMAT, m_styleSheet.getProtection().getLockFormat());
    }

    void writeLockGroup() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_GROUP, m_styleSheet.getProtection().getLockGroup());
    }

    void writeLockCalcWH() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CALC_WH, m_styleSheet.getProtection().getLockCalcWH());
    }

    void writeLockSelect() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_SELECT, m_styleSheet.getProtection().getLockSelect());
    }

    void writeLockCustProp() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CUST_PROP, m_styleSheet.getProtection().getLockCustProp());
    }

    void writeLockFromGroupFormat() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_FROM_GROUP_FORMAT, m_styleSheet.getProtection().getLockFromGroupFormat());
    }

    void writeLockThemeColors() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_THEME_COLORS, m_styleSheet.getProtection().getLockThemeColors());
    }

    void writeLockThemeEffects() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_THEME_EFFECTS, m_styleSheet.getProtection().getLockThemeEffects());
    }

    void writeLockThemeConnectors() {
    }

    // ----- Write Misc -----
    void writeNoObjHandles() {
        m_writer.saveValue(DGConst.MiscConst.NO_OBJ_HANDLES, m_styleSheet.getMisc().getNoObjHandles());
    }

    void writeNonPrinting() {
        m_writer.saveValue(DGConst.MiscConst.NON_PRINTING, m_styleSheet.getMisc().getNonPrinting());
    }

    void writeNoCtlHandles() {
        m_writer.saveValue(DGConst.MiscConst.NO_CTL_HANDLES, m_styleSheet.getMisc().getNoCtlHandles());
    }

    void writeNoAlignBox() {
        m_writer.saveValue(DGConst.MiscConst.NO_ALIGN_BOX, m_styleSheet.getMisc().getNoAlignBox());
    }

    void writeUpdateAlignBox() {
        m_writer.saveValue(DGConst.MiscConst.UPDATE_ALIGN_BOX, m_styleSheet.getMisc().getUpdateAlignBox());
    }

    void writeHideText() {
        m_writer.saveValue(DGConst.MiscConst.HIDE_TEXT, m_styleSheet.getMisc().getHideText());
    }

    void writeDynFeedback() {
        m_writer.saveValue(DGConst.MiscConst.DYN_FEEDBACK,
                m_styleSheet.getMisc().getDynFeedback().getUfe(),
                (int) m_styleSheet.getMisc().getDynFeedback().getValue());
    }

    void writeGlueType() {
        m_writer.saveValue(DGConst.MiscConst.GLUE_TYPE,
                m_styleSheet.getMisc().getGlueType().getUfe(),
                (int) m_styleSheet.getMisc().getGlueType().getValue());
    }

    void writeWalkPreference() {
        m_writer.saveValue(DGConst.MiscConst.WALK_PREFERENCE,
                m_styleSheet.getMisc().getWalkPreference().getUfe(),
                (int) m_styleSheet.getMisc().getWalkPreference().getValue());
    }

    void writeBegTrigger() {
        m_writer.saveValue(DGConst.MiscConst.BEG_TRIGGER, m_styleSheet.getMisc().getBegTrigger());
    }

    void writeEndTrigger() {
        m_writer.saveValue(DGConst.MiscConst.END_TRIGGER, m_styleSheet.getMisc().getEndTrigger());
    }

    void writObjType() {
        m_writer.saveValue(DGConst.MiscConst.OBJ_TYPE,
                m_styleSheet.getMisc().getObjType().getUfe(),
                (int) m_styleSheet.getMisc().getObjType().getValue());
    }

    void writeComment() {
        m_writer.saveValue(DGConst.MiscConst.COMMENT, m_styleSheet.getMisc().getComment());
    }

    void writeIsDropSource() {
        m_writer.saveValue(DGConst.MiscConst.IS_DROP_SOURCE, m_styleSheet.getMisc().getIsDropSource());
    }

    void writeNoLiveDynamics() {
        m_writer.saveValue(DGConst.MiscConst.NO_LIVE_DYNAMICS, m_styleSheet.getMisc().getNoLiveDynamics());
    }

    void writeLangID() {
        m_writer.saveValue(DGConst.MiscConst.LANG_ID, m_styleSheet.getMisc().getLangID());
    }

    void writeShapeKeywords() {
        m_writer.saveValue(DGConst.MiscConst.SHAPE_KEYWORDS, m_styleSheet.getMisc().getShapeKeywords());
    }

    void writeDropOnPageScale() {
        m_writer.saveValue(DGConst.MiscConst.DROP_ON_PAGE_SCALE, m_styleSheet.getMisc().getDropOnPageScale());
    }

    void writeLocalizeMerge() {
        m_writer.saveValue(DGConst.MiscConst.LOCALIZE_MERGE, m_styleSheet.getMisc().getLocalizeMerge());
    }

    void writeCalendar() {
        m_writer.saveValue(DGConst.MiscConst.CALENDAR,
                m_styleSheet.getMisc().getCalendar().getUfe(),
                (int) m_styleSheet.getMisc().getCalendar().getValue());
    }

    // ----- WriteRulerGrid -----
    void writeXRulerDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.X_RULER_DENSITY,
                m_styleSheet.getRulerGrid().getXRulerDensity().getUfe(),
                (int) m_styleSheet.getRulerGrid().getXRulerDensity().getValue());
    }

    void writeYRulerDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_RULER_DENSITY,
                m_styleSheet.getRulerGrid().getYRulerDensity().getUfe(),
                (int) m_styleSheet.getRulerGrid().getYRulerDensity().getValue());
    }

    void writeXRulerOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.X_RULER_ORIGIN, m_styleSheet.getRulerGrid().getXRulerOrigin());
    }

    void writeYRulerOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_RULER_ORIGIN, m_styleSheet.getRulerGrid().getYRulerOrigin());
    }

    void writeXGridDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_DENSITY,
                m_styleSheet.getRulerGrid().getXGridDensity().getUfe(),
                (int) m_styleSheet.getRulerGrid().getXGridDensity().getValue());
    }

    void writeYGridDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_DENSITY,
                m_styleSheet.getRulerGrid().getYGridDensity().getUfe(),
                (int) m_styleSheet.getRulerGrid().getYGridDensity().getValue());
    }

    void writeXGridSpacing() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_SPACING, m_styleSheet.getRulerGrid().getXGridSpacing());
    }

    void writeYGridSpacing() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_SPACING, m_styleSheet.getRulerGrid().getYGridSpacing());
    }

    void writeXGridOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_ORIGIN, m_styleSheet.getRulerGrid().getXGridOrigin());
    }

    void writeYGridOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_ORIGIN, m_styleSheet.getRulerGrid().getYGridOrigin());
    }

    // ----- WriteImage -----
    void writeGamma() {
        m_writer.saveValue(DGConst.ImageConst.GAMMA, m_styleSheet.getImage().getGamma());
    }

    void writeContrast() {
        m_writer.saveValue(DGConst.ImageConst.CONTRAST, m_styleSheet.getImage().getContrast());
    }

    void writeBrightness() {
        m_writer.saveValue(DGConst.ImageConst.BRIGHTNESS, m_styleSheet.getImage().getBrightness());
    }

    void writeSharpen() {
        m_writer.saveValue(DGConst.ImageConst.SHARPEN, m_styleSheet.getImage().getSharpen());
    }

    void writeBlur() {
        m_writer.saveValue(DGConst.ImageConst.BLUR, m_styleSheet.getImage().getBlur());
    }

    void writeDenoise() {
        m_writer.saveValue(DGConst.ImageConst.DENOISE, m_styleSheet.getImage().getDenoise());
    }

    void writeTransparency() {
        m_writer.saveValue(DGConst.ImageConst.TRANSPARENCY, m_styleSheet.getImage().getTransparency());
    }

    // ----- WriteGroup -----
    void writeSelectMode() {
        m_writer.saveValue(DGConst.GroupConst.SELECT_MODE,
                m_styleSheet.getGroup().getSelectMode().getUfe(),
                (int) m_styleSheet.getGroup().getSelectMode().getValue());
    }

    void writeDisplayMode() {
        m_writer.saveValue(DGConst.GroupConst.DISPLAY_MODE,
                m_styleSheet.getGroup().getDisplayMode().getUfe(),
                (int) m_styleSheet.getGroup().getDisplayMode().getValue());
    }

    void writeIsDropTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_DROP_TARGET, m_styleSheet.getGroup().getIsDropTarget());
    }

    void writeIsSnapTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_SNAP_TARGET, m_styleSheet.getGroup().getIsSnapTarget());
    }

    void writeIsTextEditTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_TEXT_EDIT_TARGET, m_styleSheet.getGroup().getIsTextEditTarget());
    }

    void writeDontMoveChildren() {
        m_writer.saveValue(DGConst.GroupConst.DONT_MOVE_CHILDREN, m_styleSheet.getGroup().getDontMoveChildren());
    }

    // ----- WriteLayout -----
    void writeShapePermeableX() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_X, m_styleSheet.getLayout().getShapePermeableX());
    }

    void writeShapePermeableY() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_Y, m_styleSheet.getLayout().getShapePermeableY());
    }

    void writeShapePermeablePlace() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_PLACE, m_styleSheet.getLayout().getShapePermeablePlace());
    }

    void writeShapeFixedCode() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_FIXED_CODE,
                m_styleSheet.getLayout().getShapeFixedCode().getUfe(),
                (int) m_styleSheet.getLayout().getShapeFixedCode().getValue());
    }

    void writeShapePlowCode() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PLOW_CODE,
                m_styleSheet.getLayout().getShapePlowCode().getUfe(),
                (int) m_styleSheet.getLayout().getShapePlowCode().getValue());
    }

    void writeShapeRouteStyle() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_ROUTE_STYLE,
                m_styleSheet.getLayout().getShapeRouteStyle().getUfe(),
                (int) m_styleSheet.getLayout().getShapeRouteStyle().getValue());
    }

    void writeConFixedCode() {
        m_writer.saveValue(DGConst.LayoutConst.CON_FIXED_CODE,
                m_styleSheet.getLayout().getConFixedCode().getUfe(),
                (int) m_styleSheet.getLayout().getConFixedCode().getValue());
    }

    void writeConLineJumpCode() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_CODE,
                m_styleSheet.getLayout().getConLineJumpCode().getUfe(),
                (int) m_styleSheet.getLayout().getConLineJumpCode().getValue());
    }

    void writeConLineJumpStyle() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_STYLE,
                m_styleSheet.getLayout().getConLineJumpStyle().getUfe(),
                (int) m_styleSheet.getLayout().getConLineJumpStyle().getValue());
    }

    void writeConLineJumpDirX() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_DIR_X,
                m_styleSheet.getLayout().getConLineJumpDirX().getUfe(),
                (int) m_styleSheet.getLayout().getConLineJumpDirX().getValue());
    }

    void writeConLineJumpDirY() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_DIR_Y,
                m_styleSheet.getLayout().getConLineJumpDirY().getUfe(),
                (int) m_styleSheet.getLayout().getConLineJumpDirY().getValue());
    }

    void writeShapePlaceFlip() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PLACE_FLIP,
                m_styleSheet.getLayout().getShapePlaceFlip().getUfe(),
                (int) m_styleSheet.getLayout().getShapePlaceFlip().getValue());
    }

    void writeConLineRouteExt() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_ROUTE_EXT,
                m_styleSheet.getLayout().getConLineRouteExt().getUfe(),
                (int) m_styleSheet.getLayout().getConLineRouteExt().getValue());
    }

    void writeShapeSplit() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_SPLIT, m_styleSheet.getLayout().getShapeSplit());
    }

    void writeShapeSplittable() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_SPLITTABLE, m_styleSheet.getLayout().getShapeSplittable());
    }

    // ----- WritePageLayout -----
    void writeResizePage() {
        m_writer.saveValue(DGConst.PageLayoutConst.RESIZE_PAGE, m_styleSheet.getPageLayout().getResizePage());
    }

    void writeEnableGrid() {
        m_writer.saveValue(DGConst.PageLayoutConst.ENABLE_GRID, m_styleSheet.getPageLayout().getEnableGrid());
    }

    void writeDynamicsOff() {
        m_writer.saveValue(DGConst.PageLayoutConst.DYNAMICS_OFF, m_styleSheet.getPageLayout().getDynamicsOff());
    }

    void writeCtrlAsInput() {
        m_writer.saveValue(DGConst.PageLayoutConst.CTRL_AS_INPUT, m_styleSheet.getPageLayout().getCtrlAsInput());
    }

    void writePlaceStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_STYLE,
                m_styleSheet.getPageLayout().getPlaceStyle().getUfe(),
                (int) m_styleSheet.getPageLayout().getPlaceStyle().getValue());
    }

    void writeRouteStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.ROUTE_STYLE,
                m_styleSheet.getPageLayout().getRouteStyle().getUfe(),
                (int) m_styleSheet.getPageLayout().getRouteStyle().getValue());
    }

    void writePlaceDepth() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_DEPTH,
                m_styleSheet.getPageLayout().getPlaceDepth().getUfe(),
                (int) m_styleSheet.getPageLayout().getPlaceDepth().getValue());
    }

    void writePlowCode() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLOW_CODE, m_styleSheet.getPageLayout().getPlowCode());
    }

    void writeLineJumpCode() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_CODE,
                m_styleSheet.getPageLayout().getLineJumpCode().getUfe(),
                (int) m_styleSheet.getPageLayout().getLineJumpCode().getValue());
    }

    void writeLineJumpStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_STYLE,
                m_styleSheet.getPageLayout().getLineJumpStyle().getUfe(),
                (int) m_styleSheet.getPageLayout().getLineJumpStyle().getValue());
    }

    void writePageLineJumpDirX() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_X,
                m_styleSheet.getPageLayout().getPageLineJumpDirX().getUfe(),
                (int) m_styleSheet.getPageLayout().getPageLineJumpDirX().getValue());
    }

    void writePageLineJumpDirY() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_Y,
                m_styleSheet.getPageLayout().getPageLineJumpDirY().getUfe(),
                (int) m_styleSheet.getPageLayout().getPageLineJumpDirY().getValue());
    }

    void writeLineToNodeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_NODE_X, m_styleSheet.getPageLayout().getLineToNodeX());
    }

    void writeLineToNodeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_NODE_Y, m_styleSheet.getPageLayout().getLineToNodeY());
    }

    void writeBlockSizeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.BLOCK_SIZE_X, m_styleSheet.getPageLayout().getBlockSizeX());
    }

    void writeBlockSizeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.BLOCK_SIZE_Y, m_styleSheet.getPageLayout().getBlockSizeY());
    }

    void writeAvenueSizeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.AVENUE_SIZE_X, m_styleSheet.getPageLayout().getAvenueSizeX());
    }

    void writeAvenueSizeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.AVENUE_SIZE_Y, m_styleSheet.getPageLayout().getAvenueSizeY());
    }

    void writeLineToLineX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_LINE_X, m_styleSheet.getPageLayout().getLineToLineX());
    }

    void writeLineToLineY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_LINE_Y, m_styleSheet.getPageLayout().getLineToLineY());
    }

    void writeLineJumpFactorX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_FACTOR_X, m_styleSheet.getPageLayout().getLineJumpFactorX());
    }

    void writeLineJumpFactorY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_FACTOR_Y, m_styleSheet.getPageLayout().getLineJumpFactorY());
    }

    void writLineAdjustFrom() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ADJUST_FROM,
                m_styleSheet.getPageLayout().getLineAdjustFrom().getUfe(),
                (int) m_styleSheet.getPageLayout().getLineAdjustFrom().getValue());
    }

    void writePageLineAdjustTo() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ADJUST_TO,
                m_styleSheet.getPageLayout().getLineAdjustTo().getUfe(),
                (int) m_styleSheet.getPageLayout().getLineAdjustTo().getValue());
    }

    void writePlaceFlip() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_FLIP,
                m_styleSheet.getPageLayout().getPlaceFlip().getUfe(),
                (int) m_styleSheet.getPageLayout().getPlaceFlip().getValue());
    }

    void writeLineRouteExt() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ROUTE_EXT,
                m_styleSheet.getPageLayout().getLineRouteExt().getUfe(),
                (int) m_styleSheet.getPageLayout().getLineRouteExt().getValue());
    }

    void writePageShapeSplit() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_SHAPE_SPLIT, m_styleSheet.getPageLayout().getPageShapeSplit());
    }
}
