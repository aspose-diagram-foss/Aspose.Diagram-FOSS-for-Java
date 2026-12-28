package org.aspose.diagram;

import java.io.InputStream;
import java.util.Date;

/**
 * This class is wrapper for working with XML.
 * It encapsulates XML libraries we use.
 * (C# internal; package-private in Java)
 *
 * those static call sites working by holding the "current" reader as a static
 * field. While a VsdxXmlHelperR is active it is registered as the delegate, so
 * static calls behave exactly like instance calls on that helper; when a plain
 * XMLHelperR is constructed (VDX documents) the delegate is cleared and the
 * static methods operate directly on the static reader.
 */
class XMLHelperR extends XMLHelper {

    // The reader that is currently in use (static so static call sites work).
    private static XmlTextReader m_reader;

    // Active VsdxXmlHelperR delegate, or null when a plain XMLHelperR is in use.
    private static VsdxXmlHelperR s_vsdxHelper;

    // Public Constructors
    XMLHelperR(String path) {
        m_reader = new XmlTextReader(path);
        m_reader.setWhitespaceHandling(WhitespaceHandling.None);
        s_vsdxHelper = null;
    }

    XMLHelperR(InputStream stream) {
        m_reader = new XmlTextReader(stream);
        m_reader.setWhitespaceHandling(WhitespaceHandling.None);
        s_vsdxHelper = null;
    }

    /** Registers the reader that the static methods operate on. */
    static void setCurrentReader(XmlTextReader reader) {
        m_reader = reader;
    }

    /** Registers the active VsdxXmlHelperR delegate (used by VsdxXmlHelperR ctor). */
    static void setVsdxHelper(VsdxXmlHelperR helper) {
        s_vsdxHelper = helper;
        if (helper != null)
            m_reader = helper.getReader();
    }

