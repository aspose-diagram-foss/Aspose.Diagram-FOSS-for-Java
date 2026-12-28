package org.aspose.diagram;

import java.io.OutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import java.util.Stack;
import java.util.Hashtable;
import java.util.Collection;
import java.util.Iterator;
/**
 * Provides useful methods to write any XML file. Implemented as a wrapper over System.Xml.
 */
class AnyXmlBuilder {
    private final XmlTextWriter mXmlWriter;
    private final StringBuilder mXmlCharsFilter;
    private Stack mStackOfNames; // Used only in debug builds.

    /**
     * Ctor.
     *
     * @param stream        Stream to write to.
     * @param encoding      Encoding to use.
     * @param isPrettyFormat True to use pretty formatting for the output XML.
     */
    AnyXmlBuilder(OutputStream stream, Encoding encoding, boolean isPrettyFormat) throws IOException {
        // .NET does not seem to write a preamble when writing in the UTF-7 encoding.
        // We write it ourselves here, but before writing check - .NET might have it fixed one day and we don't write in that case.
        if (encoding.getCodePage() == CodePage.CODE_PAGE_UTF7) {
            byte[] bom = encoding.getPreamble();
            if (bom.length == 0) {
                bom = CodePage.getUtf7Bom();
                stream.write(bom, 0, bom.length);
            }
        }

        this.mXmlWriter = new XmlTextWriter(stream, encoding);
        this.mXmlCharsFilter = new StringBuilder(2048);

        debugInitStackOfNames();

        // SPEED RK: This makes export in .NET almost twice as fast. We take care about namespaces in our code ourselves.
        mXmlWriter.setNamespaces(false);

        if (isPrettyFormat) {
            mXmlWriter.setFormatting(Formatting.INDENTED);
            mXmlWriter.setIndentation(1);
            mXmlWriter.setIndentChar('\t');
        }
    }

    /**
     * Ctor. Uses UTF8 encoding.
     */
    AnyXmlBuilder(OutputStream stream, boolean isPrettyFormat) throws IOException {
        this(stream, Encoding.UTF8, isPrettyFormat);
    }

    /**
     * Provides access to the underlying XmlWriter object.
     */
    XmlTextWriter getXmlWriter() {
        return mXmlWriter;
    }

    /**
     * Starts the XML document and the root element.
     */
    void startDocument(String rootElementName) throws IOException {
        mXmlWriter.writeStartDocument(true);
        startElement(rootElementName);
    }

    /**
     * Ends the root element and the XML document itself and flushes it to the stream.
     */
    void endDocument() throws IOException {
        mXmlWriter.writeEndElement();
        mXmlWriter.writeEndDocument();
        mXmlWriter.flush();
    }

    /**
     * Writes start of the element with the specified name.
     */
    void startElement(String elementName) throws IOException {
        mXmlWriter.writeStartElement(elementName);
        debugPushElementName(elementName);
    }

    /**
     * Writes end of the current element.
     */
    void endElement() throws IOException {
        debugPopElementName(null);
        mXmlWriter.writeEndElement();
    }

    /**
     * Writes end of the current element. In debug mode checks the closing element name.
     */
    void endElement(String elementName) throws IOException {
        debugPopElementName(elementName);
        mXmlWriter.writeEndElement();
    }

    /**
     * Writes the full end tag of the current element.
     */
    void fullEndElement() throws IOException {
        debugPopElementName(null);
        mXmlWriter.writeFullEndElement();
    }

    /**
     * Writes the full end tag of the current element. In debug mode checks the closing element name.
     */
    void fullEndElement(String elementName) throws IOException {
        debugPopElementName(elementName);
        mXmlWriter.writeFullEndElement();
    }

    /**
     * Writes text as is without entetizing or filtering invalid chars.
     */
    void writeRaw(String text) throws IOException {
        mXmlWriter.writeRaw(text);
    }

    /**
     * Writes empty element with the specified name.
     */
    void writeEmptyElement(String elementName) throws IOException {
        writeElement(elementName, null);
    }

