package org.aspose.diagram;

import java.io.InputStream;
import java.io.IOException;

/**
 */
final class OpenXMLUtil {

    // Flags
    static boolean uSE_ssmlMain2006_Flag = true;
    static boolean pROC_Chart_Flag = true;

    // Constants
    static final String MARKUP_COMPATIBILITY_2006 = "http://schemas.openxmlformats.org/markup-compatibility/2006";
    static final String CHART20070802 = "http://schemas.microsoft.com/office/drawing/2007/8/2/chart";

    static String nS_ssmlMain_2006 = "http://schemas.openxmlformats.org/spreadsheetml/2006/main";
    static String nS_ssmlMain_200605 = "http://schemas.openxmlformats.org/spreadsheetml/2006/5/main";
    static String nS_r = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
    static String nS_ssmlMain_200909 = "http://schemas.microsoft.com/office/spreadsheetml/2009/9/main";

    static final String REL_TYPE_OFFICE_DOCUMENT = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument";
    static final String REL_TYPE_SST = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/sharedStrings";
    static final String REL_TYPE_STYLE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles";
    static final String REL_TYPE_WORKSHEET = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet";
    static final String REL_TYPE_CHARTSHEET = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/chartsheet";
    static final String REL_TYPE_THEME = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/theme";
    static final String REL_TYPE_VBA_PROJECT = "http://schemas.microsoft.com/office/2006/relationships/vbaProject";
    static final String REL_TYPE_VBA_PROJECT_SIGNATURE = "http://schemas.microsoft.com/office/2006/relationships/vbaProjectSignature";
    static final String REL_TYPE_VBA_PROJECT_SIGNATURE_AGILE = "http://schemas.microsoft.com/office/2014/relationships/vbaProjectSignatureAgile";
    static final String REL_TYPE_HREF = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/hyperlink";
    static final String REL_TYPE_IMAGE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
    static final String REL_TYPE_DRAWING = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/drawing";
    static final String REL_TYPE_VML_DRAWING = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing";
    static final String REL_TYPE_CHART = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/chart";
    static final String REL_TYPE_COMMENTS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/comments";
    static final String REL_TYPE_PIVOT_CACHE_DEF = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/pivotCacheDefinition";
    static final String REL_TYPE_PIVOT_TABLE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/pivotTable";
    static final String REL_TYPE_PRINTER_SETTINGS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/printerSettings";
    static final String REL_TYPE_PIVOT_CACHE_RECORDS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/pivotCacheRecords";
    static final String REL_TYPE_EXTERNAL_LINK = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/externalLink";
    static final String REL_TYPE_EXTERNAL_LINK_PATH = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/externalLinkPath";
    static final String REL_TYPE_OLE_OBJECT = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/oleObject";
    static final String REL_TYPE_CONTROL = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/control";
    static final String REL_TYPE_CONTROL_BINARY = "http://schemas.microsoft.com/office/2006/relationships/activeXControlBinary";
    static final String REL_TYPE_CHART_USER_SHAPES = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/chartUserShapes";
    static final String REL_TYPE_TABLE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/table";
    static final String REL_TYPE_CONNECTIONS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/connections";
    static final String REL_TYPE_PACKAGE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/package";
    static final String REL_TYPE_UI_USER_CUSTOM = "http://schemas.microsoft.com/office/2006/relationships/ui/userCustomization";
    static final String REL_TYPE_CUSTOM_PROPERTY = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/customProperty";
    static final String REL_TYPE_CUSTOM_XML = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXml";
    static final String REL_TYPE_USERNAMES = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/usernames";
    static final String REL_TYPE_CUSTOM_XML_PROPS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/customXmlProps";
    static final String REL_TYPE_REVISION_HEADERS = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/revisionHeaders";
    static final String REL_TYPE_REVISION_LOG = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/revisionLog";
    static final String REL_TYPE_SLICER_CACHE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slicerCache";
    static final String REL_TYPE_SLICER_CACHE_MS = "http://schemas.microsoft.com/office/2007/relationships/slicerCache";
    static final String REL_TYPE_SLICER = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slicer";
    static final String REL_TYPE_CTRL_PROP = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/ctrlProp";
    static final String REL_TYPE_SLICER_MS = "http://schemas.microsoft.com/office/2007/relationships/slicer";
    static final String REL_TYPE_DIGITAL_SIGNATURE_ORIGIN = "http://schemas.openxmlformats.org/package/2006/relationships/digital-signature/origin";
    static final String REL_TYPE_ATTACHED_TOOLBARS = "http://schemas.microsoft.com/office/2006/relationships/attachedToolbars";
    static final String REL_TYPE_UI_EXTENSIBILITY = "http://schemas.microsoft.com/office/2006/relationships/ui/extensibility";
    static final String REL_TYPE_QUERY_TABLE = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/queryTable";
    static final String REL_TYPE_XML_MAP = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/xmlMaps";
    static final String REL_TYPE_CUSTOM_DATA_PROPS = "http://schemas.microsoft.com/office/2007/relationships/customDataProps";
    static final String REL_TYPE_DIAGRAM = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
    static final String REL_TYPE_TABLE_SINGLE_DIAGRAM = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/tableSingleDiagram";
    static final String REL_TYPE_TIMELINE = "http://schemas.microsoft.com/office/2011/relationships/timeline";
    static final String REL_TYPE_TIMELINE_CACHE = "http://schemas.microsoft.com/office/2011/relationships/timelineCache";
    static final String REL_TYPE_DRAWING2010_MAIN = "http://schemas.microsoft.com/office/drawing/2010/main";
    static final String REL_TYPE_DRAWING2010_SLICER = "http://schemas.microsoft.com/office/drawing/2010/slicer";

