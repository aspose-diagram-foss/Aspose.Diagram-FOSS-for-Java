package org.aspose.diagram;

/**
 * Contains the gamma, brightness, contrast, blur, sharpen, denoise, and transparency values for a bitmap.
 */
public class Image {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_Gamma = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Contrast = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Brightness = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Sharpen = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Blur = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Denoise = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Transparency = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    Image(Node parent) {
        m_Node = new ImageNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ImageConst.IMAGE;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_Gamma.isDefault() &&
               m_Contrast.isDefault() &&
               m_Brightness.isDefault() &&
               m_Sharpen.isDefault() &&
               m_Blur.isDefault() &&
               m_Denoise.isDefault() &&
               m_Transparency.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Adjusts or corrects the intensity of an image for a particular output device, such as a monitor or scanner. The default value is 1 (no correction.
     *
     * @return adjusts or corrects the intensity of an image for a particular output device, such as a monitor or scanner. The default value is 1 (no correction.
     */
    public DoubleValue getGamma() {
        return m_Gamma;
    }

    /**
     * Specifies the contrast of a bitmap image. The Contrast element contains a value between 0 and 1.
     *
     * @return the contrast of a bitmap image. The Contrast element contains a value between 0 and 1.
     */
    public DoubleValue getContrast() {
        return m_Contrast;
    }

    /**
     * Adjusts the brightness of a bitmap image. The Brightness element contains a value between 0 and 1; the default value is 0.5.
     *
     * @return adjusts the brightness of a bitmap image. The Brightness element contains a value between 0 and 1; the default value is 0.5.
     */
    public DoubleValue getBrightness() {
        return m_Brightness;
    }

    /**
     * Specifies the amount to sharpen a bitmap image. Sharpening an image focuses it by increasing the contrast of adjacent pixels.
     *
     * @return the amount to sharpen a bitmap image. Sharpening an image focuses it by increasing the contrast of adjacent pixels.
     */
    public DoubleValue getSharpen() {
        return m_Sharpen;
    }

    /**
     * Blurs or softens a bitmap image. The Blur element contains a value between 0 and 1; the default value is 0.
     *
     * @return blurs or softens a bitmap image. The Blur element contains a value between 0 and 1; the default value is 0.
     */
    public DoubleValue getBlur() {
        return m_Blur;
    }

    /**
     * Removes noise (pixels that have randomly distributed color levels) from a bitmap image.
     *
     * @return removes noise (pixels that have randomly distributed color levels) from a bitmap image.
     */
    public DoubleValue getDenoise() {
        return m_Denoise;
    }

    /**
     * Specifies the transparency level for a layer color, from 0 (opaque) to 1 (completely transparent).
     *
     * @return the transparency level for a layer color, from 0 (opaque) to 1 (completely transparent).
     */
    public DoubleValue getTransparency() {
        return m_Transparency;
    }

    /**
     * Internal class ImageNode extending Node.
     */
    static class ImageNode extends Node {
        // Private field
        private Image m_obj;

        // Constructor with parent node
        ImageNode(Image obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        // Constructor without parent node
        ImageNode(Image obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
