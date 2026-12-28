package org.aspose.diagram;

import java.io.InputStream;
import java.util.Hashtable;
import java.util.Date;

/**
 */
class VsdxXmlHelperR extends VsdxXmlHelper {

    private XmlTextReader m_reader;
    private Hashtable m_Images;

    private VsdxXmlHelperR() {
    }

    VsdxXmlHelperR(Stream doc, boolean isGetEncoding) {
        this(doc.getInputStream(), isGetEncoding);
    }

    VsdxXmlHelperR(InputStream doc, boolean isGetEncoding) {
        m_reader = new XmlTextReader(doc);
        m_reader.setWhitespaceHandling(WhitespaceHandling.None);
        XMLHelperR.setVsdxHelper(this);
    }

    VsdxXmlHelperR(InputStream doc, Hashtable images, boolean isGetEncoding) {
        this(doc, isGetEncoding);
        m_Images = images;
    }

    /** Returns the underlying reader (used by XMLHelperR static delegation). */
    XmlTextReader getReader() {
        return m_reader;
    }


    /** Are there attributes */
    boolean getAreThereAttrs() {
        return m_reader.hasAttributes();
    }

    /** Are there elements */
    boolean getAreThereElements() {
        return m_reader.isEmptyElement();
    }

    boolean isReadWhitespace() {
        return m_reader.getWhitespaceHandling() != WhitespaceHandling.None;
    }

    void setReadWhitespace(boolean value) {
        m_reader.setWhitespaceHandling(value ? WhitespaceHandling.All : WhitespaceHandling.None);
    }



    /** Moves to the start of element elementName. */
    boolean readElement(String elementName) {
        while (m_reader.read()) {
            if (m_reader.getNodeType() == XmlNodeType.Element && m_reader.getLocalName().equals(elementName)) {
                return true;
            }
        }
        return false;
    }

    /** Read next element, optionally skipping child elements. */
    boolean readElement(NullableString elementName, boolean isSkipChild) {
        if (isSkipChild) {
            m_reader.skip(); // skip child elements and read new element
        }

        while (isSkipChild || m_reader.read()) {
            if (m_reader.getNodeType() == XmlNodeType.Element) {
                elementName.setValue(m_reader.getLocalName());
                return true;
            } else {
                isSkipChild = false;
            }
        }
        return false;
    }

    boolean readElement(NullableString elementName) {
        return readElement(elementName, false);
    }

    /**
     * Read Text or Element.
     *
     * @param isText          true - text; false = element
     * @param textOrElement   text or element name
     * @param endelement      element after which function will not read
     * @return true if a value was read
     */
    boolean readTextOrElement(NullableBool isText, NullableString textOrElement, String endelement) {
        boolean ret = false;

        if (isNeedRead(endelement)) {
            while (m_reader.read()) {
                int nodeType = m_reader.getNodeType();
                if (nodeType == XmlNodeType.Element) {
                    textOrElement.setValue(m_reader.getLocalName());
                    isText.setValue(false);
                    ret = true;
                    break;
                } else if (nodeType == XmlNodeType.Text) {
                    textOrElement.setValue(m_reader.getValue());
                    isText.setValue(true);
                    ret = true;
                    break;
                } else if (nodeType == XmlNodeType.EndElement && m_reader.getLocalName().equals(endelement)) {
                    ret = false;
                    break;
                }
            }
        }
        return ret;
    }

    /** Read next element until endelement. */
    boolean readElement(NullableString elementName, String endelement) {
        boolean ret = false;

        if (isNeedRead(endelement)) {
            while (m_reader.read()) {
                int nodeType = m_reader.getNodeType();
                if (nodeType == XmlNodeType.EndElement && m_reader.getLocalName().equals(endelement)) {
                    ret = false;
                    break;
                } else if (nodeType == XmlNodeType.Element) {
                    elementName.setValue(m_reader.getLocalName());
                    ret = true;
                    break;
                }
            }
        }
        return ret;
    }