    static final String CONTENT_TYPE_RELATIONSHIPS = "application/vnd.openxmlformats-package.relationships+xml";
    static final String CONTENT_TYPE_XML = "application/xml";
    static final String CONTENT_TYPE_PRINTER_SETTINGS = "application/vnd.openxmlformats-officedocument.spreadsheetml.printerSettings";
    static final String CONTENT_TYPE_THEME = "application/vnd.openxmlformats-officedocument.theme+xml";
    static final String CONTENT_TYPE_STYLES = "application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml";
    static final String CONTENT_TYPE_WORKBOOK_MACRO_ENABLED = "application/vnd.ms-excel.sheet.macroEnabled.main+xml";
    static final String CONTENT_TYPE_WORKBOOK_MACRO_ENABLED_TEMPLATE = "application/vnd.ms-excel.template.macroEnabled.main+xml";
    static final String CONTENT_TYPE_WORKBOOK_ADDIN_MACRO_ENABLED = "application/vnd.ms-excel.addin.macroEnabled.main+xml";
    static final String CONTENT_TYPE_VBA_PROJECT = "application/vnd.ms-office.vbaProject";
    static final String CONTENT_TYPE_VBA_PROJECT_SIGNATURE_AGILE = "application/vnd.ms-office.vbaProjectSignatureAgile";
    static final String CONTENT_TYPE_WORKBOOK = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml";
    static final String CONTENT_TYPE_WORKBOOK_TEMPLATE = "application/vnd.openxmlformats-officedocument.spreadsheetml.template.main+xml";
    static final String CONTENT_TYPE_APP_PROPS = "application/vnd.openxmlformats-officedocument.extended-properties+xml";
    static final String CONTENT_TYPE_WORKSHEET = "application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml";
    static final String CONTENT_TYPE_CHARTSHEET = "application/vnd.openxmlformats-officedocument.spreadsheetml.chartsheet+xml";
    static final String CONTENT_TYPE_COMMENTS = "application/vnd.openxmlformats-officedocument.spreadsheetml.comments+xml";
    static final String CONTENT_TYPE_VML = "application/vnd.openxmlformats-officedocument.vmlDrawing";
    static final String CONTENT_TYPE_DRAWING = "application/vnd.openxmlformats-officedocument.drawing+xml";
    static final String CONTENT_TYPE_DRAWING_CHART = "application/vnd.openxmlformats-officedocument.drawingml.chart+xml";
    static final String CONTENT_TYPE_DRAWING_CHART_STYLE = "application/vnd.ms-office.chartstyle+xml";
    static final String CONTENT_TYPE_DRAWING_CHART_COLORS = "application/vnd.ms-office.chartcolorstyle+xml";
    static final String CONTENT_TYPE_SST = "application/vnd.openxmlformats-officedocument.spreadsheetml.sharedStrings+xml";
    static final String CONTENT_TYPE_CORE_PROPS = "application/vnd.openxmlformats-package.core-properties+xml";
    static final String CONTENT_TYPE_CUST_PROPS = "application/vnd.openxmlformats-officedocument.custom-properties+xml";
    static final String CONTENT_TYPE_PIVOT_CACHE_RECORDS = "application/vnd.openxmlformats-officedocument.spreadsheetml.pivotCacheRecords+xml";
    static final String CONTENT_TYPE_PIVOT_CACHE_DEF = "application/vnd.openxmlformats-officedocument.spreadsheetml.pivotCacheDefinition+xml";
    static final String CONTENT_TYPE_PIVOT_TABLE = "application/vnd.openxmlformats-officedocument.spreadsheetml.pivotTable+xml";
    static final String CONTENT_TYPE_DOCM = "application/vnd.ms-word.document.macroEnabled.main+xml";
    static final String CONTENT_TYPE_DOCX = "application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml";
    static final String CONTENT_TYPE_PIVOT_CACHE_DEF_XLSB = "application/vnd.ms-excel.pivotCacheDefinition";
    static final String CONTENT_TYPE_PIVOT_CACHE_RECORDS_XLSB = "application/vnd.ms-excel.pivotCacheRecords";
    static final String CONTENT_TYPE_PIVOT_TABLE_XLSB = "application/vnd.ms-excel.pivotTable";
    static final String CONTENT_TYPE_ACTIVE_X_XML = "application/vnd.ms-office.activeX+xml";
    static final String CONTENT_TYPE_ACTIVE_X_BIN = "application/vnd.ms-office.activeX";
    static final String CONTENT_TYPE_EXTERNAL_LINK = "application/vnd.openxmlformats-officedocument.spreadsheetml.externalLink+xml";
    static final String CONTENT_TYPE_EXTERNAL_LINK_BIN = "application/vnd.ms-excel.externalLink";
    static final String CONTENT_TYPE_OLE_OBJECT = "application/vnd.openxmlformats-officedocument.oleObject";
    static final String CONTENT_TYPE_CHARTSHAPES = "application/vnd.openxmlformats-officedocument.drawingml.chartshapes+xml";
    static final String CONTENT_TYPE_TABLE = "application/vnd.openxmlformats-officedocument.spreadsheetml.table+xml";
    static final String CONTENT_TYPE_TABLE_BIN = "application/vnd.ms-excel.table";
    static final String CONTENT_TYPE_CONNECTIONS = "application/vnd.openxmlformats-officedocument.spreadsheetml.connections+xml";
    static final String CONTENT_TYPE_CONNECTIONS_BIN = "application/vnd.ms-excel.connections";
    static final String CONTENT_TYPE_QUERY_TABLE = "application/vnd.openxmlformats-officedocument.spreadsheetml.queryTable+xml";
    static final String CONTENT_TYPE_QUERY_TABLE_BIN = "application/vnd.ms-excel.queryTable";
    static final String CONTENT_TYPE_VBA_PROJECT_SIGNATURE = "application/vnd.ms-office.vbaProjectSignature";
    static final String CONTENT_TYPE_DIAGRAM_DRAWING = "application/vnd.ms-office.drawingml.diagramDrawing+xml";
    static final String CONTENT_TYPE_DIAGRAM_LAYOUT = "application/vnd.openxmlformats-officedocument.drawingml.diagramLayout+xml";
    static final String CONTENT_TYPE_DIAGRAM_STYLE = "application/vnd.openxmlformats-officedocument.drawingml.diagramStyle+xml";
    static final String CONTENT_TYPE_DIAGRAM_DATA = "application/vnd.openxmlformats-officedocument.drawingml.diagramData+xml";
    static final String CONTENT_TYPE_DIAGRAM_COLORS = "application/vnd.openxmlformats-officedocument.drawingml.diagramColors+xml";
    static final String CONTENT_TYPE_SPREADSHEETML_CUST_PROPS = "application/vnd.openxmlformats-officedocument.spreadsheetml.customProperty";
    static final String CONTENT_TYPE_CUSTOM_XML_PROPS = "application/vnd.openxmlformats-officedocument.customXmlProperties+xml";
    static final String CONTENT_TYPE_REVISION_LOG = "application/vnd.openxmlformats-officedocument.spreadsheetml.revisionLog+xml";
    static final String CONTENT_TYPE_REVISION_LOG_BIN = "application/vnd.ms-excel.revisionLog";
    static final String CONTENT_TYPE_USER_NAMES = "application/vnd.openxmlformats-officedocument.spreadsheetml.userNames+xml";
    static final String CONTENT_TYPE_USER_NAMES_BIN = "application/vnd.ms-excel.userNames";
    static final String CONTENT_TYPE_REVISION_HEADERS = "application/vnd.openxmlformats-officedocument.spreadsheetml.revisionHeaders+xml";
    static final String CONTENT_TYPE_REVISION_HEADERS_BIN = "application/vnd.ms-excel.revisionHeaders";
    static final String CONTENT_TYPE_SLICER_CACHE_MS = "application/vnd.ms-excel.slicerCache+xml";
    static final String CONTENT_TYPE_SLICER_MS = "application/vnd.ms-excel.slicer+xml";
    static final String CONTENT_TYPE_SLICER_CACHE_XLSB = "application/vnd.ms-excel.slicerCache";
    static final String CONTENT_TYPE_SLICER_XLSB = "application/vnd.ms-excel.slicer";
    static final String CONTENT_TYPE_TIMELINE_CACHE = "application/vnd.ms-excel.timelineCache+xml";
    static final String CONTENT_TYPE_TIMELINE = "application/vnd.ms-excel.timeline+xml";
    static final String CONTENT_TYPE_CTRL_PROP = "application/vnd.ms-excel.controlproperties+xml";
    static final String CONTENT_TYPE_SLICER_CACHE = "application/vnd.openxmlformats-officedocument.spreadsheetml.slicerCache+xml";
    static final String CONTENT_TYPE_SLICER = "application/vnd.openxmlformats-officedocument.spreadsheetml.slicer+xml";
    static final String CONTENT_TYPE_PACKAGE_DIGITAL_SIGNATURE_ORIGIN = "application/vnd.openxmlformats-package.digital-signature-origin";
    static final String CONTENT_TYPE_PACKAGE_DIGITAL_SIGNATURE_XMLSIGNATURE = "application/vnd.openxmlformats-package.digital-signature-xmlsignature+xml";
    static final String CONTENT_TYPE_ATTACHED_TOOLBARS = "application/vnd.ms-excel.attachedToolbars";
    static final String CONTENT_TYPE_INK = "application/inkml+xml";
    static final String CONTENT_TYPE_CUSTOM_DATA_PROPS = "application/vnd.ms-excel.customDataProperties+xml";
    static final String CONTENT_TYPE_TABLE_SINGLE_DIAGRAM = "application/vnd.openxmlformats-officedocument.spreadsheetml.tableSingleDiagram+xml";

