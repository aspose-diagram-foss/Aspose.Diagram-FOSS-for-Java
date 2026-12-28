package org.aspose.diagram;

/**
 */
class ExpImage {
    private Image m_image;
    private XmlTextWriter m_writer;

    ExpImage(Image image, XmlTextWriter writer) {
        this.m_image = image;
        this.m_writer = writer;
    }

    void write() {
        writeGamma();
        writeContrast();
        writeBrightness();
        writeSharpen();
        writeBlur();
        writeDenoise();
        writeTransparency();
    }

    void writeGamma() {
        m_writer.saveValue(DGConst.ImageConst.GAMMA, m_image.getGamma());
    }

    void writeContrast() {
        m_writer.saveValue(DGConst.ImageConst.CONTRAST, m_image.getContrast());
    }

    void writeBrightness() {
        m_writer.saveValue(DGConst.ImageConst.BRIGHTNESS, m_image.getBrightness());
    }

    void writeSharpen() {
        m_writer.saveValue(DGConst.ImageConst.SHARPEN, m_image.getSharpen());
    }

    void writeBlur() {
        m_writer.saveValue(DGConst.ImageConst.BLUR, m_image.getBlur());
    }

    void writeDenoise() {
        m_writer.saveValue(DGConst.ImageConst.DENOISE, m_image.getDenoise());
    }

    void writeTransparency() {
        m_writer.saveValue(DGConst.ImageConst.TRANSPARENCY, m_image.getTransparency());
    }
}
