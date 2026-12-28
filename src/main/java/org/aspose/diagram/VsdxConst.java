package org.aspose.diagram;

class VsdxConst {
    static final String THEMED = "Themed";
    static final String THEMEVAL = "THEMEVAL()";
    static final String COMMENT_ENTRY = "CommentEntry";
    static final String CELL = "Cell";
    static final String N = "N";
    static final String LOCAL_NAME = "LocalName";
    static final String T = "T";
    static final String ROW = "Row";
    static final String SECTION = "Section";
    static final String V = "V";
    static final String U = "U";
    static final String E = "E";

    static final String DOC_CORE_PROPERTIES = "coreProperties";
    static final String DOC_PROPERTIES = "Properties";

    static final String REL = "Rel";
    static final String REL_ID = "r:id";

    static final String STRING_TRUE = "true";
    static final String STRING_FALSE = "false";

    static final String VBA_PROJECT = "http://schemas.microsoft.com/office/2006/relationships/vbaProject";
    static final String VALIDATION = "http://schemas.microsoft.com/visio/2010/relationships/validation";
    static final String DATA_CONNECTIONS = "http://schemas.microsoft.com/visio/2010/relationships/connections";
    static final String DATA_RECORD_SETS = "http://schemas.microsoft.com/visio/2010/relationships/recordsets";

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------

    static class OpcPartName {
        static final String VISIO_DOCUMENT = "/visio/document.xml";
        static final String DOC_PROPERTIES = "/docProps/app.xml";
        static final String DOC_CORE_PROPERTIES = "/docProps/core.xml";
        static final String DOC_CUSTOM_PROPERTIES = "/docProps/custom.xml";
        static final String MASTERS = "/visio/masters/masters.xml";
        static final String PAGES = "/visio/pages/pages.xml";
        static final String THUMBNAIL = "/docProps/thumbnail.emf";
        static final String COMMENTS = "/visio/comments.xml";
        static final String WINDOWS = "/visio/windows.xml";
        static final String SOLUTIONS = "/visio/solutions/solutions.xml";
        static final String CONNECTIONS = "/visio/data/connections.xml";
        static final String RECORDSETS = "/visio/data/recordsets.xml";
        static final String VALIDATION = "/visio/validation.xml";
        static final String CUSTOM_UI = "/visio/customUI/customUI1.xml";
        static final String VBA_PROJECT = "/visio/vbaProject.bin";
        static final String VBA_PROJECT_SIGNATURE = "/visio/vbaProjectSignature.bin";
        static final String VBA_PROJECT_SIGNATURE_AGILE = "/visio/vbaProjectSignatureAgile.bin";
    }

    static class OpcPartContentType {
        static final String THEME = "application/vnd.openxmlformats-officedocument.theme+xml";
    }

    static class Themes {
        static final String THEME = "theme";
        static final String NAME = "name";
        static final String CLR_SCHEME = "clrScheme";
        static final String VARIATION_CLR_SCHEME = "variationClrScheme";
        static final String FONT_SCHEME = "fontScheme";
        static final String EFFECT_SCHEME = "fmtScheme";
        static final String CONNECTOR_SCHEME = "fmtConnectorScheme";
        static final String EFFECT_SCHEME_EX = "fmtSchemeEx";
        static final String CONNECTOR_SCHEME_EX = "fmtConnectorSchemeEx";
        static final String THEME_SCHEME = "themeScheme";

        static final String SCHEME_ID = "schemeID";
        static final String SCHEME_GUID = "schemeGUID";
        static final String SCHEME_ENUM = "schemeEnum";

        // Colors
        static final String VAR_COLOR1 = "varColor1";
        static final String VAR_COLOR2 = "varColor2";
        static final String VAR_COLOR3 = "varColor3";
        static final String VAR_COLOR4 = "varColor4";
        static final String VAR_COLOR5 = "varColor5";
        static final String VAR_COLOR6 = "varColor6";
        static final String VAR_COLOR7 = "varColor7";

