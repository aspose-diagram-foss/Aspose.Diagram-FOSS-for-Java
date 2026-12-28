package org.aspose.diagram;

import java.util.Objects;

/**
 * Contains elements for a document's header and footer.
 */
public class HeaderFooter {

    // Private fields
    private Color m_HeaderFooterColor = Color.EMPTY;
    private String m_HeaderLeft = ShareConst.EMPTY;
    private String m_HeaderCenter = ShareConst.EMPTY;
    private String m_HeaderRight = ShareConst.EMPTY;
    private String m_FooterLeft = ShareConst.EMPTY;
    private String m_FooterCenter = ShareConst.EMPTY;
    private String m_FooterRight = ShareConst.EMPTY;
    private HeaderFooterFont m_HeaderFooterFont;
    private Node m_Node;
    private Margin m_HeaderMargin = new Margin(0, MeasureConst.UNDEFINED);
    private Margin m_FooterMargin = new Margin(0, MeasureConst.UNDEFINED);

    /**
     * Specifies the margin of a document's footer.
     *
     * @return the margin of a document's footer.
     */
    public Margin getHeaderMargin() {
        return m_HeaderMargin;
    }

    /**
     * Sets the margin of a document's footer.
     *
     * @param value the new margin of a document's footer.
     */
    public void setHeaderMargin(Margin value) {
        m_HeaderMargin = value;
    }

    /**
     * Specifies the margin of a document's footer.
     *
     * @return the margin of a document's footer.
     */
    public Margin getFooterMargin() {
        return m_FooterMargin;
    }

    /**
     * Sets the margin of a document's footer.
     *
     * @param value the new margin of a document's footer.
     */
    public void setFooterMargin(Margin value) {
        m_FooterMargin = value;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.HEADER_FOOTER;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return Objects.equals(m_HeaderFooterColor, ShareConst.COLOR_DEFAULT) &&
               m_HeaderLeft.equals(ShareConst.EMPTY) &&
               m_HeaderCenter.equals(ShareConst.EMPTY) &&
               m_HeaderRight.equals(ShareConst.EMPTY) &&
               m_FooterLeft.equals(ShareConst.EMPTY) &&
               m_FooterCenter.equals(ShareConst.EMPTY) &&
               m_FooterRight.equals(ShareConst.EMPTY) &&
               m_HeaderFooterFont.isDefault();
    }

    /**
     * The RGB value of the text color for the header and footer.
     *
     * @return the RGB value of the text color for the header and footer.
     */
    public Color getHeaderFooterColor() {
        return m_HeaderFooterColor;
    }

    /**
     * Sets the RGB value of the text color for the header and footer.
     *
     * @param value the new RGB value of the text color for the header and footer.
     */
    public void setHeaderFooterColor(Color value) {
        m_HeaderFooterColor = value;
    }

    /**
     * Contains the text string that appears in the left portion of a document's header.
     *
     * @return the text string that appears in the left portion of a document's header.
     */
    public String getHeaderLeft() {
        return m_HeaderLeft;
    }

    /**
     * Sets the text string that appears in the left portion of a document's header.
     *
     * @param value the new text string that appears in the left portion of a document's header.
     */
    public void setHeaderLeft(String value) {
        m_HeaderLeft = value;
    }

    /**
     * Contains the text string that appears in the center portion of a document's header.
     *
     * @return the text string that appears in the center portion of a document's header.
     */
    public String getHeaderCenter() {
        return m_HeaderCenter;
    }

    /**
     * Sets the text string that appears in the center portion of a document's header.
     *
     * @param value the new text string that appears in the center portion of a document's header.
     */
    public void setHeaderCenter(String value) {
        m_HeaderCenter = value;
    }

    /**
     * Contains the text string that appears in the right portion of a document's header.
     *
     * @return the text string that appears in the right portion of a document's header.
     */
    public String getHeaderRight() {
        return m_HeaderRight;
    }

    /**
     * Sets the text string that appears in the right portion of a document's header.
     *
     * @param value the new text string that appears in the right portion of a document's header.
     */
    public void setHeaderRight(String value) {
        m_HeaderRight = value;
    }

    /**
     * Contains the text string that appears in the left portion of a document's footer.
     *
     * @return the text string that appears in the left portion of a document's footer.
     */
    public String getFooterLeft() {
        return m_FooterLeft;
    }

    /**
     * Sets the text string that appears in the left portion of a document's footer.
     *
     * @param value the new text string that appears in the left portion of a document's footer.
     */
    public void setFooterLeft(String value) {
        m_FooterLeft = value;
    }

    /**
     * Contains the text string that appears in the center portion of a document's footer.
     *
     * @return the text string that appears in the center portion of a document's footer.
     */
    public String getFooterCenter() {
        return m_FooterCenter;
    }

    /**
     * Sets the text string that appears in the center portion of a document's footer.
     *
     * @param value the new text string that appears in the center portion of a document's footer.
     */
    public void setFooterCenter(String value) {
        m_FooterCenter = value;
    }

    /**
     * Contains the text string that appears in the right portion of a document's footer.
     *
     * @return the text string that appears in the right portion of a document's footer.
     */
    public String getFooterRight() {
        return m_FooterRight;
    }

    /**
     * Sets the text string that appears in the right portion of a document's footer.
     *
     * @param value the new text string that appears in the right portion of a document's footer.
     */
    public void setFooterRight(String value) {
        m_FooterRight = value;
    }

    /**
     * Specifies the font used for the header and footer text.
     *
     * @return the font used for the header and footer text.
     */
    public HeaderFooterFont getHeaderFooterFont() {
        return m_HeaderFooterFont;
    }

    HeaderFooter(Node parent) {
        m_Node = new HeaderFooterNode(this, parent);
        m_HeaderFooterFont = new HeaderFooterFont(getNode());
    }

    static class HeaderFooterNode extends Node {

        private HeaderFooter m_obj;

        HeaderFooterNode(HeaderFooter obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        HeaderFooterNode(HeaderFooter obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