    /** Read next element and returns different string value depending on type and name element. */
    boolean readCellElement(NullableString elementName, String endelement) {
        boolean ret = false;

        if (isNeedRead(endelement)) {
            while (m_reader.read()) {
                int nodeType = m_reader.getNodeType();
                if (nodeType == XmlNodeType.EndElement && m_reader.getLocalName().equals(endelement)) {
                    ret = false;
                    break;
                } else if ((nodeType == XmlNodeType.Element && VsdxConst.CELL.equals(m_reader.getLocalName()))
                        || (nodeType == XmlNodeType.Element && VsdxConst.SECTION.equals(m_reader.getLocalName()))) {
                    elementName.setValue(m_reader.getAttribute(VsdxConst.N));
                    ret = true;
                    break;
                } else if (nodeType == XmlNodeType.Element) {
                    // 51861
                    if ("lc:Property".equals(m_reader.getName())) {
                        elementName.setValue(m_reader.getName());
                    } else {
                        elementName.setValue(m_reader.getLocalName());
                    }
                    ret = true;
                    break;
                }
            }
        }
        return ret;
    }

    /** Read next element and returns different string value depending on type and name element. */
    boolean readSectionElement(NullableString elementName, String endelement) {
        boolean ret = false;

        if (isNeedRead(endelement)) {
            while (m_reader.read()) {
                int nodeType = m_reader.getNodeType();
                if (nodeType == XmlNodeType.EndElement && m_reader.getLocalName().equals(endelement)) {
                    ret = false;
                    break;
                } else if (nodeType == XmlNodeType.Element && VsdxConst.CELL.equals(m_reader.getLocalName())) {
                    elementName.setValue(m_reader.getAttribute(VsdxConst.N));
                    ret = true;
                    break;
                } else if (nodeType == XmlNodeType.Element && VsdxConst.ROW.equals(m_reader.getLocalName())) {
                    elementName.setValue(VsdxConst.ROW);
                    ret = true;
                    break;
                }
            }
        }
        return ret;
    }