        static final String DK1 = "dk1";
        static final String LT1 = "lt1";
        static final String DK2 = "dk2";
        static final String LT2 = "lt2";
        static final String ACCENT1 = "accent1";
        static final String ACCENT2 = "accent2";
        static final String ACCENT3 = "accent3";
        static final String ACCENT4 = "accent4";
        static final String ACCENT5 = "accent5";
        static final String ACCENT6 = "accent6";
        static final String HLINK = "hlink";
        static final String FOL_HLINK = "folHlink";
        static final String BKGND = "bkgnd";

        static final String SRGB_CLR = "srgbClr";
        static final String SCRGB_CLR = "scrgbClr";
        static final String HSL_CLR = "hslClr";
        static final String SYS_CLR = "sysClr";
        static final String PRST_CLR = "prstClr";

        static final String GS_LST = "gsLst";
        static final String GS = "gs";
        static final String LIN = "lin";
        static final String FLIP = "flip";
        static final String POS = "pos";
        static final String ANG = "ang";
        static final String SCALED = "scaled";
        static final String TILE_RECT = "tileRect";
        static final String FG_CLR = "fgClr";
        static final String BG_CLR = "bgClr";
        static final String PRST_DASH = "prstDash";

        // Fonts
        static final String FONT = "font";
        static final String MAJOR_FONT = "majorFont";
        static final String MINOR_FONT = "minorFont";
        static final String SCRIPT = "script";
        static final String TYPEFACE = "typeface";

        static final String LATIN = "latin";
        static final String EA = "ea";
        static final String CS = "cs";

        // Line
        static final String LN = "ln";
        static final String W = "w";
        static final String CAP = "cap";
        static final String CMPD = "cmpd";
        static final String LINE_STYLE_LST = "lnStyleLst";

        // Fill
        static final String SOLID_FILL = "solidFill";
        static final String GRAD_FILL = "gradFill";
        static final String BLIP_FILL = "blipFill";
        static final String GRP_FILL = "grpFill";
        static final String NO_FILL = "noFill";
        static final String PATT_FILL = "pattFill";
        static final String FILL_STYLE_LST = "fillStyleLst";
        static final String BG_FILL_STYLE_LST = "bgFillStyleLst";

        // Effect
        static final String EFFECT_STYLE_LST = "effectStyleLst";
        static final String EFFECT_STYLE = "effectStyle";
        static final String EFFECT_LST = "effectLst";

        static final String OUTER_SHDW = "outerShdw";
        static final String BLUR_RAD = "blurRad";
        static final String DIST = "dist";
        static final String DIR = "dir";
        static final String ALGN = "algn";
        static final String ROT_WITH_SHAPE = "rotWithShape";
        static final String KX = "kx";
        static final String KY = "ky";
        static final String SX = "sx";
        static final String SY = "sy";
        static final String INNER_SHDW = "innerShdw";
        static final String REFLECTION = "reflection";
        static final String FADE_DIR = "fadeDir";
        static final String ST_A = "stA";
        static final String END_A = "endA";
        static final String ST_POS = "stPos";
        static final String END_POS = "endPos";

        // VariationStyleScheme
        static final String VARIATION_STYLE_SCHEME_LST = "variationStyleSchemeLst";
        static final String VARIATION_STYLE_SCHEME = "variationStyleScheme";
        static final String VAR_STYLE = "varStyle";
        static final String EMBELLISHMENT = "embellishment";
        static final String FILL_IDX = "fillIdx";
        static final String LINE_IDX = "lineIdx";
        static final String EFFECT_IDX = "effectIdx";
        static final String FONT_IDX = "fontIdx";

        static final String FILL_PROPS = "fillProps";
        static final String PATTERN = "pattern";
        static final String FILL_STYLES = "fillStyles";

