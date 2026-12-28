package org.aspose.diagram;

/**
 * Mapper for TextBlock class (Vsdx).
 */
class TextBlockMapperVsdx extends VsdxMapper {

    // Private fields
    private TextBlock m_TextBlock;

    // Public Constructors
    TextBlockMapperVsdx(TextBlock textblock, VsdxXmlHelper xmlHelper) {
        super(textblock.getNode(), xmlHelper);
        this.m_TextBlock = textblock;
    }

    // Protected methods
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.TextBlockConst.LEFT_MARGIN:
                loadLeftMargin();
                break;
            case DGConst.TextBlockConst.RIGHT_MARGIN:
                loadRightMargin();
                break;
            case DGConst.TextBlockConst.TOP_MARGIN:
                loadTopMargin();
                break;
            case DGConst.TextBlockConst.BOTTOM_MARGIN:
                loadBottomMargin();
                break;
            case DGConst.TextBlockConst.VERTICAL_ALIGN:
                loadVerticalAlign();
                break;
            case DGConst.TextBlockConst.TEXT_BKGND:
                loadTextBkgnd();
                break;
            case DGConst.TextBlockConst.DEFAULT_TAB_STOP:
                loadDefaultTabStop();
                break;
            case DGConst.TextBlockConst.TEXT_DIRECTION:
                loadTextDirection();
                break;
            case DGConst.TextBlockConst.TEXT_BKGND_TRANS:
                loadTextBkgndTrans();
                break;
        }
    }

    
    void loadLeftMargin() {
        loadValue(m_TextBlock.getLeftMargin());
    }

    void loadRightMargin() {
        loadValue(m_TextBlock.getRightMargin());
    }

    void loadTopMargin() {
        loadValue(m_TextBlock.getTopMargin());
    }

    void loadBottomMargin() {
        loadValue(m_TextBlock.getBottomMargin());
    }

    void loadVerticalAlign() {
        loadValue(m_TextBlock.getVerticalAlign().getUfe());
        m_TextBlock.getVerticalAlign().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadTextBkgnd() {
        loadValue(m_TextBlock.getTextBkgnd());
    }

    void loadDefaultTabStop() {
        loadValue(m_TextBlock.getDefaultTabStop());
    }

    void loadTextDirection() {
        loadValue(m_TextBlock.getTextDirection().getUfe());
        m_TextBlock.getTextDirection().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadTextBkgndTrans() {
        loadValue(m_TextBlock.getTextBkgndTrans());
    }

    
}
