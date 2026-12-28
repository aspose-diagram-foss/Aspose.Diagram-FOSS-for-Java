package org.aspose.diagram;

import java.nio.charset.Charset;
import java.util.Date;

/**
 * This class is wrapper for working with XML.
 * It encapsulates XML libraries we use.
 * (C# internal; package-private in Java)
 */
class XMLHelperW extends XMLHelper {

    // Private fields
    private XmlTextWriter m_writer;

    // Public Constructors
    XMLHelperW(String path) {
        m_writer = new XmlTextWriter(path, new UTF8Encoding(false));
    }

    XMLHelperW(Stream stream) {
        m_writer = new XmlTextWriter(stream, new UTF8Encoding(false), false);
    }

    // Public Methods

    void writeElementStart(String element) {
        writeElementStart(element, Ns.NS2003);
    }

    void writeElementStart(String element, int ns) {
        if (ns == Ns.NS2003)
            m_writer.writeStartElement(element);
        else if (ns == Ns.NS2006)
            writeElementStart(DiagramConst.VX, element, DiagramConst.XMLNSVX);
        else
            writeElementStart(DiagramConst.V14, element, DiagramConst.XMLNSV14);
    }

    void writeElementValue(String value) {
        if (MiscUtils.emptyOrNull(value))
            return;
        m_writer.writeString(value);
    }

    void writeElementValue(int value) {
        if (value == ShareConst.INT_DEFAULT)
            return;
        m_writer.writeString(Integer.toString(value));
    }

    void writeElementValue(double value) {
        if (value == ShareConst.DOUBLE_DEFAULT)
            return;
        m_writer.writeString(MiscUtils.doubleToString(value));
    }

    void writeElementBoolValue(int value) {
        if (value == ShareConst.BOOL_DEFAULT)
            return;
        m_writer.writeString(value == BOOL.FALSE ? "0" : "1");
    }

    void writeElementValue(Date value) {
        if (value.getTime() == ShareConst.dateDefault.getTime())
            return;
        m_writer.writeString(MiscUtils.dateToIsoString(value));
    }

    void writeAttribute(String attr, String value) {
        if (MiscUtils.emptyOrNull(value))
            return;
        m_writer.writeAttributeString(attr, value);
    }

    void writeAttribute(String attr, long value) {
        if (value == ShareConst.LONG_DEFAULT)
            return;
        m_writer.writeAttributeString(attr, XMLMapperHelper.cvtToString(value));
    }

    void writeAttributeBool(String attr, int value) {
        if (value == ShareConst.BOOL_DEFAULT)
            return;
        m_writer.writeAttributeString(attr, value == BOOL.FALSE ? "0" : "1");
    }

    void writeAttribute(String attr, int value) {
        if (value == ShareConst.INT_DEFAULT)
            return;
        m_writer.writeAttributeString(attr, XMLMapperHelper.cvtToString(value));
    }

    void writeAttribute(String attr, Date value) {
        if (value.getTime() == ShareConst.dateDefault.getTime())
            return;
        m_writer.writeAttributeString(attr, MiscUtils.dateToIsoString(value));
    }

    void writeElementEnd() {
        m_writer.writeEndElement();
    }

    @Override
    public void dispose() {
        if (m_writer != null)
            m_writer.close();
    }

    void close() {
        if (m_writer != null)
            m_writer.close();
    }

    void writeElementStart(String prefix, String element, String ns) {
        m_writer.writeStartElement(prefix, element, ns);
    }
}
