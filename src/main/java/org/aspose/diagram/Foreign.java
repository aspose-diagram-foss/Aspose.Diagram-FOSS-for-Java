package org.aspose.diagram;

/**
 * Contains elements specifying the width and height of an object from another program used in a Microsoft Visio document.
 * Also includes elements specifying the distance the object's image is offset within its borders.
 */
public class Foreign {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_ImgOffsetX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ImgOffsetY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ImgWidth = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ImgHeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    Foreign(Node parent) {
        m_Node = new ForeignNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ForeignConst.FOREIGN;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_ImgOffsetX.isDefault() &&
               m_ImgOffsetY.isDefault() &&
               m_ImgWidth.isDefault() &&
               m_ImgHeight.isDefault();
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
     * Determines the distance the object is offset horizontally from the origin of the object's border. The default value is 0; the default formula is F="ImgWidth*0".
     *
     * @return the distance the object is offset horizontally from the origin of the object's border. The default value is 0; the default formula is F="ImgWidth*0".
     */
    public DoubleValue getImgOffsetX() {
        return m_ImgOffsetX;
    }

    /**
     * Determines the distance the object is offset vertically from the origin of the object's border. The default value is 0; the default formula is F="ImgHeight*0".
     *
     * @return the distance the object is offset vertically from the origin of the object's border. The default value is 0; the default formula is F="ImgHeight*0".
     */
    public DoubleValue getImgOffsetY() {
        return m_ImgOffsetY;
    }

    /**
     * Determines the width of the object's image within its border. The default formula is: F="Width*1".
     *
     * @return the width of the object's image within its border. The default formula is: F="Width*1".
     */
    public DoubleValue getImgWidth() {
        return m_ImgWidth;
    }

    /**
     * Determines the height of the object's image within its border. The default formula is: F="Height*1".
     *
     * @return the height of the object's image within its border. The default formula is: F="Height*1".
     */
    public DoubleValue getImgHeight() {
        return m_ImgHeight;
    }

    @Override
    public Object clone() {
        Foreign copy = new Foreign(getNode());
        copy.m_ImgOffsetX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ImgOffsetX = (DoubleValue) this.m_ImgOffsetX.clone();
        copy.m_ImgOffsetY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ImgOffsetY = (DoubleValue) this.m_ImgOffsetY.clone();
        copy.m_ImgWidth = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ImgWidth = (DoubleValue) this.m_ImgWidth.clone();
        copy.m_ImgHeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ImgHeight = (DoubleValue) this.m_ImgHeight.clone();
        copy.setDel(this.getDel());
        return copy;
    }

    /**
     * Internal class ForeignNode – maps C# internal class to a package-private static nested class.
     */
    static class ForeignNode extends Node {
        private Foreign m_obj;

        ForeignNode(Foreign obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        // Overloaded constructor
        ForeignNode(Foreign obj) {
            this(obj, null);
        }

        // Override of IsDefault property
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
