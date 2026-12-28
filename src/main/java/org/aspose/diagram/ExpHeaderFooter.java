package org.aspose.diagram;

/**
 * C# internal helper class; package-private in Java.
 */
class ExpHeaderFooter {
    private HeaderFooter m_HeaderFooter;
    private XmlTextWriter m_writer;

    ExpHeaderFooter(HeaderFooter hf, XmlTextWriter writer) {
        this.m_HeaderFooter = hf;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DiagramConst.HEADER_FOOTER);
        m_writer.writeAttributeString(HeaderFooterConst.HEADER_FOOTER_COLOR,
                MiscUtils.colorToString(m_HeaderFooter.getHeaderFooterColor()));
        writeHeaderFooterFont();
        writeHeaderMargin();
        writeFooterMargin();
        writeHeaderLeft();
        writeHeaderCenter();
        writeHeaderRight();
        writeFooterLeft();
        writeFooterCenter();
        writeFooterRight();
        m_writer.writeEndElement();
    }

    void writeHeaderFooterFont() {
        m_writer.writeStartElement(HeaderFooterConst.HEADER_FOOTER_FONT);

        HeaderFooterFont hff = m_HeaderFooter.getHeaderFooterFont();
        m_writer.writeAttribute(HeaderFooterConst.HEIGHT, hff.getHeight());
        m_writer.writeAttribute(HeaderFooterConst.WIDTH, hff.getWidth());
        m_writer.writeAttribute(HeaderFooterConst.ESCAPEMENT, hff.getEscapement());
        m_writer.writeAttribute(HeaderFooterConst.ORIENTATION, hff.getOrientation());
        m_writer.writeAttribute(HeaderFooterConst.WEIGHT, hff.getWeight());
        m_writer.writeBoolAttribute(HeaderFooterConst.ITALIC, hff.getItalic());
        m_writer.writeBoolAttribute(HeaderFooterConst.UNDERLINE, hff.getUnderline());
        m_writer.writeBoolAttribute(HeaderFooterConst.STRIKE_OUT, hff.getStrikeOut());
        m_writer.writeAttribute(HeaderFooterConst.CHAR_SET, hff.getCharSet());
        m_writer.writeAttribute(HeaderFooterConst.OUT_PRECISION, hff.getOutPrecision());
        m_writer.writeAttribute(HeaderFooterConst.CLIP_PRECISION, hff.getClipPrecision());
        m_writer.writeAttribute(HeaderFooterConst.QUALITY, hff.getQuality());
        m_writer.writeAttribute(HeaderFooterConst.PITCH_AND_FAMILY, hff.getPitchAndFamily());
        m_writer.writeAttributeString(HeaderFooterConst.FACE_NAME, hff.getFaceName());

        m_writer.writeEndElement();
    }

    void writeHeaderMargin() {
        m_writer.writeStartElement(HeaderFooterConst.HEADER_MARGIN);
        m_writer.writeAttributeString(HeaderFooterConst.UNIT,
                MiscUtils.stringFromMeasure(m_HeaderFooter.getHeaderMargin().getUnit()));
        m_writer.writeString(MiscUtils.doubleToString(m_HeaderFooter.getHeaderMargin().getValue()));
        m_writer.writeEndElement();
    }

    void writeFooterMargin() {
        m_writer.writeStartElement(HeaderFooterConst.FOOTER_MARGIN);
        m_writer.writeAttributeString(HeaderFooterConst.UNIT,
                MiscUtils.stringFromMeasure(m_HeaderFooter.getFooterMargin().getUnit()));
        m_writer.writeString(MiscUtils.doubleToString(m_HeaderFooter.getFooterMargin().getValue()));
        m_writer.writeEndElement();
    }

    void writeHeaderLeft() {
        m_writer.writeElementString(HeaderFooterConst.HEADER_LEFT, m_HeaderFooter.getHeaderLeft());
    }

    void writeHeaderCenter() {
        m_writer.writeElementString(HeaderFooterConst.HEADER_CENTER, m_HeaderFooter.getHeaderCenter());
    }

    void writeHeaderRight() {
        m_writer.writeElementString(HeaderFooterConst.HEADER_RIGHT, m_HeaderFooter.getHeaderRight());
    }

    void writeFooterLeft() {
        m_writer.writeElementString(HeaderFooterConst.FOOTER_LEFT, m_HeaderFooter.getFooterLeft());
    }

    void writeFooterCenter() {
        m_writer.writeElementString(HeaderFooterConst.FOOTER_CENTER, m_HeaderFooter.getFooterCenter());
    }

    void writeFooterRight() {
        m_writer.writeElementString(HeaderFooterConst.FOOTER_RIGHT, m_HeaderFooter.getFooterRight());
    }
}