    /** Reads value of element. */
    String readTextValue() {
        String ret = "";
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = m_reader.getValue();
            }
        }
        return ret;
    }

    /** Reads value of element as xml string. */
    String readWholeXmlValue(String endelement) {
        String ret = "";
        if (isNeedRead(endelement)) {
            m_reader.read();
            ret += m_reader.readOuterXml();
        }
        ret = ret.replace(DiagramConst.XMLNS2003_, ShareConst.EMPTY); // bug fixing: ReadOuterXml adds namespaces automatically.
        return ret;
    }

    /** Reads value of element as xml string. */
    String readXmlValue(String endelement) {
        String ret = "";
        if (isNeedRead(endelement)) {
            m_reader.read();
            while (true) {
                if (m_reader.getNodeType() == XmlNodeType.EndElement && m_reader.getLocalName().equals(endelement)) {
                    break;
                }
                ret += m_reader.readOuterXml();
            }
        }
        ret = ret.replace(DiagramConst.XMLNS2003_, ShareConst.EMPTY); // bug fixing: ReadOuterXml adds namespaces automatically.
        return ret;
    }

    /** Reads long value of element. */
    long readLongValue() {
        long ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = Long.parseLong(m_reader.getValue());
            }
        }
        return ret;
    }

    /** Reads int value of element. */
    int readIntValue() {
        int ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = Integer.parseInt(m_reader.getValue());
            }
        }
        return ret;
    }

    /** Reads DateTime value of element. */
    DateTime readDateTimeUTCValue(Date default_) {
        DateTime ret = new DateTime(default_);
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.parseUTC(m_reader.getValue());
            }
        }
        return ret;
    }

    /** Reads bool value of element. */
    int readBoolValue() {
        int ret = ShareConst.BOOL_DEFAULT;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = VsdxUtils.tryParseStringBoolValue(m_reader.getValue()) ? BOOL.TRUE : BOOL.FALSE;
            }
        }
        return ret;
    }

    /** Reads double value of element. */
    double readDoubleValue() {
        double ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = Double.parseDouble(m_reader.getValue());
            }
        }
        return ret;
    }

    /** Reads base64 value of element. */
    byte[] readBase64Value() {
        byte[] ret = null;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.base64ToByteArray(m_reader.getValue());
            }
        }
        return ret;
    }

    String readAttribute(String attribute, String default_) {
        String str = m_reader.getAttribute(attribute);
        if (VsdxUtils.isNull(str)) // no attribute // net51432
            return default_;
        else
            return str;
    }

    String readAttributeColor(String attribute, String default_) {
        String str = m_reader.getAttribute(attribute);
        if (str == null) // no attribute
            return default_;
        else
            return str;
    }

    long readAttributeLong(String attribute, long default_) {
        String str = m_reader.getAttribute(attribute);
        long ret = default_;
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0) {
            ret = Long.parseLong(str);
        }
        return ret;
    }

    short readAttributeShort(String attribute, short default_) {
        String str = m_reader.getAttribute(attribute);
        short ret = default_;
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0) {
            ret = Short.parseShort(str);
        }
        return ret;
    }

    int readAttributeInt(String attribute, int default_) {
        String str = m_reader.getAttribute(attribute);
        int ret = default_;
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0) {
            double v = MiscUtils.parseDouble(str);
            ret = (int) v;
        }
        return ret;
    }

    DateTime readAttributeDateTime(String attribute, Date default_) {
        String str = m_reader.getAttribute(attribute);
        DateTime ret = new DateTime(default_);
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0) {
            ret = MiscUtils.strToDate(str, default_);
        }
        return ret;
    }

    int readAttributeBool(String attribute, int default_) {
        String str = m_reader.getAttribute(attribute);
        int ret = default_;
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0) {
            ret = VsdxUtils.tryParseStringBoolValue(str) ? BOOL.TRUE : BOOL.FALSE;
        }
        return ret;
    }

    double readAttributeDouble(String attribute, double default_) {
        String str = m_reader.getAttribute(attribute);
        double ret = default_;
        if (!VsdxUtils.isNullOrThemed(str) && str.length() > 0 && !VsdxUtils.isInd(str)) {
            if (str.endsWith("PT")) {
                str = str.substring(0, str.length() - 2);
            }
            ret = Double.parseDouble(str);
        }
        return ret;
    }

    Guid readAttributeGuid(String attribute, Guid default_) {
        String str = m_reader.getAttribute(attribute);
        Guid ret = default_;
        if (!VsdxUtils.isNullOrThemed(str)) {
            // Remove surrounding braces if present
            ret = new Guid(str.replace("{", "").replace("}", ""));
        }
        return ret;
    }

    Color loadSRGBColor() {
        Color ret = Color.EMPTY;
        if (readElement(VsdxConst.Themes.SRGB_CLR)) {
            String sColor = readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
            if (sColor.length() > 0) {
                ret = MiscUtils.colorFromString("#" + sColor);
            }
        }
        return ret;
    }

    @Override
    void dispose() {
        if (m_reader != null) {
            m_reader.close();
        }
    }

    @Override
    public void close() {
        dispose();
    }

    ForeignData getImage(String relId) {
        if (m_Images != null && m_Images.containsKey(relId) && m_Images.get(relId) != null) {
            DataImpOleObject ole = (DataImpOleObject) m_Images.get(relId);
            return ole.foreignData;
        }
        return null;
    }

  

    private boolean isNeedRead(String endelement) {
        if (m_reader.isEmptyElement() && m_reader.getLocalName().equals(endelement))
            return false;
        else
            return true;
    }

    private boolean isNeedRead() {
        if (m_reader.getNodeType() == XmlNodeType.Element && !m_reader.isEmptyElement())
            return true;
        else
            return false;
    }
}
