package org.aspose.diagram;

import java.text.SimpleDateFormat;
import java.util.TimeZone;

/**
 */
class ExpDocPropsCustom {
    private Diagram m_diagram;
    private XmlTextWriter m_writer;

    ExpDocPropsCustom(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
    }

    void write() {
        boolean hasBuildIn = false;
        m_writer.writeStartDocument(true);

        m_writer.writeStartElement("Properties");
        m_writer.writeAttributeString("xmlns", null, "http://schemas.openxmlformats.org/officeDocument/2006/custom-properties");
        m_writer.writeAttributeString("xmlns", "vt", null, "http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes");

        CustomPropCollection prptes = m_diagram.getDocumentProps().getCustomProps();

        int idx = 2;

        for (int i = 0; i < prptes.getCount(); i++) {
            CustomProp prop = prptes.get(i);

            if (prop.getName() != null && prop.getName().toUpperCase().equals("_PID_LINKBASE")) {
                continue;
            }

            if (prop.getName() != null &&
                (prop.getName().toUpperCase().equals(DocPropConst.Vsdx.ALTERNATE_NAMES.toUpperCase())
                 || prop.getName().toUpperCase().equals(DocPropConst.BUILD_NUMBER_CREATED.toUpperCase())
                 || prop.getName().toUpperCase().equals(DocPropConst.BUILD_NUMBER_EDITED.toUpperCase())
                 || prop.getName().toUpperCase().equals(DocPropConst.Vsdx.IS_METRIC.toUpperCase())
                 || prop.getName().toUpperCase().equals(DocPropConst.TIME_EDITED.toUpperCase()))) {
                hasBuildIn = true;
            }

            writeOneProperty(m_writer, prop, idx++);
        }

        if (!hasBuildIn) {
            writeBuildInProperty(m_writer, DocPropConst.Vsdx.ALTERNATE_NAMES,
                    m_diagram.getDocumentProps().getAlternateNames(), idx++);
            writeBuildInProperty(m_writer, DocPropConst.BUILD_NUMBER_CREATED,
                    MiscUtils.version(m_diagram.getDocumentProps().getBuildNumberCreated()), idx++);
            writeBuildInProperty(m_writer, DocPropConst.BUILD_NUMBER_EDITED,
                    MiscUtils.version(m_diagram.getDocumentProps().getBuildNumberEdited()), idx++);
            writeBuildInProperty(m_writer, DocPropConst.Vsdx.IS_METRIC,
                    m_diagram.getMetric(), idx++);
            writeBuildInProperty(m_writer, DocPropConst.TIME_EDITED,
                    m_diagram.getDocumentProps().getTimeEdited(), idx++);
        }

        m_writer.writeEndElement(); // end of root element
        m_writer.writeEndDocument();
        m_writer.flush();
    }

    private void writeOneProperty(XmlTextWriter writer, CustomProp prop, int idx) {
        writer.writeStartElement("property");
        writer.writeAttributeString("fmtid", "{D5CDD505-2E9C-101B-9397-08002B2CF9AE}");
        writer.writeAttributeString("pid", XMLMapperHelper.cvtToString(idx));

        boolean f = writer.isEncodeMSChar();
        writer.setEncodeMSChar(false);
        writer.writeAttributeString(null, "name", null, prop.getName(), true);
        writer.setEncodeMSChar(f);

        String valElmName = "lpwstr";
        String val = null;
        switch (prop.getPropType()) {
            case PropType.BOOL:
                valElmName = "bool";
                val = prop.getCustomValue().isValueBool() ? "true" : "false";
                break;
            case PropType.DATE:
                valElmName = "filetime";
                DateTime dt = (DateTime) prop.getCustomValue().getValueDate();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
                sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
                val = sdf.format(dt);
                break;
            case PropType.NUMBER:
                double i = prop.getCustomValue().getValueNumber();
                if (i < Integer.MAX_VALUE) {
                    valElmName = "i4";
                }
                val = MiscUtils.doubleToString(i);
                break;
            case PropType.STRING:
                val = prop.getCustomValue().getValueString();
                break;
            default:
                // No matching type; leave val null
                break;
        }

        writer.writeStartElement("vt:" + valElmName);
        writer.writeString(val);
        writer.writeEndElement();

        writer.writeEndElement();
    }


    private void writeBuildInProperty(XmlTextWriter writer, String name, Object o, int idx) {
        writer.writeStartElement("property");
        writer.writeAttributeString("fmtid", "{D5CDD505-2E9C-101B-9397-08002B2CF9AE}");
        writer.writeAttributeString("pid", XMLMapperHelper.cvtToString(idx));

        boolean f = writer.isEncodeMSChar();
        writer.setEncodeMSChar(false);
        writer.writeAttributeString(null, "name", null, name, true);
        writer.setEncodeMSChar(f);

        String valElmName = "lpwstr";
        String val = null;
        if (o instanceof String) {
            val = (String) o;
        } else if (o instanceof Integer) {
            valElmName = "bool";
            val = ((Integer) o) == BOOL.TRUE ? "true" : "false";
        } else if (o instanceof Long) {
            valElmName = "i4";
            val = MiscUtils.doubleToString((Long) o);
        } else if (o instanceof DateTime) {
            valElmName = "filetime";
            DateTime dt = (DateTime) o;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
            val = sdf.format(dt);
        }

        writer.writeStartElement("vt:" + valElmName);
        writer.writeString(val);
        writer.writeEndElement();

        writer.writeEndElement();
    }
}
