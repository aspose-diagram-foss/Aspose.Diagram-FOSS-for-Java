package org.aspose.diagram;

import java.io.InputStream;

/**
 * Compatibility class for System.Xml.XmlReader (the abstract base used by
 * AnyXmlReader). Thin wrapper over XmlTextReader providing the static
 * create() factory and the AnyXmlReader API surface.
 */
class XmlReader {

    private final XmlTextReader inner;

    private XmlReader(XmlTextReader inner) {
        this.inner = inner;
    }

    public static XmlReader create(InputStream stream) {
        return new XmlReader(new XmlTextReader(stream));
    }

    public static XmlReader create(Stream stream) {
        return new XmlReader(new XmlTextReader(stream));
    }

    public static XmlReader create(String path) {
        return new XmlReader(new XmlTextReader(path));
    }

    public boolean moveToContent() {
        return inner.moveToContent();
    }

    public boolean moveToElement() {
        return inner.moveToElement();
    }

    public boolean read() {
        return inner.read();
    }

    public int getNodeType() {
        return inner.getNodeType();
    }

    public void skip() {
        inner.skip();
    }

    public boolean moveToNextAttribute() {
        return inner.moveToNextAttribute();
    }

    public String getValue() {
        return inner.getValue();
    }

    public String getLocalName() {
        return inner.getLocalName();
    }

    public String getPrefix() {
        return inner.getPrefix();
    }

    public String getName() {
        return inner.getName();
    }

    public boolean isEmptyElement() {
        return inner.isEmptyElement();
    }

    public String readString() {
        return inner.readString();
    }

    public String readOuterXml() {
        return inner.readOuterXml();
    }

    public String getAttribute(String name) {
        return inner.getAttribute(name);
    }

    public int getAttributeCount() {
        return inner.getAttributeCount();
    }

    public boolean hasAttributes() {
        return inner.hasAttributes();
    }

    public void close() {
        inner.close();
    }
}
