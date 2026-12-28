package org.aspose.diagram;

import java.io.*;
import java.nio.charset.Charset;
import java.time.LocalDateTime;
import java.util.*;
import java.util.zip.*;
import java.math.BigDecimal;

/**
 * Compatibility layer over System.Xml. The former hand‑written XML serializer
 * (Aspose.Foundation\Xml) was replaced by System.Xml.XmlTextWriter. This class
 * keeps only the domain‑specific helpers (typed attributes with default value
 * skipping, SaveValue overloads and the OOXML "_xHHHH_" character escaping)
 * that System.Xml does not provide. All XML serialization is done by System.Xml.
 */
class XmlTextWriter extends XmlTextWriterBase {

    private boolean _encodeMSChar = false;
    private static byte[] charProperties = new byte[65536];
    static final int MAX_LEVEL = 0x180; // 43876
    private String[] _elements = new String[MAX_LEVEL];
    private int _level;

    XmlTextWriter(OutputStream stream, Charset encoding, boolean isDoubleQuote) {
        super(stream, encoding);
        setQuoteChar(isDoubleQuote ? '"' : '\'');
        init();
    }

    XmlTextWriter(OutputStream stream, Charset encoding) {
        super(stream, encoding);
        init();
    }

    /**
     * Constructs a writer that writes into our compat Stream (System.IO.Stream mapping).
     * Closing the writer also closes the stream, which is what finalizes a zip entry
     * when the stream is a ZipArchiveEntry stream (same as closing a .NET entry stream).
     */
    XmlTextWriter(Stream stream, Charset encoding, boolean isDoubleQuote) {
        super(closingStreamOutputStream(stream), encoding);
        setQuoteChar(isDoubleQuote ? '"' : '\'');
        init();
    }

