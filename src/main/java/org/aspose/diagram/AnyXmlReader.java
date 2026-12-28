package org.aspose.diagram;

import java.io.InputStream;

/**
 * Provides useful methods to read any XML file (DOCX, WordML, ODF or whatever).
 */
class AnyXmlReader {
    /** Inner XmlReader. */
    private final XmlReader mReader;

    /**
     * Initializes XML reader, positions to the first content node.
     */
    AnyXmlReader(InputStream stream) {
        // If the stream supports mark/reset, callers should reset it before passing.
        this.mReader = XmlReader.create(stream);
        this.mReader.moveToContent();
    }

    /**
     * Reads to the start of the next element in the stream.
     * Stops reading when reaches the end of the specified element or the end of file.
     */
    boolean readChild(String parentElement) {
        return readChildWithTextValues(parentElement, AnyXmlTextHandling.NONE);
    }

    /**
     * Reads to the start of the next element in the stream.
     * Stops reading when reaches the end of the specified element, or the end of file.
     */
    boolean readChildWithTextValues(String parentElement, int textHandling) {
        // Move to element in case we are positioned on one of its attributes.
        mReader.moveToElement();

        // Signal the caller to stop if we have an empty element.
        if (isEmptyElement() && (getLocalName().equals(parentElement))) {
            return false;
        }

        // This loop skips XML nodes that are not elements (comments etc).
        while (mReader.read()) {
            switch (mReader.getNodeType()) {
                case XmlNodeType.ELEMENT:
                    // Found a child element, return it to the caller.
                    return true;
                case XmlNodeType.END_ELEMENT:
                    // If reached the end of the parent element, signal the caller to stop.
                    if (isEndElement(parentElement)) {
                        return false;
                    }
                    break;
                case XmlNodeType.TEXT:
                    // Found a text value, return it to the caller.
                    if ((textHandling & AnyXmlTextHandling.TEXT) != 0) {
                        return true;
                    }
                    break;
                case XmlNodeType.SIGNIFICANT_WHITESPACE:
                    if ((textHandling & AnyXmlTextHandling.SIGNIFICANT_WHITESPACE) != 0) {
                        return true;
                    }
                    break;
                case XmlNodeType.WHITESPACE:
                    // If the caller requests, we have to return ignorable whitespace too.
                    if ((textHandling & AnyXmlTextHandling.WHITESPACE) != 0) {
                        return true;
                    }
                    break;
                default:
                    // Do nothing and it will skip.
                    break;
            }
        }

        // If reached end of file, signal the caller to stop.
        return false;
    }

    /**
     * Skips the current element content and positions reader to the element's end.
     */
    void ignoreElement() {
        // Move to element in case we are positioned on one of its attributes.
        mReader.moveToElement();

        // There is nothing to skip if the element is empty.
        if (isEmptyElement()) {
            return;
        }

        // This is the name of the element we are skipping.
        String tagName = getLocalName();
        while (!isEndElement(tagName)) {
            mReader.read();

            // This skips child elements nicely.
            if (mReader.getNodeType() == XmlNodeType.ELEMENT) {
                mReader.skip();
            }
        }
    }

    boolean isEndElement(String elemName) {
        return (mReader.getNodeType() == XmlNodeType.END_ELEMENT) && (getLocalName().equals(elemName));
    }

    /**
     * Reads a value of the attribute with the specified name. If the attribute is not found returns the default value.
     */
    String readAttribute(String localName, String defaultValue) {
        String result = defaultValue;

        // RK We are using MoveToNextAttribute, not GetAttribute because we are looking up using local name.
        while (mReader.moveToNextAttribute()) {
            if (getLocalName().equals(localName)) {
                result = mReader.getValue();
                break;
            }
        }

        // RK Reset the position so we can read attributes of this element again.
        mReader.moveToElement();

        return result;
    }

    /**
     * Reads a value of the attribute with the specified name. If the attribute is not found returns the default value.
     */
    int readIntAttribute(String localName, int defaultValue) {
        String s = readAttribute(localName, null);
        return (s != null) ? PalFormatter.xmlToInt(s) : defaultValue;
    }

    /**
     * Reads a value of the attribute with the specified name. If the attribute is not found returns the default value.
     */
    double readDoubleAttribute(String localName, double defaultValue) {
        String s = readAttribute(localName, null);
        return (s != null) ? PalFormatter.parseDouble(s) : defaultValue;
    }

    /**
     * Reads a value of the attribute with the specified name. If the attribute is not found returns the default value.
     */
    boolean readBoolAttribute(String localName, boolean defaultValue) {
        String s = readAttribute(localName, null);
        if (s == null) {
            return defaultValue;
        }
        // XML Schema Part 2: Datatypes 3.2.2.1 Lexical representation
        // An instance of a datatype that is defined as boolean can have the following literals {true, false, 1, 0}.
        // Practice shows {t} can be used instead of {true} also.
        return convertToBool(s);
    }

    private boolean convertToBool(String s) {
        return "1".equals(s) || "true".equals(s) || "t".equals(s);
    }

    /**
     * Reads a value of the attribute with the specified name. If the attribute is not found returns the default value.
     */
    java.util.UUID readGuidAttribute(String localName, java.util.UUID defaultValue) {
        String s = readAttribute(localName, null);
        return (s != null) ? java.util.UUID.fromString(s) : defaultValue;
    }

    /**
     * Moves to the element that contains the current attribute node.
     */
    boolean moveToElement() {
        return mReader.moveToElement();
    }

    /**
     * Moves to the next attribute of the current element.
     * Skips attributes with the "xmlns" prefix.
     */
    boolean moveToNextAttribute() {
        while (mReader.moveToNextAttribute()) {
            if (!"xmlns".equals(mReader.getPrefix())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Reads the contents of an element or text node as a string.
     */
    String readString() {
        return mReader.readString();
    }

    int readStringAsInt() {
        return PalFormatter.xmlToInt(readString());
    }

    /**
     * Recognizes only case-insensitive "true" and "false".
     */
    boolean readStringAsBool() {
        return PalFormatter.parseBoolTrueFalse(readString());
    }

    /**
     * Reads the contents, including markup, representing the current node and all its children. Skips ignorable whitespace after the end till the next node.
     */
    String readOuterXml() {
        String result = mReader.readOuterXml();

        // Skip ignorable whitespace after the end till the next node.
        while ((mReader.getNodeType() == XmlNodeType.WHITESPACE) || (mReader.getNodeType() == XmlNodeType.TEXT)) {
            mReader.read();
        }

        return result;
    }


    /**
     * Gets the namespace prefix associated with the current node.
     */
    String getPrefix() {
        return mReader.getPrefix();
    }

    /**
     * Gets the local name of the current node.
     */
    String getLocalName() {
        return mReader.getLocalName();
    }

    private boolean isEmptyElement() {
        return mReader.isEmptyElement();
    }

    /**
     * Gets the text value of the current node.
     */
    String getValue() {
        return mReader.getValue();
    }

    /**
     * Parses the text value of the current node into an integer.
     */
    int getValueAsInt() {
        return PalFormatter.xmlToInt(getValue());
    }

    double getValueAsDouble() {
        return PalFormatter.parseDouble(getValue());
    }

    boolean isValueAsBool() {
        return convertToBool(getValue());
    }
}
