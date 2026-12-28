package org.aspose.diagram;

/**
 */
class ExpPara {
    private Para m_para;
    private XmlTextWriter m_writer;

    ExpPara(Para para, XmlTextWriter writer) {
        this.m_para = para;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_para.getIX());

        writeIndFirst();
        writeIndLeft();
        writeIndRight();
        writeSpLine();
        writeIndSpBefore();
        writeHorzAlign();
        writeSpAfter();
        writeBullet();
        writeBulletStr();
        writeBulletFont();
        writeBulletFontSize();
        writeLocalizeBulletFont();
        writeTextPosAfterBullet();
        writeFlags();

        m_writer.writeEndElement();
    }

    void writeIndFirst() {
        m_writer.saveValue(DGConst.ParaConst.IND_FIRST, m_para.getIndFirst());
    }

    void writeIndLeft() {
        m_writer.saveValue(DGConst.ParaConst.IND_LEFT, m_para.getIndLeft());
    }

    void writeIndRight() {
        m_writer.saveValue(DGConst.ParaConst.IND_RIGHT, m_para.getIndRight());
    }

    void writeSpLine() {
        m_writer.saveValue(DGConst.ParaConst.SP_LINE, m_para.getSpLine());
    }

    void writeIndSpBefore() {
        m_writer.saveValue(DGConst.ParaConst.SP_BEFORE, m_para.getSpBefore());
    }

    void writeSpAfter() {
        m_writer.saveValue(DGConst.ParaConst.SP_AFTER, m_para.getSpAfter());
    }

    void writeHorzAlign() {
        // Assuming HorzAlign has fields Ufe and a property Value
        m_writer.saveValue(DGConst.ParaConst.HORZ_ALIGN,
                m_para.getHorzAlign().getUfe(),
                (int) m_para.getHorzAlign().getValue());
    }

    void writeBullet() {
        // Assuming Bullet has fields Ufe and a property Value
        m_writer.saveValue(DGConst.ParaConst.BULLET,
                m_para.getBullet().getUfe(),
                (int) m_para.getBullet().getValue());
    }

    void writeBulletStr() {
        m_writer.saveValue(DGConst.ParaConst.BULLET_STR, m_para.getBulletStr());
    }

    void writeBulletFont() {
        m_writer.saveValue(DGConst.ParaConst.BULLET_FONT, m_para.getBulletFont());
    }

    void writeLocalizeBulletFont() {
    }

    void writeBulletFontSize() {
        m_writer.saveValue(DGConst.ParaConst.BULLET_FONT_SIZE, m_para.getBulletFontSize());
    }

    void writeTextPosAfterBullet() {
        m_writer.saveValue(DGConst.ParaConst.TEXT_POS_AFTER_BULLET, m_para.getTextPosAfterBullet());
    }

    void writeFlags() {
        m_writer.saveValue(DGConst.ParaConst.FLAGS, m_para.getFlags());
    }
}
