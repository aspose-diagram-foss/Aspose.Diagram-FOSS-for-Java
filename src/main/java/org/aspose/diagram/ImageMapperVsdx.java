package org.aspose.diagram;

/**
 * Mapper for Image class (Vsdx).
 */
class ImageMapperVsdx extends VsdxMapper {

    // Private fields
    private Image m_Image;

    // Public Constructors
    ImageMapperVsdx(Image image, VsdxXmlHelper xmlHelper) {
        super(image.getNode(), xmlHelper);
        this.m_Image = image;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.ImageConst.GAMMA:
                loadGamma();
                break;
            case DGConst.ImageConst.CONTRAST:
                loadContrast();
                break;
            case DGConst.ImageConst.BRIGHTNESS:
                loadBrightness();
                break;
            case DGConst.ImageConst.SHARPEN:
                loadSharpen();
                break;
            case DGConst.ImageConst.BLUR:
                loadBlur();
                break;
            case DGConst.ImageConst.DENOISE:
                loadDenoise();
                break;
            case DGConst.ImageConst.TRANSPARENCY:
                loadTransparency();
                break;
        }
    }

   

    // Load methods
    void loadGamma() {
        loadValue(m_Image.getGamma());
    }

    void loadContrast() {
        loadValue(m_Image.getContrast());
    }

    void loadBrightness() {
        loadValue(m_Image.getBrightness());
    }

    void loadSharpen() {
        loadValue(m_Image.getSharpen());
    }

    void loadBlur() {
        loadValue(m_Image.getBlur());
    }

    void loadDenoise() {
        loadValue(m_Image.getDenoise());
    }

    void loadTransparency() {
        loadValue(m_Image.getTransparency());
    }

    
}