    static final String URI = "{B025F937-C7B1-47D3-B67F-A62EFF666E3E}";
    static final String XMLNS_X14 = "http://schemas.microsoft.com/office/spreadsheetml/2009/9/main";
    static final String XMLNS = "http://schemas.microsoft.com/office/excel/2006/main";

    private OpenXMLUtil() {
    }


    static String encodeString(String s) {
        return s;
    }

    

    static int getStringEndNumber(String s) {
        if (s == null || s.length() == 0) {
            return -1;
        }
        int rt = -1;
        try {
            boolean hasNum = false;
            StringBuilder buf = new StringBuilder(s.length());
            for (int i = s.length() - 1; i >= 0; i--) {
                char c = s.charAt(i);
                if (c >= '0' && c <= '9') {
                    hasNum = true;
                    buf.insert(0, c);
                } else {
                    break;
                }
            }
            if (hasNum) {
                rt = PalFormatter.parseInt(buf.toString());
            }
        } catch (Exception ignored) {
        }
        return rt;
    }

    static String getImgFilename(String fn, int index, ImageFormat format) {
        return urlSwap(fn) + index + getFileSuffix(format);
    }

    static String getImgFilename(String fn, int index, byte[] data) {
        String type = ImageUtil.imageTypeToString(ImageUtil.getImageType(data));
        if (type.length() == 0) {
            return "";
        }
        return fn + index + "." + (data == null ? "bmp" : ImageUtil.imageTypeToString(ImageUtil.getImageType(data)));
    }

    static String urlSwap(String s) {
        return s.replace("%", "_")
                .replace("+", "_")
                .replace(" ", "_")
                .replace("?", "_")
                .replace("/", "_")
                .replace("#", "_")
                .replace("&", "_")
                .replace("=", "_");
    }

    static String getFileSuffix(ImageFormat type) {
        if (type.equals(ImageFormat.Jpeg))
            return ".jpeg";
        else if (type.equals(ImageFormat.Png))
            return ".png";
        else if (type.equals(ImageFormat.Emf))
            return ".emf";
        else if (type.equals(ImageFormat.Wmf))
            return ".wmf";
        else if (type.equals(ImageFormat.Bmp))
            return ".bmp";
        else if (type.equals(ImageFormat.Gif))
            return ".gif";
        else
            return null;
    }

    
}
