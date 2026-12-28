package org.aspose.diagram;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;

/**
 * Compatibility class for System.Xml.XmlTextWriter.
 * A streaming XML writer over an OutputStream. Callers (XmlTextWriter and the
 * translated Exp* classes) pre-escape text and attribute values, so writeRaw
 * appends verbatim.
 */
class XmlTextWriterBase {

    private final Writer out;
    private boolean documentStarted;
    private final StringBuilder pendingElement = new StringBuilder(128);
    private boolean hasPendingElement;
    private String pendingElementName;
    private String currentAttrName;
    private final StringBuilder currentAttrValue = new StringBuilder(32);
    private final ArrayList<String> elementStack = new ArrayList<>();
    protected char quoteChar = '"';
    private boolean closed;

    public XmlTextWriterBase(OutputStream stream, Charset encoding) {
        this.out = new OutputStreamWriter(stream, encoding);
    }

    public XmlTextWriterBase(String filename, Charset encoding) {
        try {
            this.out = new OutputStreamWriter(new FileOutputStream(filename), encoding);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setQuoteChar(char c) {
        quoteChar = c;
    }

    public void writeStartElement(String prefix, String localName, String ns) {
        closePendingElement();
        String name = (prefix == null || prefix.isEmpty()) ? localName : prefix + ":" + localName;
        pendingElement.setLength(0);
        pendingElement.append('<').append(name);
        if (ns != null && !ns.isEmpty()) {
            pendingElement.append(' ')
                    .append(prefix == null || prefix.isEmpty() ? "xmlns" : "xmlns:" + prefix)
                    .append('=').append(quoteChar).append(escape(ns)).append(quoteChar);
        }
        hasPendingElement = true;
        pendingElementName = name;
        elementStack.add(name);
    }

    public void writeStartAttribute(String prefix, String localName, String ns) {
        if (!hasPendingElement) {
            throw new IllegalStateException("writeStartAttribute called without an open element");
        }
        if (ns != null && !ns.isEmpty()) {
            pendingElement.append(' ')
                    .append(prefix == null || prefix.isEmpty() ? "xmlns" : "xmlns:" + prefix)
                    .append('=').append(quoteChar).append(escape(ns)).append(quoteChar);
        }
        String name = (prefix == null || prefix.isEmpty()) ? localName : prefix + ":" + localName;
        pendingElement.append(' ').append(name).append('=').append(quoteChar);
        currentAttrName = name;
        currentAttrValue.setLength(0);
    }

    /** Appends raw (already escaped) text or attribute value. */
    public void writeRaw(String data) {
        if (data == null) {
            return;
        }
        if (currentAttrName != null) {
            currentAttrValue.append(data);
            return;
        }
        closePendingElement();
        write(data);
    }

    public void writeEndAttribute() {
        pendingElement.append(currentAttrValue).append(quoteChar);
        currentAttrName = null;
        currentAttrValue.setLength(0);
    }

    public void writeEndElement() {
        if (hasPendingElement) {
            // System.Xml.XmlTextWriter writes a space before "/>" on empty elements.
            pendingElement.append(" />");
            write(pendingElement.toString());
            hasPendingElement = false;
            pendingElementName = null;
            if (!elementStack.isEmpty()) {
                elementStack.remove(elementStack.size() - 1);
            }
        } else {
            String name = elementStack.isEmpty() ? "" : elementStack.remove(elementStack.size() - 1);
            write("</").write(name).write(">");
        }
    }

    public void writeFullEndElement() {
        if (hasPendingElement) {
            pendingElement.append('>');
            write(pendingElement.toString());
            hasPendingElement = false;
            pendingElementName = null;
        }
        String name = elementStack.isEmpty() ? "" : elementStack.remove(elementStack.size() - 1);
        write("</").write(name).write(">");
    }

    public void writeStartDocument(boolean standalone) {
        documentStarted = true;
        write("<?xml version=\"1.0\" encoding=\"utf-8\""
                + (standalone ? " standalone=\"yes\"" : "") + "?>");
    }

    public void writeEndDocument() {
        if (!documentStarted) {
            throw new ArgumentException("Document is not started.");
        }
        documentStarted = false;
    }

    public void writeProcessingInstruction(String name, String text) {
        closePendingElement();
        write("<?").write(name).write(" ").write(text).write("?>");
    }

    public void writeWhitespace(String ws) {
        writeRaw(ws);
    }

    // Formatting controls accepted for .NET compatibility; output stays non-indented.
    public void setNamespaces(boolean b) {
    }

    public void setFormatting(int formatting) {
    }

    public void setIndentation(int indentation) {
    }

    public void setIndentChar(char ch) {
    }

    public void flush() {
        try {
            out.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void close() {
        if (closed) {
            return;
        }
        closed = true;
        flush();
        try {
            out.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void closePendingElement() {
        if (hasPendingElement) {
            pendingElement.append('>');
            write(pendingElement.toString());
            hasPendingElement = false;
            pendingElementName = null;
        }
    }

    private XmlTextWriterBase write(String s) {
        try {
            out.write(s);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return this;
    }

    private static String escape(String s) {
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '&': sb.append("&amp;"); break;
                case '<': sb.append("&lt;"); break;
                case '>': sb.append("&gt;"); break;
                case '"': sb.append("&quot;"); break;
                case '\'': sb.append("&apos;"); break;
                default: sb.append(c);
            }
        }
        return sb.toString();
    }
}
