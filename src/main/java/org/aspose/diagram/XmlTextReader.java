package org.aspose.diagram;

import java.io.File;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/**
 * Compatibility class for System.Xml.XmlTextReader.
 * Non-validating forward-only reader implemented as a DOM walker.
 * Element, Text, CDATA, Comment and ProcessingInstruction nodes are visited in
 * document order; each element produces an Element event and a matching
 * EndElement event. Attributes are not visited as events - they are accessed
 * with getAttribute/getAttributeCount/moveToNextAttribute from the element.
 */
class XmlTextReader implements AutoCloseable {

    /** One step of the document-order walk. */
    private static final class Event {
        final Node node;
        final boolean end;

        Event(Node node, boolean end) {
            this.node = node;
            this.end = end;
        }
    }

    private final ArrayList<Event> events = new ArrayList<>();
    private final ArrayList<Integer> endIndexes = new ArrayList<>();
    private int idx = -1;
    private int whitespaceHandling = WhitespaceHandling.All;
    private int readState = ReadState.Initial;
    private boolean closed;
    // Attribute navigation state for the current element event.
    private int attrIdx = -1;
    private NamedNodeMap attrs;

    public XmlTextReader(String path) {
        this(parseFile(path));
    }

    public XmlTextReader(InputStream stream) {
        this(parse(stream));
    }

    public XmlTextReader(Stream stream) {
        this(stream.getInputStream());
    }

    public XmlTextReader(Document document) {
        ArrayList<Integer> stack = new ArrayList<>();
        collect(document, stack);
    }


    private void collect(Node n, ArrayList<Integer> stack) {
        for (Node child = n.getFirstChild(); child != null; child = child.getNextSibling()) {
            short t = child.getNodeType();
            if (t == Node.ELEMENT_NODE) {
                events.add(new Event(child, false));
                // Keep endIndexes parallel to events: every event gets a -1 placeholder.
                endIndexes.add(-1);
                int startIdx = events.size() - 1;
                stack.add(startIdx);
                collect(child, stack);
                events.add(new Event(child, true));
                endIndexes.add(-1); // end event entry – never read, keeps the arrays parallel
                endIndexes.set(startIdx, events.size() - 1);
                stack.remove(stack.size() - 1);
            } else if (t == Node.TEXT_NODE || t == Node.CDATA_SECTION_NODE
                    || t == Node.COMMENT_NODE || t == Node.PROCESSING_INSTRUCTION_NODE) {
                events.add(new Event(child, false));
                endIndexes.add(-1);
            }
        }
    }

    private static Document parseFile(String path) {
        try {
            return builder().parse(new File(path));
        } catch (Exception e) {
            throw new RuntimeException("Cannot parse XML file '" + path + "': " + e.getMessage(), e);
        }
    }

    private static Document parse(InputStream stream) {
        try {
            return builder().parse(stream);
        } catch (Exception e) {
            throw new RuntimeException("Cannot parse XML stream: " + e.getMessage(), e);
        }
    }

    private static DocumentBuilder builder() throws Exception {
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(true);
        f.setIgnoringComments(false);
        return f.newDocumentBuilder();
    }


    public boolean read() {
        if (closed) {
            return false;
        }
        idx++;
        while (idx < events.size()) {
            Event e = events.get(idx);
            if (e.node.getNodeType() == Node.TEXT_NODE
                    && whitespaceHandling != WhitespaceHandling.All
                    && isWhitespaceOnly(e.node.getNodeValue())) {
                idx++;
                continue;
            }
            attrIdx = -1;
            attrs = null;
            readState = ReadState.Interactive;
            return true;
        }
        readState = ReadState.EndOfFile;
        return false;
    }

    /**
     * Moves to the first content node (Element, Text, CDATA or EndElement),
     * skipping whitespace, comments and processing instructions.
     */
    public boolean moveToContent() {
        while (true) {
            int nt = getNodeType();
            if (nt == XmlNodeType.Element || nt == XmlNodeType.Text
                    || nt == XmlNodeType.CDATA || nt == XmlNodeType.EndElement) {
                return true;
            }
            if (!read()) {
                return false;
            }
        }
    }

    /** If positioned on an attribute, returns to the owning element. */
    public boolean moveToElement() {
        attrIdx = -1;
        return true;
    }

    public int getNodeType() {
        if (attrIdx >= 0) {
            return XmlNodeType.Attribute;
        }
        if (idx < 0 || idx >= events.size()) {
            return XmlNodeType.None;
        }
        Event e = events.get(idx);
        if (e.end) {
            return XmlNodeType.EndElement;
        }
        switch (e.node.getNodeType()) {
            case Node.ELEMENT_NODE: return XmlNodeType.Element;
            case Node.TEXT_NODE: return isWhitespaceOnly(e.node.getNodeValue())
                    ? XmlNodeType.Whitespace : XmlNodeType.Text;
            case Node.CDATA_SECTION_NODE: return XmlNodeType.CDATA;
            case Node.COMMENT_NODE: return XmlNodeType.Comment;
            case Node.PROCESSING_INSTRUCTION_NODE: return XmlNodeType.ProcessingInstruction;
            case Node.DOCUMENT_NODE: return XmlNodeType.Document;
            default: return XmlNodeType.None;
        }
    }

    public String getValue() {
        Node n = currentNode();
        if (n == null) {
            return "";
        }
        short t = n.getNodeType();
        if (t == Node.TEXT_NODE || t == Node.CDATA_SECTION_NODE
                || t == Node.COMMENT_NODE || t == Node.PROCESSING_INSTRUCTION_NODE
                || t == Node.ATTRIBUTE_NODE) {
            String v = n.getNodeValue();
            return v == null ? "" : v;
        }
        return "";
    }