    private static OutputStream closingStreamOutputStream(final Stream stream) {
        final OutputStream inner = stream.toOutputStream();
        return new OutputStream() {
            @Override
            public void write(int b) {
                try {
                    inner.write(b);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void write(byte[] b, int off, int len) {
                try {
                    inner.write(b, off, len);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            @Override
            public void flush() throws IOException {
                inner.flush();
            }

            @Override
            public void close() throws IOException {
                inner.flush();
                stream.close();
            }
        };
    }

    XmlTextWriter(String filename, Charset encoding) {
        super(filename, encoding);
        init();
    }

    void writeAttribute(String attr, Guid value) {
        if (value.equals(Guid.EMPTY))
            return;
        writeAttributeString(attr, MiscUtils.guidToString(value));
    }

    void writeBoolAttribute(String attr, int value) {
        if (value == ShareConst.BOOL_DEFAULT)
            return;
        writeAttributeString(attr, value == BOOL.FALSE ? "0" : "1");
    }

    void writeAttribute(String attr, int value) {
        if (value == ShareConst.INT_DEFAULT)
            return;
        writeAttributeString(attr, XMLMapperHelper.cvtToString(value));
    }

    void writeAttribute(String attr, long value) {
        if (value == ShareConst.LONG_DEFAULT)
            return;
        writeAttributeString(attr, XMLMapperHelper.cvtToString(value));
    }

    void writeAttribute(String attr, double value) {
        if (value == ShareConst.DOUBLE_DEFAULT)
            return;
        writeAttributeString(attr, XMLMapperHelper.cvtToString(value));
    }

    void writeAttributeDate(String attr, java.util.Date date) {
        if (date.equals(ShareConst.DATE_DEFAULT))
            return;
        writeAttributeString(attr, MiscUtils.dateToIsoString(date));
    }

    void writeAttributeString(String localName, String value) {
        if (value == null || value.length() == 0)
            return;
        String p = null;
        String ln = localName;
        int idx = localName.indexOf(':');
        if (idx != -1) {
            p = localName.substring(0, idx);
            ln = localName.substring(idx + 1);
        }
        super.writeStartAttribute(p, ln, null);
        writeText(value, true);
        super.writeEndAttribute();
    }

    void writeAttributeString(String localName, String ns, String value) {
        if (value == null || value.length() == 0)
            return;
        super.writeStartAttribute(null, localName, ns);
        writeText(value, true);
        super.writeEndAttribute();
    }

    void writeAttributeString(String prefix, String localName, String ns, String value) {
        if (value == null || value.length() == 0)
            return;
        super.writeStartAttribute(prefix, localName, ns);
        writeText(value, true);
        super.writeEndAttribute();
    }

    void writeAttributeString(String prefix, String localName, String ns, String value, boolean convert) {
        if (value == null || value.length() == 0)
            return;
        super.writeStartAttribute(prefix, localName, ns);
        // convert == false: caller passes pre-encoded text, write it verbatim.
        if (convert)
            writeText(value, true);
        else
            super.writeRaw(value);
        super.writeEndAttribute();
    }

    void writeElementValue(String element, byte[] value) {
        if (value == null)
            return;
        String base64 = MiscUtils.byteArrayToBase64(value);
        writeElementString(element, base64);
    }

    void writeElementValue(String localName, double value) {
        if (value == ShareConst.DOUBLE_DEFAULT)
            return;
        writeElementString(localName, MiscUtils.doubleToString(value));
    }

    void writeElementValue(String localName, int value) {
        if (value == ShareConst.INT_DEFAULT)
            return;
        writeElementString(localName, XMLMapperHelper.cvtToString(value));
    }

    void writeElementBool(String localName, int value) {
        if (value == ShareConst.BOOL_DEFAULT)
            return;
        writeElementString(localName, value == BOOL.FALSE ? "0" : "1");
    }

    void writeElementString(String localName, String value) {
        writeElementString(null, localName, null, value, true);
    }

    void writeElementString(String prefix, String localName, String ns, String value, boolean convert) {
        writeStartElement(prefix, localName, ns);
        if (value != null && value.length() > 0) {
            if (convert)
                writeText(value, false);
            else
                super.writeRaw(value);
        }
        writeEndElement();
    }

    public void writeStartElement(String localName) {
        writeStartElement(null, localName, null);
    }

    // C# XmlTextWriter.WriteStartElement(string localName, string ns) – second
    // parameter is the namespace, not a prefix (callers pass "cp:lastPrinted", null).
    public void writeStartElement(String localName, String ns) {
        writeStartElement(null, localName, ns);
    }

    @Override
    public void writeStartElement(String prefix, String localName, String ns) {
        pushElementName(prefix == null ? localName : prefix + ":" + localName);
        super.writeStartElement(prefix, localName, ns);
    }

    @Override
    public void writeEndElement() {
        popElementName();
        super.writeEndElement();
    }

    @Override
    public void writeFullEndElement() {
        popElementName();
        super.writeFullEndElement();
    }

    @Override
    public void writeStartDocument(boolean standalone) {
        // Replicate the exact declarations written by the former serializer.
        if (standalone)
            super.writeRaw("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>");
        else
            super.writeRaw("<?xml version='1.0' encoding='utf-8' ?>");
    }

    @Override
    public void writeEndDocument() {
        // The declaration is written raw by WriteStartDocument, therefore System.Xml does not
        // track a started document. The former serializer allowed WriteEndDocument to be called
        // in that case; there is nothing to finalize then.
        try {
            super.writeEndDocument();
        } catch (ArgumentException e) {
            // ignored
        }
    }

    void writeString(String text) {
        writeText(text, false);
    }

    @Override
    public void writeRaw(String data) {
        super.writeRaw(encodeInvalidXmlChars(data));
    }

    public void writeProcessingInstruction(String name, String text) {
        super.writeProcessingInstruction(name, text);
    }

    // ---------- SaveValue overloads ----------
    void saveValue(String element, UnitFormulaErr ufe, int value) {
        if (value == ShareConst.INT_DEFAULT && ufe.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        if (value == ShareConst.INT_DEFAULT && VsdxConst.THEMEVAL.equals(ufe.getF())) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttribute(VsdxConst.V, value);
        }
        saveValue(ufe);
        writeEndElement();
    }

    void saveValue(String element, UnitFormulaErr ufe, String value) {
        if (value.equals(ShareConst.EMPTY) && ufe.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        writeAttributeString(VsdxConst.V, value);
        saveValue(ufe);
        writeEndElement();
    }

    void saveValue(String element, BoolValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        if (b.isThemed()) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeBoolAttribute(VsdxConst.V, b.getValue());
        }
        writeEndElement();
    }

    void saveValue(String element, ColorValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        if (b.isThemed()) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttributeString(VsdxConst.V, b.getValue());
        }
        writeEndElement();
    }

    void saveValue(String element, Value v) {
        if (v.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(v.getUfev());
        if (!MiscUtils.emptyOrNull(v.getUfev().getV()) && MiscUtils.emptyOrNull(v.getVal())) {
            writeAttributeString(VsdxConst.V, v.getUfev().getV());
        }
        writeAttributeString(VsdxConst.V, v.getVal());
        writeEndElement();
    }

    void saveValue(String element, DoubleValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);

        // for Diagramnet-51270
        if (b.isThemed() || (b.getUfe() != null && VsdxConst.THEMEVAL.equals(b.getUfe().getF())
                && (b.getValue() == ShareConst.DOUBLE_DEFAULT))) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttribute(VsdxConst.V, b.getValue());
        }
        saveValue(b.getUfe());
        writeEndElement();
    }

    void saveValue(String element, IntValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        if (b.isThemed()
                || (VsdxConst.THEMEVAL.equals(b.getUfe().getF()) && (b.getValue() == ShareConst.INT_DEFAULT))) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttribute(VsdxConst.V, b.getValue());
        }
        writeEndElement();
    }

    void saveValue(String element, String b) {
        if (b.length() == 0)
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        writeAttributeString(VsdxConst.V, b);
        writeEndElement();
    }

    void saveValue(String element, StrValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        writeAttributeString(VsdxConst.V, b.getValue());
        writeEndElement();
    }

    void saveValue(String element, DateValue b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());

        writeAttributeString(VsdxConst.V, MiscUtils.dateToIsoString(b.getValue()));

        writeEndElement();
    }