    /**
     * Writes element with the specified name and value.
     */
    void writeElement(String elementName, String value) throws IOException {
        startElement(elementName);
        writeString(value);
        endElement();
    }

    /**
     * Writes element with the specified name and a string value if the string is not null or empty.
     */
    void writeOptionalElement(String elementName, String value) throws IOException {
        if (MiscUtils.hasChars(value)) {
            writeElement(elementName, value);
        }
    }

    /**
     * Writes element with the specified name and a DateTime value. DateTime is validated (year value should be greater than 1). If DateTime is invalid the element is not written.
     */
    void writeOptionalElement(String elementName, java.util.Date value) throws IOException {
        if (value != null && value.getYear() + 1900 > 1) { // getYear returns year-1900
            writeElement(elementName, PalFormatter.dateTimeToXml(value));
        }
    }

    /**
     * Writes element with the specified name and an integer value.
     */
    void writeElement(String elementName, int value) throws IOException {
        writeElement(elementName, PalFormatter.intToXml(value));
    }

    /**
     * Writes the given text content. Filters out invalid characters.
     */
    void writeString(String value) throws IOException {
        mXmlWriter.writeString(filterInvalidXmlChars(value));
    }

    /**
     * Writes an attribute string. Always. Filters out invalid characters.
     */
    void writeAttributeString(String name, String value) throws IOException {
        mXmlWriter.writeAttributeString(name, filterInvalidXmlChars(value));
    }

    /**
     * Writes MIME-compliant Base64 data. Compliance means that Base64 string is broken into lines, containing exactly 76 characters each. Only the last line of base64 data can contain less than 76 characters.
     */
    void writeBase64(Stream stream) throws IOException {
        writeBase64(stream.getBuffer(), 0, (int) stream.length());
    }

    /**
     * Writes MIME-compliant Base64 data. Compliance means that Base64 string is broken into lines, containing exactly 76 characters each. Only the last line of base64 data can contain less than 76 characters.
     */
    void writeBase64(byte[] buffer, int index, int count) throws IOException {
        Base64Splitter splitter = new Base64Splitter(buffer, index, count);
        while (!splitter.isEof()) {
            writeString(splitter.getNext());
            mXmlWriter.writeWhitespace("\r\n");
        }
    }