        static final String FONT_STYLES_GROUP = "fontStylesGroup";
        static final String CONNECTOR_FONT_STYLES = "connectorFontStyles";
        static final String FONT_STYLES = "fontStyles";
        static final String FONT_PROPS = "fontProps";
        static final String STYLE = "style";

        static final String LINE_STYLE = "lineStyle";
        static final String LINE_EX = "lineEx";
        static final String FMT_SCHEME_LINE_STYLES = "fmtSchemeLineStyles";
        static final String FMT_CONNECTOR_SCHEME_LINE_STYLES = "fmtConnectorSchemeLineStyles";
        static final String LINE_STYLES = "lineStyles";

        static final String RNDG = "rndg";
        static final String START = "start";
        static final String START_SIZE = "startSize";
        static final String END = "end";
        static final String END_SIZE = "endSize";

        static final String SCHEME_COLOR = "schemeClr";
        static final String VAL = "val";
        static final String ALPHA = "alpha";
        static final String SAT_MOD = "satMod";
        static final String LUM_MOD = "lumMod";
        static final String SHADE = "shade";
        static final String TINT = "tint";
        static final String VARIATION_CLR_SCHEME_LST = "variationClrSchemeLst";
    }

    static class ThemeProps {
        static final String THEME_PROP = "ThemeProps";
        static final String THEME_INDEX = "ThemeIndex";
        static final String COLOR_SCHEME_INDEX = "ColorSchemeIndex";
        static final String CONNECTOR_SCHEME_INDEX = "ConnectorSchemeIndex";
        static final String EFFECT_SCHEME_INDEX = "EffectSchemeIndex";
        static final String FONT_SCHEME_INDEX = "FontSchemeIndex";

        static final String QUICK_STYLE_LINE_COLOR = "QuickStyleLineColor";
        static final String QUICK_STYLE_FILL_COLOR = "QuickStyleFillColor";
        static final String QUICK_STYLE_SHADOW_COLOR = "QuickStyleShadowColor";
        static final String QUICK_STYLE_FONT_COLOR = "QuickStyleFontColor";
        static final String QUICK_STYLE_LINE_MATRIX = "QuickStyleLineMatrix";
        static final String QUICK_STYLE_FILL_MATRIX = "QuickStyleFillMatrix";
        static final String QUICK_STYLE_EFFECTS_MATRIX = "QuickStyleEffectsMatrix";
        static final String QUICK_STYLE_FONT_MATRIX = "QuickStyleFontMatrix";
        static final String QUICK_STYLE_TYPE = "QuickStyleType";
        static final String QUICK_STYLE_VARIATION = "QuickStyleVariation";
        static final String VARIATION_COLOR_INDEX = "VariationColorIndex";
        static final String VARIATION_STYLE_INDEX = "VariationStyleIndex";

        static final String SKETCH_SEED = "SketchSeed";
        static final String SKETCH_ENABLED = "SketchEnabled";
        static final String SKETCH_AMOUNT = "SketchAmount";
        static final String SKETCH_LINE_WEIGHT = "SketchLineWeight";
        static final String SKETCH_LINE_CHANGE = "SketchLineChange";
        static final String SKETCH_FILL_CHANGE = "SketchFillChange";
    }

    static class Comments {
        static final String COMMENT = "Comments";
        static final String AUTHOR_ID = "AuthorID";
        static final String PAGE_ID = "PageID";
        static final String SHAPE_ID = "ShapeID";
        static final String DATE = "Date";
        static final String EDIT_DATE = "EditDate";
        static final String COMMENT_ID = "CommentID";
        static final String AUTO_COMMENT_TYPE = "AutoCommentType";
        static final String SHOW_COMMENT_TAGS = "ShowCommentTags";
        static final String COMMENT_LIST = "CommentList";
        static final String AUTHOR_LIST = "AuthorList";
        static final String AUTHOR_ENTRY = "AuthorEntry";
    }
}