    public String getLocalName() {
        Node n = currentNode();
        if (n == null) {
            return "";
        }
        String v = n.getLocalName();
        if (v == null) {
            // Unprefixed attributes in a namespace-aware DOM have localName == null;
            // the node name is then the attribute name itself (e.g. "Id", "Type").
            v = n.getNodeName();
        }
        return v == null ? "" : v;
    }

    public String getPrefix() {
        Node n = currentNode();
        if (n == null) {
            return "";
        }
        String v = n.getPrefix();
        return v == null ? "" : v;
    }

    public String getName() {
        Node n = currentNode();
        if (n == null) {
            return "";
        }
        String prefix = n.getPrefix();
        String local = n.getLocalName();
        if (local == null) {
            String v = n.getNodeName();
            return v == null ? "" : v;
        }
        return (prefix == null || prefix.isEmpty()) ? local : prefix + ":" + local;
    }

    public boolean isEmptyElement() {
        if (getNodeType() != XmlNodeType.Element) {
            return false;
        }
        return idx + 1 < events.size() && events.get(idx + 1).end
                && events.get(idx + 1).node == events.get(idx).node;
    }

    public String getAttribute(String name) {
        Node n = currentNode();
        if (n == null || n.getNodeType() != Node.ELEMENT_NODE || n.getAttributes() == null) {
            return null;
        }
        Node a = n.getAttributes().getNamedItem(name);
        if (a == null) {
            // Fall back to a local-name match for namespace-qualified attributes.
            for (int i = 0; i < n.getAttributes().getLength(); i++) {
                Node item = n.getAttributes().item(i);
                if (name.equals(item.getLocalName())) {
                    a = item;
                    break;
                }
            }
        }
        return a == null ? null : a.getNodeValue();
    }

    public int getAttributeCount() {
        Node n = currentNode();
        if (n == null || n.getNodeType() != Node.ELEMENT_NODE || n.getAttributes() == null) {
            return 0;
        }
        return n.getAttributes().getLength();
    }

    public boolean hasAttributes() {
        return getAttributeCount() > 0;
    }

    public boolean moveToNextAttribute() {
        if (attrIdx < 0) {
            // Only resolve the element once; afterwards currentNode() would
            // return the current attribute node, not the element.
            Node n = currentNode();
            if (n == null || n.getNodeType() != Node.ELEMENT_NODE || n.getAttributes() == null) {
                return false;
            }
            attrs = n.getAttributes();
            attrIdx = 0;
        } else {
            attrIdx++;
        }
        return attrs != null && attrIdx < attrs.getLength();
    }

    /**
     * Reads the concatenated text content of the current element and positions
     * the reader on the element's EndElement event.
     */
    public String readString() {
        if (getNodeType() != XmlNodeType.Element) {
            return getValue();
        }
        StringBuilder sb = new StringBuilder();
        int end = endIndexes.get(idx);
        for (int i = idx + 1; i < end; i++) {
            Event e = events.get(i);
            short t = e.node.getNodeType();
            if (t == Node.TEXT_NODE || t == Node.CDATA_SECTION_NODE) {
                sb.append(e.node.getNodeValue());
            }
        }
        idx = end;
        attrIdx = -1;
        attrs = null;
        return sb.toString();
    }

    /**
     * Serializes the current element (or text node) and positions the reader
     * past it, on the EndElement event for elements.
     */
    public String readOuterXml() {
        if (getNodeType() == XmlNodeType.Element) {
            String xml = serialize(events.get(idx).node);
            idx = endIndexes.get(idx);
            attrIdx = -1;
            attrs = null;
            return xml;
        }
        String v = getValue();
        idx++;
        attrIdx = -1;
        attrs = null;
        return v;
    }

    /**
     * Skips the children of the current element and positions the reader on
     * the next event AFTER the element's EndElement (the next sibling), like
     * C# XmlReader.Skip. The endIndexes entry of the start event points at the
     * EndElement event, so +1 lands on the next sibling; for an empty element
     * the EndElement event directly follows the Element event. For non-element
     * content nodes the reader just advances one event. Callers such as
     * FileFormatUtil.readContentTypes loop on `while (getNodeType() !=
     * XmlNodeType.END_ELEMENT)` — with a no-op Skip (or a Skip that stopped ON
     * the EndElement) the loop would never visit the next <Default/> entry.
     */
    public void skip() {
        if (getNodeType() == XmlNodeType.Element) {
            idx = endIndexes.get(idx) + 1;
        } else if (idx < events.size()) {
            idx++;
        }
        attrIdx = -1;
        attrs = null;
    }

    public int getWhitespaceHandling() {
        return whitespaceHandling;
    }

    public void setWhitespaceHandling(int value) {
        whitespaceHandling = value;
    }

    public int getReadState() {
        return readState;
    }

    @Override
    public void close() {
        closed = true;
        readState = ReadState.Closed;
    }


    private Node currentNode() {
        if (attrIdx >= 0 && attrs != null && attrIdx < attrs.getLength()) {
            return attrs.item(attrIdx);
        }
        if (idx < 0 || idx >= events.size()) {
            return null;
        }
        return events.get(idx).node;
    }

    private static boolean isWhitespaceOnly(String s) {
        if (s == null) {
            return true;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c != ' ' && c != '\t' && c != '\n' && c != '\r') {
                return false;
            }
        }
        return true;
    }

    private static String serialize(Node n) {
        try {
            StringWriter sw = new StringWriter();
            Transformer t = TransformerFactory.newInstance().newTransformer();
            t.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            t.transform(new DOMSource(n), new StreamResult(sw));
            return sw.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
