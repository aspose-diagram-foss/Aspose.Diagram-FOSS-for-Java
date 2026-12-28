package org.aspose.diagram;

/**
 * This class provides filling an empty diagram with default values.
 */
class DiagramMaker {

    static void fillDiagramDefaultValues(Diagram diagram) {
        diagram.getDocumentSheet().setNameU("TheDoc");
        diagram.getDocumentSheet().setName("TheDoc");
        diagram.setVersion("201");
        setDefaultStyle(diagram);
        setColors(diagram.getColors());
        setFonts(diagram);
        createOnePage(diagram);
    }

    private static void setDefaultStyle(Diagram diagram) {
        addNoStyleStyleSheet(diagram);
        addTextOnlyStyleSheet(diagram);
        addNoneStyleSheet(diagram);
        addNormalStyleSheet(diagram);
        addGuideStyleSheet(diagram);
        setFillLineTextStyleSheet(diagram);
    }

    private static void addNoStyleStyleSheet(Diagram diagram) {
        StyleSheet styleSheet = new StyleSheet(diagram.getStyleSheets().getNode());
        styleSheet.setName("No Style");
        styleSheet.setNameU("No Style");
        styleSheet.getStyleProp().getEnableFillProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableLineProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableTextProps().setValue(BOOL.TRUE);

        styleSheet.getEvent().getEventDblClick().setValue(0);
        styleSheet.getEvent().getEventDblClick().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getEvent().getEventDrop().setValue(0);
        styleSheet.getEvent().getEventDrop().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getEvent().getEventMultiDrop().setValue(0);
        styleSheet.getEvent().getEventMultiDrop().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getEvent().getEventXFMod().setValue(0);
        styleSheet.getEvent().getEventXFMod().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getEvent().getTheData().setValue(0);
        styleSheet.getEvent().getTheData().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getEvent().getTheText().setValue(0);
        styleSheet.getEvent().getTheText().getUfe().setF(BinConst.NO_FORMULA);

        styleSheet.getGroup().getDisplayMode().setValue(DisplayModeValue.DISPLAYS_SHAPE_FRONT_MEMBER_SHAPES);
        styleSheet.getGroup().getIsSnapTarget().setValue(BOOL.TRUE);
        styleSheet.getGroup().getIsTextEditTarget().setValue(BOOL.TRUE);
        styleSheet.getGroup().getSelectMode().setValue(SelectModeValue.GROUP_SHAPE_FIRST);

        styleSheet.getImage().getBlur().setValue(0);
        styleSheet.getImage().getBrightness().setValue(0.5);
        styleSheet.getImage().getContrast().setValue(0.5);
        styleSheet.getImage().getDenoise().setValue(0);
        styleSheet.getImage().getGamma().setValue(1);
        styleSheet.getImage().getSharpen().setValue(0);
        styleSheet.getImage().getTransparency().setValue(0);

        styleSheet.getLayout().getConFixedCode().setValue(ConFixedCodeValue.REROUTE_FREELY);
        styleSheet.getLayout().getConLineJumpCode().setValue(ConLineJumpCodeValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpDirX().setValue(ConLineJumpDirXValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpDirY().setValue(ConLineJumpDirYValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpStyle().setValue(ConLineJumpStyleValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineRouteExt().setValue(ConLineRouteExtValue.PAGE_DEFAULT);
        styleSheet.getLayout().getDisplayLevel().setValue(0);
        styleSheet.getLayout().getShapeFixedCode().setValue(0);
        styleSheet.getLayout().getShapePlaceFlip().setValue(ShapePlaceFlipValue.USE_PAGE_DEFAULT);
        styleSheet.getLayout().getShapePlaceStyle().setValue(ShapePlaceStyleValue.PLACE_DEFAULT);
        styleSheet.getLayout().getShapePlowCode().setValue(ShapePlowCodeValue.USE_PAGE_DEFAULT);
        styleSheet.getLayout().getShapeRouteStyle().setValue(ShapeRouteStyleValue.PAGE_DEFAULT);

        styleSheet.getMisc().getBegTrigger().setValue(0);
        styleSheet.getMisc().getCalendar().setValue(CalendarValue.WESTERN);
        styleSheet.getMisc().getDropOnPageScale().setValue(1);
        styleSheet.getMisc().getDynFeedback().setValue(DynFeedbackValue.REMAIN_STRAIGHT);
        styleSheet.getMisc().getEndTrigger().setValue(0);
        styleSheet.getMisc().getGlueType().setValue(GlueTypeValue.ALLOW_DYNAMIC_GLUE_FOR_DYNAMIC_CONNECTOR);
        styleSheet.getMisc().getLangID().setValue(1033);
        styleSheet.getMisc().getObjType().setValue(ObjTypeValue.DRAWING_CONTEXT);
        styleSheet.getMisc().getWalkPreference().setValue(WalkPreferenceValue.SIDE_TO_SIDE_CONNECTIONS);

        styleSheet.getPageLayout().getAvenueSizeX().setValue(0.29527559055118108);
        styleSheet.getPageLayout().getAvenueSizeY().setValue(0.29527559055118108);
        styleSheet.getPageLayout().getBlockSizeX().setValue(0.19685039370078738);
        styleSheet.getPageLayout().getBlockSizeY().setValue(0.19685039370078738);
        styleSheet.getPageLayout().getLineAdjustFrom().setValue(LineAdjustFromValue.UNRELATED_LINES);
        styleSheet.getPageLayout().getLineAdjustTo().setValue(LineAdjustToValue.ROUTING_STYLE_DEFAULT);
        styleSheet.getPageLayout().getLineJumpCode().setValue(LineJumpCodeValue.HORIZONTAL_LINES);
        styleSheet.getPageLayout().getLineJumpFactorX().setValue(0.66666666666667);
        styleSheet.getPageLayout().getLineJumpFactorY().setValue(0.66666666666667);
        styleSheet.getPageLayout().getLineJumpStyle().setValue(LineJumpStyleValue.DEFAULT);
        styleSheet.getPageLayout().getLineRouteExt().setValue(LineRouteExtValue.DEFAULT);
        styleSheet.getPageLayout().getLineToLineX().setValue(0.098425196850393692);
        styleSheet.getPageLayout().getLineToLineY().setValue(0.098425196850393692);
        styleSheet.getPageLayout().getLineToNodeX().setValue(0.098425196850393692);
        styleSheet.getPageLayout().getLineToNodeY().setValue(0.098425196850393692);
        styleSheet.getPageLayout().getPageLineJumpDirX().setValue(PageLineJumpDirXValue.DEFAULT_UP);
        styleSheet.getPageLayout().getPageLineJumpDirY().setValue(PageLineJumpDirYValue.DEFAULTLEFT);
        styleSheet.getPageLayout().getPlaceDepth().setValue(PlaceDepthValue.PAGE_DEFAULT);
        styleSheet.getPageLayout().getPlaceFlip().setValue(PlaceFlipValue.DEFAULT_NO_FLIP);
        styleSheet.getPageLayout().getPlaceStyle().setValue(PlaceStyleValue.DEFAULT_RADIAL);
        styleSheet.getPageLayout().getRouteStyle().setValue(RouteStyleValue.DEFAULT_RIGHT_ANGLE);

        styleSheet.getPrintProps().getPageBottomMargin().setValue(0.25);
        styleSheet.getPrintProps().getPageLeftMargin().setValue(0.25);
        styleSheet.getPrintProps().getPageRightMargin().setValue(0.25);
        styleSheet.getPrintProps().getPageTopMargin().setValue(0.25);
        styleSheet.getPrintProps().getPagesX().setValue(1);
        styleSheet.getPrintProps().getPagesY().setValue(1);
        styleSheet.getPrintProps().getPaperKind().setValue(9);
        styleSheet.getPrintProps().getPaperSource().setValue(7);
        styleSheet.getPrintProps().getPrintPageOrientation().setValue(PrintPageOrientationValue.PORTRAIT);
        styleSheet.getPrintProps().getScaleX().setValue(1);
        styleSheet.getPrintProps().getScaleY().setValue(1);

        styleSheet.getProtection().getLockBegin().setValue(BOOL.FALSE);

        styleSheet.getRulerGrid().getXGridDensity().setValue(GridDensityValue.FINE);
        styleSheet.getRulerGrid().getXGridOrigin().setValue(0);
        styleSheet.getRulerGrid().getXGridSpacing().setValue(0);
        styleSheet.getRulerGrid().getXRulerDensity().setValue(RulerDensityValue.FINE);
        styleSheet.getRulerGrid().getXRulerOrigin().setValue(0);
        styleSheet.getRulerGrid().getYGridDensity().setValue(GridDensityValue.FINE);
        styleSheet.getRulerGrid().getYGridOrigin().setValue(0);
        styleSheet.getRulerGrid().getYGridSpacing().setValue(0);
        styleSheet.getRulerGrid().getYRulerDensity().setValue(RulerDensityValue.FINE);
        styleSheet.getRulerGrid().getYRulerOrigin().setValue(0);

        styleSheet.getLine().getLineWeight().setValue(0.01);
        styleSheet.getLine().getLineColor().setValue("0");
        styleSheet.getLine().getLinePattern().setValue(LinePatternValue.SOLID);
        styleSheet.getLine().getRounding().setValue(0);
        styleSheet.getLine().getEndArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getBeginArrow().setValue(0);
        styleSheet.getLine().getEndArrow().setValue(0);
        styleSheet.getLine().getLineCap().setValue(0);
        styleSheet.getLine().getBeginArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getLineColorTrans().setValue(0);

        styleSheet.getFill().getFillForegnd().setValue("1");
        styleSheet.getFill().getFillBkgnd().setValue("0");
        styleSheet.getFill().getFillPattern().setValue(1);
        styleSheet.getFill().getShdwForegnd().setValue("0");
        styleSheet.getFill().getShdwBkgnd().setValue("1");
        styleSheet.getFill().getShdwPattern().setValue(0);
        styleSheet.getFill().getFillForegndTrans().setValue(0);
        styleSheet.getFill().getFillBkgndTrans().setValue(0);
        styleSheet.getFill().getShdwForegndTrans().setValue(0);
        styleSheet.getFill().getShdwBkgndTrans().setValue(0);
        styleSheet.getFill().getShapeShdwType().setValue(ShapeShdwTypeValue.USE_PAGE);
        styleSheet.getFill().getShapeShdwOffsetX().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetY().setValue(0);
        styleSheet.getFill().getShapeShdwObliqueAngle().setValue(0);
        styleSheet.getFill().getShapeShdwScaleFactor().setValue(1);

        styleSheet.getTextBlock().getLeftMargin().setValue(0);
        styleSheet.getTextBlock().getRightMargin().setValue(0);
        styleSheet.getTextBlock().getTopMargin().setValue(0);
        styleSheet.getTextBlock().getBottomMargin().setValue(0);
        styleSheet.getTextBlock().getVerticalAlign().setValue(VerticalAlignValue.MIDDLE);
        styleSheet.getTextBlock().getTextBkgnd().setValue("0");
        styleSheet.getTextBlock().getDefaultTabStop().setValue(0.5905511811023622);
        styleSheet.getTextBlock().getTextDirection().setValue(0);
        styleSheet.getTextBlock().getTextBkgndTrans().setValue(0);

        Char currentChar = new Char();
        currentChar.getAsianFont().setValue(0);
        currentChar.getCase().setValue(CaseValue.NORMAL_CASE);
        currentChar.getColorTrans().setValue(0);
        currentChar.getComplexScriptFont().setValue(0);
        currentChar.getComplexScriptSize().setValue(-1);
        currentChar.getLetterspace().setValue(0);
        currentChar.getFont().setValue(3);
        currentChar.getColor().setValue("0");
        currentChar.getStyle().setValue(0);
        currentChar.getFontScale().setValue(1);
        currentChar.getSize().setValue(0.1666666666666667);
        currentChar.getLangID().setValue(1033);
        currentChar.setIX(styleSheet.getChars().add(currentChar));

        Para para = new Para();
        para.getBullet().setValue(BulletValue.NONE);
        para.getBulletFont().setValue(0);
        para.getBulletFontSize().setValue(-1);
        para.getIndFirst().setValue(0);
        para.getIndLeft().setValue(0);
        para.getIndRight().setValue(0);
        para.getSpLine().setValue(-1.2);
        para.getHorzAlign().setValue(HorzAlignValue.CENTER);
        para.getLocalizeBulletFont().setValue(LocalizeFontValue.LOCALIZE_FONT_ONLY_ARIAL_SYMBOL);
        para.getSpAfter().setValue(0);
        para.getSpBefore().setValue(0);
        para.getTextPosAfterBullet().setValue(0);
        para.setIX(styleSheet.getParas().add(para));

        styleSheet.setID(diagram.getStyleSheets().add(styleSheet));
    }

    private static void addTextOnlyStyleSheet(Diagram diagram) {
        StyleSheet styleSheet = new StyleSheet(diagram.getStyleSheets().getNode());
        styleSheet.setName("Text Only");
        styleSheet.setNameU("Text Only");
        styleSheet.getStyleProp().getEnableFillProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableLineProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableTextProps().setValue(BOOL.TRUE);

        styleSheet.getFill().getFillForegnd().setValue("1");
        styleSheet.getFill().getFillForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgnd().setValue("0");
        styleSheet.getFill().getFillBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillPattern().setValue(1);
        styleSheet.getFill().getFillPattern().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwForegnd().setValue("0");
        styleSheet.getFill().getShdwForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgnd().setValue("1");
        styleSheet.getFill().getShdwBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwPattern().setValue(0);
        styleSheet.getFill().getShdwPattern().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillForegndTrans().setValue(0);
        styleSheet.getFill().getFillForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgndTrans().setValue(0);
        styleSheet.getFill().getFillBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwForegndTrans().setValue(0);
        styleSheet.getFill().getShdwForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgndTrans().setValue(1);
        styleSheet.getFill().getShdwBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwType().setValue(ShapeShdwTypeValue.USE_PAGE);
        styleSheet.getFill().getShapeShdwType().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetX().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetX().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetY().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetY().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwObliqueAngle().setValue(0);
        styleSheet.getFill().getShapeShdwObliqueAngle().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwScaleFactor().setValue(0);
        styleSheet.getFill().getShapeShdwScaleFactor().getUfe().setF(BinConst.INH);

        styleSheet.getLine().getLineWeight().setValue(0.01);
        styleSheet.getLine().getLineWeight().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineColor().setValue("0");
        styleSheet.getLine().getLineColor().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLinePattern().setValue(LinePatternValue.SOLID);
        styleSheet.getLine().getLinePattern().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getRounding().setValue(0);
        styleSheet.getLine().getRounding().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getEndArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrow().setValue(0);
        styleSheet.getLine().getBeginArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrow().setValue(0);
        styleSheet.getLine().getEndArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineCap().setValue(0);
        styleSheet.getLine().getLineCap().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getBeginArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineColorTrans().setValue(0);
        styleSheet.getLine().getLineColorTrans().getUfe().setF(BinConst.INH);

        styleSheet.getTextBlock().getLeftMargin().setValue(0);
        styleSheet.getTextBlock().getRightMargin().setValue(0);
        styleSheet.getTextBlock().getTopMargin().setValue(0);
        styleSheet.getTextBlock().getBottomMargin().setValue(0);
        styleSheet.getTextBlock().getVerticalAlign().setValue(VerticalAlignValue.TOP);
        styleSheet.getTextBlock().getTextBkgnd().setValue("0");
        styleSheet.getTextBlock().getDefaultTabStop().setValue(0.590551181102362);
        styleSheet.getTextBlock().getDefaultTabStop().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextDirection().setValue(TextDirectionValue.HORIZONTAL);
        styleSheet.getTextBlock().getTextBkgndTrans().setValue(0);

        Para para = new Para();
        para.getBullet().setValue(BulletValue.NONE);
        para.getBullet().getUfe().setF(BinConst.INH);
        para.getBulletFont().setValue(0);
        para.getBulletFont().getUfe().setF(BinConst.INH);
        para.getBulletFontSize().setValue(-1);
        para.getBulletFontSize().getUfe().setF(BinConst.INH);
        para.getIndFirst().setValue(0);
        para.getIndFirst().getUfe().setF(BinConst.INH);
        para.getIndLeft().setValue(0);
        para.getIndLeft().getUfe().setF(BinConst.INH);
        para.getIndRight().setValue(0);
        para.getIndRight().getUfe().setF(BinConst.INH);
        para.getSpLine().setValue(-1.2);
        para.getSpLine().getUfe().setF(BinConst.INH);
        para.getHorzAlign().setValue(HorzAlignValue.LEFT_ALIGN);
        para.getLocalizeBulletFont().setValue(LocalizeFontValue.LOCALIZE_FONT_ONLY_ARIAL_SYMBOL);
        para.getSpAfter().setValue(0);
        para.getSpAfter().getUfe().setF(BinConst.INH);
        para.getSpBefore().setValue(0);
        para.getSpBefore().getUfe().setF(BinConst.INH);
        para.getTextPosAfterBullet().setValue(0);
        para.getTextPosAfterBullet().getUfe().setF(BinConst.INH);
        para.setIX(styleSheet.getParas().add(para));

        styleSheet.setID(diagram.getStyleSheets().add(styleSheet));
    }

    private static void addNoneStyleSheet(Diagram diagram) {
        StyleSheet styleSheet = new StyleSheet(diagram.getStyleSheets().getNode());
        styleSheet.setName("None");
        styleSheet.setNameU("None");
        styleSheet.getStyleProp().getEnableFillProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableLineProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableTextProps().setValue(BOOL.TRUE);

        styleSheet.getFill().getFillForegnd().setValue("1");
        styleSheet.getFill().getFillForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgnd().setValue("0");
        styleSheet.getFill().getFillBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillPattern().setValue(0);
        styleSheet.getFill().getShdwForegnd().setValue("0");
        styleSheet.getFill().getShdwForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgnd().setValue("1");
        styleSheet.getFill().getShdwBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwPattern().setValue(0);
        styleSheet.getFill().getShdwPattern().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillForegndTrans().setValue(0);
        styleSheet.getFill().getFillForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgndTrans().setValue(0);
        styleSheet.getFill().getFillBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwForegndTrans().setValue(0);
        styleSheet.getFill().getShdwForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgndTrans().setValue(1);
        styleSheet.getFill().getShdwBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwType().setValue(ShapeShdwTypeValue.USE_PAGE);
        styleSheet.getFill().getShapeShdwType().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetX().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetX().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetY().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetY().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwObliqueAngle().setValue(0);
        styleSheet.getFill().getShapeShdwObliqueAngle().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwScaleFactor().setValue(0);
        styleSheet.getFill().getShapeShdwScaleFactor().getUfe().setF(BinConst.INH);

        styleSheet.getLine().getLineWeight().setValue(0.01);
        styleSheet.getLine().getLineWeight().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineColor().setValue("0");
        styleSheet.getLine().getLineColor().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLinePattern().setValue(0);
        styleSheet.getLine().getRounding().setValue(0);
        styleSheet.getLine().getRounding().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getEndArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrow().setValue(0);
        styleSheet.getLine().getBeginArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrow().setValue(0);
        styleSheet.getLine().getEndArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineCap().setValue(0);
        styleSheet.getLine().getLineCap().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getBeginArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineColorTrans().setValue(0);
        styleSheet.getLine().getLineColorTrans().getUfe().setF(BinConst.INH);

        styleSheet.setID(diagram.getStyleSheets().add(styleSheet));
    }

    private static void addNormalStyleSheet(Diagram diagram) {
        StyleSheet styleSheet = new StyleSheet(diagram.getStyleSheets().getNode());
        styleSheet.setName("Normal");
        styleSheet.setNameU("Normal");
        styleSheet.getStyleProp().getEnableFillProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableLineProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableTextProps().setValue(BOOL.TRUE);

        styleSheet.getTextBlock().getLeftMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getLeftMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getRightMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getRightMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getTopMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getTopMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getBottomMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getBottomMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getVerticalAlign().setValue(VerticalAlignValue.MIDDLE);
        styleSheet.getTextBlock().getVerticalAlign().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextBkgnd().setValue("0");
        styleSheet.getTextBlock().getTextBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getDefaultTabStop().setValue(0.590551181102362);
        styleSheet.getTextBlock().getDefaultTabStop().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextDirection().setValue(TextDirectionValue.HORIZONTAL);
        styleSheet.getTextBlock().getTextDirection().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextBkgndTrans().setValue(0);
        styleSheet.getTextBlock().getTextBkgndTrans().getUfe().setF(BinConst.INH);

        styleSheet.setID(diagram.getStyleSheets().add(styleSheet));
    }

    private static void addGuideStyleSheet(Diagram diagram) {
        StyleSheet styleSheet = new StyleSheet(diagram.getStyleSheets().getNode());
        styleSheet.setName("Guide");
        styleSheet.setNameU("Guide");
        styleSheet.getStyleProp().getEnableFillProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableLineProps().setValue(BOOL.TRUE);
        styleSheet.getStyleProp().getEnableTextProps().setValue(BOOL.TRUE);

        styleSheet.getLine().getLineWeight().setValue(0);
        styleSheet.getLine().getLineWeight().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getLine().getLineColor().setValue("#7f7f7f");
        styleSheet.getLine().getLinePattern().setValue(LinePatternValue.SHORT_DASH_DOUBLE_DOT);
        styleSheet.getLine().getRounding().setValue(0);
        styleSheet.getLine().getRounding().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getEndArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrow().setValue(0);
        styleSheet.getLine().getBeginArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getEndArrow().setValue(0);
        styleSheet.getLine().getEndArrow().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineCap().setValue(0);
        styleSheet.getLine().getLineCap().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getBeginArrowSize().setValue(ArrowSizeValue.MEDIUM);
        styleSheet.getLine().getBeginArrowSize().getUfe().setF(BinConst.INH);
        styleSheet.getLine().getLineColorTrans().setValue(0);
        styleSheet.getLine().getLineColorTrans().getUfe().setF(BinConst.INH);

        styleSheet.getFill().getFillForegnd().setValue("1");
        styleSheet.getFill().getFillForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgnd().setValue("0");
        styleSheet.getFill().getFillBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillPattern().setValue(0);
        styleSheet.getFill().getShdwForegnd().setValue("0");
        styleSheet.getFill().getShdwForegnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgnd().setValue("1");
        styleSheet.getFill().getShdwBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwPattern().setValue(0);
        styleSheet.getFill().getShdwPattern().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillForegndTrans().setValue(0);
        styleSheet.getFill().getFillForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getFillBkgndTrans().setValue(0);
        styleSheet.getFill().getFillBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwForegndTrans().setValue(0);
        styleSheet.getFill().getShdwForegndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShdwBkgndTrans().setValue(1);
        styleSheet.getFill().getShdwBkgndTrans().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwType().setValue(ShapeShdwTypeValue.USE_PAGE);
        styleSheet.getFill().getShapeShdwType().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetX().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetX().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwOffsetY().setValue(0);
        styleSheet.getFill().getShapeShdwOffsetY().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwObliqueAngle().setValue(0);
        styleSheet.getFill().getShapeShdwObliqueAngle().getUfe().setF(BinConst.INH);
        styleSheet.getFill().getShapeShdwScaleFactor().setValue(0);
        styleSheet.getFill().getShapeShdwScaleFactor().getUfe().setF(BinConst.INH);

        styleSheet.getLayout().getConFixedCode().setValue(ConFixedCodeValue.REROUTE_FREELY);
        styleSheet.getLayout().getConFixedCode().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getConLineJumpCode().setValue(ConLineJumpCodeValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpCode().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getConLineJumpDirX().setValue(ConLineJumpDirXValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpDirX().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getConLineJumpDirY().setValue(ConLineJumpDirYValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpDirY().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getConLineJumpStyle().setValue(ConLineJumpStyleValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineJumpStyle().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getConLineRouteExt().setValue(ConLineRouteExtValue.PAGE_DEFAULT);
        styleSheet.getLayout().getConLineRouteExt().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getDisplayLevel().setValue(0);
        styleSheet.getLayout().getDisplayLevel().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getShapeFixedCode().setValue(0);
        styleSheet.getLayout().getShapeFixedCode().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getShapePermeablePlace().setValue(BOOL.TRUE);
        styleSheet.getLayout().getShapePermeableX().setValue(BOOL.TRUE);
        styleSheet.getLayout().getShapePermeableY().setValue(BOOL.TRUE);
        styleSheet.getLayout().getShapePlaceFlip().setValue(ShapePlaceFlipValue.USE_PAGE_DEFAULT);
        styleSheet.getLayout().getShapePlaceFlip().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getShapePlaceStyle().setValue(ShapePlaceStyleValue.PLACE_DEFAULT);
        styleSheet.getLayout().getShapePlaceStyle().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getShapePlowCode().setValue(ShapePlowCodeValue.USE_PAGE_DEFAULT);
        styleSheet.getLayout().getShapePlowCode().getUfe().setF(BinConst.INH);
        styleSheet.getLayout().getShapeRouteStyle().setValue(ShapeRouteStyleValue.PAGE_DEFAULT);
        styleSheet.getLayout().getShapeRouteStyle().getUfe().setF(BinConst.INH);

        styleSheet.getMisc().getBegTrigger().setValue(0);
        styleSheet.getMisc().getBegTrigger().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getMisc().getCalendar().setValue(CalendarValue.WESTERN);
        styleSheet.getMisc().getCalendar().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getDropOnPageScale().setValue(1);
        styleSheet.getMisc().getDropOnPageScale().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getDynFeedback().setValue(DynFeedbackValue.REMAIN_STRAIGHT);
        styleSheet.getMisc().getDynFeedback().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getEndTrigger().setValue(0);
        styleSheet.getMisc().getEndTrigger().getUfe().setF(BinConst.NO_FORMULA);
        styleSheet.getMisc().getGlueType().setValue(GlueTypeValue.ALLOW_DYNAMIC_GLUE_FOR_DYNAMIC_CONNECTOR);
        styleSheet.getMisc().getGlueType().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getLangID().setValue(1033);
        styleSheet.getMisc().getLangID().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getNonPrinting().setValue(BOOL.TRUE);
        styleSheet.getMisc().getObjType().setValue(ObjTypeValue.DRAWING_CONTEXT);
        styleSheet.getMisc().getObjType().getUfe().setF(BinConst.INH);
        styleSheet.getMisc().getWalkPreference().setValue(WalkPreferenceValue.SIDE_TO_SIDE_CONNECTIONS);
        styleSheet.getMisc().getWalkPreference().getUfe().setF(BinConst.INH);

        styleSheet.getTextBlock().getLeftMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getLeftMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getLeftMargin().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getRightMargin().setValue(0.055555555555555552);
        styleSheet.getTextBlock().getRightMargin().getUfe().setUnit(MeasureConst.PT);
        styleSheet.getTextBlock().getRightMargin().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTopMargin().setValue(0);
        styleSheet.getTextBlock().getBottomMargin().setValue(0);
        styleSheet.getTextBlock().getVerticalAlign().setValue(VerticalAlignValue.BOTTOM);
        styleSheet.getTextBlock().getVerticalAlign().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextBkgnd().setValue("0");
        styleSheet.getTextBlock().getTextBkgnd().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getDefaultTabStop().setValue(0.5905511811023622);
        styleSheet.getTextBlock().getDefaultTabStop().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextDirection().setValue(0);
        styleSheet.getTextBlock().getTextDirection().getUfe().setF(BinConst.INH);
        styleSheet.getTextBlock().getTextBkgndTrans().setValue(0);
        styleSheet.getTextBlock().getTextBkgndTrans().getUfe().setF(BinConst.INH);

        Char currentChar = new Char();
        currentChar.getAsianFont().setValue(0);
        currentChar.getAsianFont().getUfe().setF(BinConst.INH);
        currentChar.getCase().setValue(CaseValue.NORMAL_CASE);
        currentChar.getCase().getUfe().setF(BinConst.INH);
        currentChar.getFont().setValue(3);
        currentChar.getFont().getUfe().setF(BinConst.INH);
        currentChar.getColor().setValue("#0000ff");
        currentChar.getColorTrans().setValue(0);
        currentChar.getColorTrans().getUfe().setF(BinConst.INH);
        currentChar.getComplexScriptFont().setValue(0);
        currentChar.getComplexScriptFont().getUfe().setF(BinConst.INH);
        currentChar.getComplexScriptSize().setValue(-1);
        currentChar.getComplexScriptSize().getUfe().setF(BinConst.INH);
        currentChar.getLetterspace().setValue(0);
        currentChar.getLetterspace().getUfe().setF(BinConst.INH);
        currentChar.getStyle().setValue(0);
        currentChar.getStyle().getUfe().setF(BinConst.INH);
        currentChar.getFontScale().setValue(1);
        currentChar.getFontScale().getUfe().setF(BinConst.INH);
        currentChar.getSize().setValue(0.125);
        currentChar.getLangID().setValue(1033);
        currentChar.getLangID().getUfe().setF(BinConst.INH);
        currentChar.setIX(styleSheet.getChars().add(currentChar));

        styleSheet.setID(diagram.getStyleSheets().add(styleSheet));
    }

    private static void setFillLineTextStyleSheet(Diagram diagram) {
        diagram.getStyleSheets().get(1).setFillStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(1).setTextStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(1).setLineStyle(diagram.getStyleSheets().get(3));

        diagram.getStyleSheets().get(2).setFillStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(2).setLineStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(2).setTextStyle(diagram.getStyleSheets().get(3));

        diagram.getStyleSheets().get(3).setFillStyle(diagram.getStyleSheets().get(0));
        diagram.getStyleSheets().get(3).setLineStyle(diagram.getStyleSheets().get(0));
        diagram.getStyleSheets().get(3).setTextStyle(diagram.getStyleSheets().get(0));

        diagram.getStyleSheets().get(4).setFillStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(4).setLineStyle(diagram.getStyleSheets().get(3));
        diagram.getStyleSheets().get(4).setTextStyle(diagram.getStyleSheets().get(3));
    }

    static void setColors(ColorEntryCollection colors) {
        String[] stringColors = new String[]{
                "#000000",
                "#FFFFFF",
                "#FF0000",
                "#00FF00",
                "#0000FF",
                "#FFFF00",
                "#FF00FF",
                "#00FFFF",
                "#800000",
                "#008000",
                "#000080",
                "#808000",
                "#800080",
                "#008080",
                "#C0C0C0",
                "#E6E6E6",
                "#CDCDCD",
                "#B3B3B3",
                "#9A9A9A",
                "#808080",
                "#666666",
                "#4D4D4D",
                "#333333",
                "#1A1A1A",
                "#7F7F7F",
        };
        for (String itemStringColor : stringColors) {
            ColorEntry color = new ColorEntry(colors.getNode());
            color.setColor(ColorTranslator.fromHtml(itemStringColor));
            color.setIX(colors.add(color));
        }
    }

    static void setFonts(Diagram diagram) {
        String[] fontNames = new String[]{
                "Arial Unicode MS",
                "Symbol",
                "Wingdings",
                "Arial",
                "SimSun",
                "PMingLiU",
                "MS PGothic",
                "Dotum",
                "Sylfaen",
                "Estrangelo Edessa",
                "Vrinda",
                "Shruti",
                "Mangal",
                "Tunga",
                "Sendnya",
                "Raavi",
                "Dhenu",
                "Latha",
                "Gautami",
                "Cordia New",
                "MS Farsi",
                "Gulim",
                "Times New Roman",
        };
        for (String fontName : fontNames) {
            Font font = new Font(diagram.getFonts().getNode());
            font.setName(fontName);
            font.setID(diagram.getFonts().add(font));
        }
    }

    static void createOnePage(Diagram diagram) {
        Page page = new Page(diagram.getPages().getNode());
        page.setID(diagram.getPages().add(page));
        page.setNameU("Page" + "-" + page.getID());
        page.setName(page.getNameU());
        page.getPageSheet().getPageProps().getPageWidth().setValue(8.26771653543307);
        page.getPageSheet().getPageProps().getPageHeight().setValue(11.69291338582677);
        page.getPageSheet().getPrintProps().getPaperKind().setValue(9);
        page.getPageSheet().getPrintProps().getPaperSource().setValue(7);
        page.getPageSheet().getPrintProps().getPrintGrid().setValue(BOOL.FALSE);
        page.getPageSheet().getPrintProps().getPrintPageOrientation().setValue(PrintPageOrientationValue.PORTRAIT);
    }

    static void fillPageDefaultValue(Page page) {
        page.getPageSheet().getPageProps().getPageWidth().setValue(8.26771653543307);
        page.getPageSheet().getPageProps().getPageHeight().setValue(11.69291338582677);
        page.getPageSheet().getPageProps().getDrawingScale().setValue(0.03937007874015748);
        page.getPageSheet().getPageProps().getPageScale().setValue(0.03937007874015748);
    }
}