    /**
     * Are there attributes
     */
    static boolean isAreThereAttrs() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.getAreThereAttrs();
        return m_reader.getAttributeCount() > 0;
    }

    /**
     * Reads a Guid attribute value.
     */
    static Guid readAttributeGuid(String attribute, Guid default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeGuid(attribute, default_);
        String str = m_reader == null ? null : m_reader.getAttribute(attribute);
        if (VsdxUtils.isNull(str)) {
            return default_;
        }
        return new Guid(str.replace("{", "").replace("}", ""));
    }

    /**
     * Moves to the start of element elementName.
     */
    static boolean readElement(String elementName) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readElement(elementName);
        while (m_reader.read()) {
            if (m_reader.getNodeType() == XmlNodeType.Element &&
                m_reader.getLocalName().equals(elementName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Read next element.
     *
     * @param elementName first element which was found (output)
     * @param endelement  element after which function will not read
     */
    static boolean readElement(NullableString elementName, String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readElement(elementName, endelement);
        boolean ret = false;

        if (isNeedRead(endelement)) {
            while (m_reader.read()) {
                if (m_reader.getNodeType() == XmlNodeType.EndElement &&
                    m_reader.getLocalName().equals(endelement)) {
                    ret = false;
                    break;
                } else if (m_reader.getNodeType() == XmlNodeType.Element) {
                    elementName.setValue(m_reader.getLocalName());
                    ret = true;
                    break;
                }
            }
        }

        return ret;
    }

    /** Read next element, optionally skipping child elements. */
    static boolean readElement(NullableString elementName, boolean isSkipChild) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readElement(elementName, isSkipChild);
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

    /** Read next element. */
    static boolean readElement(NullableString elementName) {
        return readElement(elementName, false);
    }

    /**
     * Read Text or Element.
     *
     * @param isText        true - text; false = element
     * @param textOrElement text or element name
     * @param endelement    element after which function will not read
     * @return true if a value was read
     */
    static boolean readTextOrElement(NullableBool isText, NullableString textOrElement, String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readTextOrElement(isText, textOrElement, endelement);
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

    /** Read next element and returns different string value depending on type and name element. */
    static boolean readCellElement(NullableString elementName, String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readCellElement(elementName, endelement);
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
    static boolean readSectionElement(NullableString elementName, String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readSectionElement(elementName, endelement);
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

    /**
     * Reads value of element.
     */
    static String readTextValue() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readTextValue();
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
    static String readWholeXmlValue(String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readWholeXmlValue(endelement);
        String ret = "";
        if (isNeedRead(endelement)) {
            m_reader.read();
            ret += m_reader.readOuterXml();
        }
        ret = ret.replace(DiagramConst.XMLNS2003_, ShareConst.EMPTY);
        return ret;
    }

    /** Reads value of element as xml string. */
    static String readXmlValue(String endelement) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readXmlValue(endelement);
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
        ret = ret.replace(DiagramConst.XMLNS2003_, ShareConst.EMPTY);
        return ret;
    }

    /** Reads long value of element. */
    static long readLongValue() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readLongValue();
        long ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = Long.parseLong(m_reader.getValue());
            }
        }
        return ret;
    }

    /**
     * Reads int value of element.
     */
    static int readIntValue() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readIntValue();
        int ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = Integer.parseInt(m_reader.getValue());
            }
        }
        return ret;
    }

    /**
     * Reads DateTime value of element.
     */
    static DateTime readDateTimeValue(DateTime default_) {
        DateTime ret = default_;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.strToDate(m_reader.getValue(), default_);
            }
        }
        return ret;
    }

    /** Reads DateTime UTC value of element. */
    static DateTime readDateTimeUTCValue(Date default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readDateTimeUTCValue(default_);
        DateTime ret = new DateTime(default_);
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.parseUTC(m_reader.getValue());
            }
        }
        return ret;
    }

    /**
     * Reads bool value of element.
     */
    static int readBoolValue() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readBoolValue();
        int ret = ShareConst.BOOL_DEFAULT;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                if ("null".equals(m_reader.getValue())) {
                    return BOOL.FALSE;
                } else {
                    ret = MiscUtils.parseDouble(m_reader.getValue()) == 0 ? BOOL.FALSE : BOOL.TRUE;
                }
            }
        }
        return ret;
    }

    /**
     * Reads double value of element.
     */
    static double readDoubleValue() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readDoubleValue();
        double ret = 0;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.parseDouble(m_reader.getValue());
            }
        }
        return Double.isNaN(ret) ? Double.MIN_VALUE : ret;
    }

    /** Reads base64 value of element. */
    static byte[] readBase64Value() {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readBase64Value();
        byte[] ret = null;
        if (isNeedRead()) {
            m_reader.read();
            if (m_reader.getNodeType() == XmlNodeType.Text) {
                ret = MiscUtils.base64ToByteArray(m_reader.getValue());
            }
        }
        return ret;
    }

    static String readAttribute(String attribute, String default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttribute(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        if (str == null) // no attribute
            return default_;
        else
            return str;
    }

    static String readAttributeColor(String attribute, String default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeColor(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        if (str == null) // no attribute
            return default_;
        else
            return str;
    }

    static long readAttributeLong(String attribute, long default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeLong(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        long ret = default_;
        if (str != null) // attribute present
            ret = Long.parseLong(str);
        return ret;
    }

    static short readAttributeShort(String attribute, short default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeShort(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        short ret = default_;
        if (str != null) // attribute present
            ret = Short.parseShort(str);
        return ret;
    }

    static int readAttributeInt(String attribute, int default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeInt(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        int ret = default_;
        if (str != null) // attribute present
            ret = Integer.parseInt(str);
        return ret;
    }

    static DateTime readAttributeDateTime(String attribute, Date default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeDateTime(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        DateTime ret = new DateTime(default_);
        if (str != null) // attribute present
            ret = MiscUtils.strToDate(str, default_);
        return ret;
    }

    static int readAttributeBool(String attribute, int default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeBool(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        int ret = default_;
        if (str != null) // attribute present
            ret = Integer.parseInt(str) == 0 ? BOOL.FALSE : BOOL.TRUE;
        return ret;
    }

    static double readAttributeDouble(String attribute, double default_) {
        if (s_vsdxHelper != null)
            return s_vsdxHelper.readAttributeDouble(attribute, default_);
        String str = m_reader.getAttribute(attribute);
        double ret = default_;
        if (str != null) // attribute present
            ret = Double.parseDouble(str);
        return ret;
    }

    @Override
    public void dispose() {
        if (m_reader != null) {
            m_reader.close();
        }
    }

    // -------------------------------------------------------------------------
    // PascalCase aliases for call sites that kept the C# member names.
    // -------------------------------------------------------------------------

    static boolean ReadElement(String elementName) {
        return readElement(elementName);
    }

    static boolean ReadElement(NullableString elementName, String endelement) {
        return readElement(elementName, endelement);
    }

    static boolean ReadElement(NullableString elementName, boolean isSkipChild) {
        return readElement(elementName, isSkipChild);
    }

    static boolean ReadElement(NullableString elementName) {
        return readElement(elementName);
    }

    static boolean ReadSectionElement(NullableString elementName, String endelement) {
        return readSectionElement(elementName, endelement);
    }

    static boolean ReadCellElement(NullableString elementName, String endelement) {
        return readCellElement(elementName, endelement);
    }

    static boolean ReadTextOrElement(NullableBool isText, NullableString textOrElement, String endelement) {
        return readTextOrElement(isText, textOrElement, endelement);
    }

    static String ReadTextValue() {
        return readTextValue();
    }

    static double ReadDoubleValue() {
        return readDoubleValue();
    }

    static int ReadBoolValue() {
        return readBoolValue();
    }

    static int ReadIntValue() {
        return readIntValue();
    }

    static long ReadLongValue() {
        return readLongValue();
    }

    static byte[] ReadBase64Value() {
        return readBase64Value();
    }

    static DateTime ReadDateTimeValue(DateTime default_) {
        return readDateTimeValue(default_);
    }

    static DateTime ReadDateTimeUTCValue(Date default_) {
        return readDateTimeUTCValue(default_);
    }

    static String ReadAttribute(String attribute, String default_) {
        return readAttribute(attribute, default_);
    }

    static String ReadAttributeColor(String attribute, String default_) {
        return readAttributeColor(attribute, default_);
    }

    static long ReadAttributeLong(String attribute, long default_) {
        return readAttributeLong(attribute, default_);
    }

    static short ReadAttributeShort(String attribute, short default_) {
        return readAttributeShort(attribute, default_);
    }

    static int ReadAttributeInt(String attribute, int default_) {
        return readAttributeInt(attribute, default_);
    }

    static int ReadAttributeIntValue(String attribute, int default_) {
        return readAttributeInt(attribute, default_);
    }

    static DateTime ReadAttributeDateTime(String attribute, Date default_) {
        return readAttributeDateTime(attribute, default_);
    }

    static int ReadAttributeBool(String attribute, int default_) {
        return readAttributeBool(attribute, default_);
    }

    static double ReadAttributeDouble(String attribute, double default_) {
        return readAttributeDouble(attribute, default_);
    }

    static Guid ReadAttributeGuid(String attribute, Guid default_) {
        return readAttributeGuid(attribute, default_);
    }

    static void Dispose() {
        if (s_vsdxHelper != null)
            s_vsdxHelper.dispose();
        else if (m_reader != null)
            m_reader.close();
    }

    // Private methods
    private static boolean isNeedRead(String endelement) {
        if (m_reader.isEmptyElement() && m_reader.getLocalName().equals(endelement))
            return false;
        else
            return true;
    }

    private static boolean isNeedRead() {
        if (m_reader.getNodeType() == XmlNodeType.Element && !m_reader.isEmptyElement())
            return true;
        else
            return false;
    }
}