    /**
     * Removes all characters that are invalid in XML.
     */
    String filterInvalidXmlChars(String text) {
        // RK Performance optimization.
        if (!hasInvalidChars(text)) {
            return text;
        }

        mXmlCharsFilter.setLength(0);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (isValidXmlChar(c)) {
                mXmlCharsFilter.append(c);
            }
        }
        return mXmlCharsFilter.toString();
    }

    private static boolean hasInvalidChars(String text) {
        if (!MiscUtils.hasChars(text)) {
            return false;
        }

        for (int i = 0; i < text.length(); i++) {
            if (!isValidXmlChar(text.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isValidXmlChar(char c) {
        return (c == 0x0009) ||
               (c == 0x000A) ||
               (c == 0x000D) ||
               (c >= 0x0020 && c <= 0xD7FF) ||
               (c >= 0xE000 && c <= 0xFFFD);
    }

    /**
     * Translates any given set of unique IDs to set of IDs valid for XML. See this specification: http://www.w3.org/TR/REC-xml/#NT-Name If an ID doesn't match criteria then adds mapping to the output dictionary.
     *
     * @param source Key is case insensitive string with original ID, value is anything
     * @return Key is case insensitive string with original ID, value is string with new ID. If all IDs are already good and mapping is not needed then returns null.
     */
    static Map translateToXmlIds(Map source) {
        Map result = null;
        StringBuilder sb = new StringBuilder(1024);

        for (Object keyObj : source.keySet()) {
            String origId = (String) keyObj;
            if (!isValidId(origId)) {
                if (result == null) {
                    result = PalCollectionsUtil.createCaseInsensitiveHashtable();
                }

                translateToXmlId(origId, sb);
                String newIdBase = sb.toString();
                String newId = newIdBase;

                for (int i = 1; i < 1000; ++i) {
                    if (!source.containsKey(newId) && !result.containsKey(newId)) {
                        result.put(origId, newId);
                        break;
                    }
                    newId = String.format("%s_%d", newIdBase, i);
                }
            }
        }

        return result;
    }

    private static boolean isValidId(String id) {
        if (id.length() == 0 || !isValidFirstCharInId(id.charAt(0))) {
            return false;
        }
        for (int i = 1; i < id.length(); ++i) {
            if (!isValidSubsequentCharInId(id.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static void translateToXmlId(String id, StringBuilder sb) {
        sb.setLength(0);
        if (id.length() == 0) {
            return;
        }
        sb.append(isValidFirstCharInId(id.charAt(0)) ? id.charAt(0) : '_');
        for (int i = 1; i < id.length(); ++i) {
            sb.append(isValidSubsequentCharInId(id.charAt(i)) ? id.charAt(i) : '_');
        }
    }

    private static boolean isValidFirstCharInId(char c) {
        return ((c >= 'A' && c <= 'Z') ||
                c == '_' ||
                (c >= 'a' && c <= 'z') ||
                (c >= 0xC0 && c <= 0xD6) ||
                (c >= 0xD8 && c <= 0xF6) ||
                (c >= 0xF8 && c <= 0x2FF) ||
                (c >= 0x370 && c <= 0x37D) ||
                (c >= 0x37F && c <= 0x1FFF) ||
                (c >= 0x200C && c <= 0x200D) ||
                (c >= 0x2070 && c <= 0x218F) ||
                (c >= 0x2C00 && c <= 0x2FEF) ||
                (c >= 0x3001 && c <= 0xD7FF) ||
                (c >= 0xF900 && c <= 0xFDCF) ||
                (c >= 0xFDF0 && c <= 0xFFFD));
    }

    private static boolean isValidSubsequentCharInId(char c) {
        return isValidFirstCharInId(c) ||
               c == '-' ||
               c == '.' ||
               (c >= '0' && c <= '9') ||
               c == 0xB7 ||
               (c >= 0x0300 && c <= 0x036F) ||
               (c >= 0x203F && c <= 0x2040);
    }

    private void debugInitStackOfNames() {
        mStackOfNames = new Stack();
    }

    private void debugPushElementName(String elementName) {
        mStackOfNames.push(elementName);
    }

    private void debugPopElementName(String elementName) {
        if (mStackOfNames.isEmpty()) {
            throw new IllegalStateException("Stack of names empty.");
        }
        Object closing = mStackOfNames.pop();
        if (MiscUtils.hasChars(elementName)) {
            String closingElementName = (String) closing;
            if (debugOneOfParagraphMatchingNodes(closingElementName)) {
                if (!debugOneOfParagraphMatchingNodes(elementName)) {
                    throw new IllegalStateException("DebugOneOfParagraphMatchingNodes " + elementName);
                }
            } else if (debugOneOfListMatchingNodes(closingElementName)) {
                if (!debugOneOfListMatchingNodes(elementName)) {
                    throw new IllegalStateException("DebugOneOfListMatchingNodes " + elementName);
                }
            } else {
                if (!closingElementName.equals(elementName)) {
                    throw new IllegalStateException("Closing tag does not match expected " + closingElementName + " " + elementName);
                }
            }
        }
    }

    private static boolean debugOneOfParagraphMatchingNodes(String elementName) {
        return elementName.equals("p") ||
               elementName.equals("li") ||
               elementName.equals("h1") ||
               elementName.equals("h2") ||
               elementName.equals("h3") ||
               elementName.equals("h4") ||
               elementName.equals("h5") ||
               elementName.equals("h6");
    }

    private static boolean debugOneOfListMatchingNodes(String elementName) {
        return elementName.equals("ol") ||
               elementName.equals("ul");
    }
}