    void saveValue(String element, ArrowSize b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        if (b.isThemed()) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttribute(VsdxConst.V, (int) b.getValue());
        }
        writeEndElement();
    }

    void saveValue(String element, LinePattern b) {
        if (b.isDefault())
            return;
        writeStartElement(VsdxConst.CELL);
        writeAttributeString(VsdxConst.N, element);
        saveValue(b.getUfe());
        if (b.isThemed()) {
            writeAttributeString(VsdxConst.V, VsdxConst.THEMED);
        } else {
            writeAttribute(VsdxConst.V, (int) b.getValue());
        }
        writeEndElement();
    }

    void saveValue(UnitFormulaErr ufe) {
        if (ufe == null) {
            return;
        }
        String unit = MiscUtils.stringFromMeasure(ufe.getUnit());
        if (!MiscUtils.emptyOrNull(unit)) {
            writeAttributeString(VsdxConst.U, MiscUtils.stringFromMeasure(ufe.getUnit()));
        }
        if (!MiscUtils.emptyOrNull(ufe.getF())) {
            writeAttributeString(DGConst.F, ufe.getF());
        }
        if (!MiscUtils.emptyOrNull(ufe.getErr())) {
            writeAttributeString(VsdxConst.E, ufe.getErr());
        }
    }

    // Property EncodeMSChar
    boolean isEncodeMSChar() {
        return _encodeMSChar;
    }

    void setEncodeMSChar(boolean value) {
        _encodeMSChar = value;
    }

    // ---------- Private helper methods ----------
    private void init() {
        if (charProperties[0x61] == 0) { // char 'a' should not be encoded
            synchronized (charProperties) {
                if (charProperties[0x61] == 0) {
                    byte[] c = PalResourceUtil.getXmlCharType();
                    System.arraycopy(c, 0, charProperties, 0, c.length);
                }
            }
        }
    }

    private void pushElementName(String name) {
        _elements[_level++] = name;
    }

    private String popElementName() {
        if (_level > 0)
            return _elements[--_level];
        return null;
    }

    private static String encodeInvalidXmlChars(String text) {
        if (text == null || text.length() == 0)
            return text;

        StringBuilder sb = null;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isHighSurrogate(ch) && i + 1 < text.length()
                    && Character.isLowSurrogate(text.charAt(i + 1))) {
                // Valid surrogate pair, keep it as is.
                if (sb != null) {
                    sb.append(ch);
                    sb.append(text.charAt(i + 1));
                }
                i++;
                continue;
            }
            if (isValidXmlChar(ch)) {
                if (sb != null)
                    sb.append(ch);
                continue;
            }
            if (sb == null) {
                sb = new StringBuilder(text.length() + 16);
                sb.append(text, 0, i);
            }
            sb.append("_x");
            sb.append(PalFormatter.intToStrX4(ch));
            sb.append('_');
        }
        return sb == null ? text : sb.toString();
    }

    private static boolean isValidXmlChar(char c) {
        return ((c == 0x0009) ||
                (c == 0x000a) ||
                (c == 0x000d) ||
                ((c >= 0x0020) && (c <= 0xd7ff)) ||
                ((c >= 0xe000) && (c <= 0xfffd)));
    }

    private String encodeAttrValue(String val) {
        return encodeTextToString(val, true, false);
    }

    private String encodeTextToString(String val, boolean isAttr, boolean convertedAmp) {
        if (val == null || val.length() == 0)
            return val;

        StringBuilder sb = new StringBuilder(val.length() + 8);
        writeTextCore(val, isAttr, convertedAmp, sb);
        return sb.toString();
    }

    private void writeText(String val, boolean isAttr) {
        writeText(val, isAttr, false);
    }

    private void writeText(String val, boolean isAttr, boolean convertedAmp) {
        if (val == null || val.length() == 0)
            return;

        StringBuilder sb = new StringBuilder(val.length() + 8);
        writeTextCore(val, isAttr, convertedAmp, sb);
        super.writeRaw(sb.toString());
    }

    private void writeTextCore(String val, boolean isAttr, boolean convertedAmp, StringBuilder sb) {
        char[] chs = val.toCharArray();
        int index = 0;
        char ch = '\0';
        for (int i = 0; i < chs.length; i++) {
            if ((charProperties[ch = chs[i]] & 0x80) != 0) {
                // Pass‑through char. Characters invalid in XML cannot pass through System.Xml.
                if (Character.isHighSurrogate(ch) && i + 1 < chs.length && Character.isLowSurrogate(chs[i + 1])) {
                    // Valid surrogate pair, keep it in the pass‑through chunk.
                    i++;
                    continue;
                }
                if (!isValidXmlChar(ch)) {
                    flushChunk(sb, chs, index, i);
                    sb.append("_x");
                    sb.append(PalFormatter.intToStrX4(ch));
                    sb.append('_');
                    index = i + 1;
                }
                continue;
            }
            switch (ch) {
                case '_':
                    if (_encodeMSChar) {
                        if (i + 6 < chs.length && chs[i + 1] == 'x' && chs[i + 6] == '_') {
                            boolean hexStrFlag = true;
                            for (int j = i + 2; j < i + 6; j++) {
                                char tc = chs[j];
                                if (!isHexChar(tc)) {
                                    hexStrFlag = false;
                                    break;
                                }
                            }
                            if (hexStrFlag) {
                                flushChunk(sb, chs, index, i);
                                sb.append("_x005F_");
                                index = i + 1;
                            }
                        }
                    }
                    break;
                case '\n':
                    if (isAttr) {
                        flushChunk(sb, chs, index, i);
                        if (_encodeMSChar) {
                            sb.append("\n");
                        } else
                            sb.append("&#x000a;");
                        index = i + 1;
                    } else {
                        continue;
                    }
                    break;
                case '\r':
                    if (isAttr) {
                        flushChunk(sb, chs, index, i);
                        if (_encodeMSChar) {
                            sb.append("\r");
                        } else
                            sb.append("&#x000d;");
                        index = i + 1;
                    } else {
                        continue;
                    }
                    break;
                case '"':
                    if (isAttr) {
                        flushChunk(sb, chs, index, i);
                        sb.append(quoteChar == '"' ? "&quot;" : "\"");
                        index = i + 1;
                    }
                    break;
                case '&':
                    if (convertedAmp) {
                        break;
                    }
                    flushChunk(sb, chs, index, i);
                    sb.append("&amp;");
                    index = i + 1;
                    break;
                case '\'':
                    if (isAttr) {
                        flushChunk(sb, chs, index, i);
                        sb.append(quoteChar == '\'' ? "&apos;" : "'");
                        index = i + 1;
                    }
                    break;
                case '<':
                    flushChunk(sb, chs, index, i);
                    sb.append("&lt;");
                    index = i + 1;
                    break;
                case '>':
                    flushChunk(sb, chs, index, i);
                    sb.append("&gt;");
                    index = i + 1;
                    break;
                case ':':
                    if (i == chs.length - 1) {
                        flushChunk(sb, chs, index, i);
                        sb.append("_x");
                        sb.append(PalFormatter.intToStrX4(ch));
                        sb.append('_');
                        index = i + 1;
                    }
                    break;
                default:
                    if ((i + 1 < chs.length) && (ch >= 0xd800) && (ch <= 0xdbff)) {
                        // Surrogate pair.
                        if (_encodeMSChar) {
                            flushChunk(sb, chs, index, i);
                            sb.append("_x");
                            sb.append(PalFormatter.intToStrX4(ch));
                            sb.append('_');
                            i++;
                            sb.append("_x");
                            sb.append(PalFormatter.intToStrX4(chs[i]));
                            sb.append('_');
                            index = i + 1;
                        } else {
                            // Otherwise keep the pair as is in the pass‑through chunk.
                            i++;
                        }
                    } else if (_encodeMSChar) {
                        flushChunk(sb, chs, index, i);
                        sb.append("_x");
                        sb.append(PalFormatter.intToStrX4(ch));
                        sb.append('_');
                        index = i + 1;
                    } else {
                        flushChunk(sb, chs, index, i);
                        sb.append("&#x");
                        sb.append(PalFormatter.intToStrX4(ch));
                        sb.append(';');
                        index = i + 1;
                    }
                    break;
            }
        }
        flushChunk(sb, chs, index, chs.length);
    }

    private static void flushChunk(StringBuilder sb, char[] chs, int from, int to) {
        if (to > from)
            sb.append(chs, from, to - from);
    }

    private static boolean isHexChar(char ch) {
        if (ch >= '0' && ch <= '9')
            return true;
        ch = (char) (ch | 0x20);
        return ch >= 'a' && ch <= 'f';
    }
}




