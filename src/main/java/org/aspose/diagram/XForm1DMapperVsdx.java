package org.aspose.diagram;

/**
 * Mapper for XForm1DMapperXML class (Vsdx).
 */
class XForm1DMapperVsdx extends VsdxMapper {

    // Private fields
    private XForm1D m_XForm1D;

    // Public Constructors
    XForm1DMapperVsdx(XForm1D xForm1D, VsdxXmlHelper xmlHelper) {
        super(xForm1D.getNode(), xmlHelper);
        this.m_XForm1D = xForm1D;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.XForm1DConst.BEGIN_X:
                loadBeginX();
                break;
            case DGConst.XForm1DConst.BEGIN_Y:
                loadBeginY();
                break;
            case DGConst.XForm1DConst.END_X:
                loadEndX();
                break;
            case DGConst.XForm1DConst.END_Y:
                loadEndY();
                break;
        }
    }


    void loadBeginX() {
        loadValue(this.m_XForm1D.getBeginX());
    }

    void loadBeginY() {
        loadValue(this.m_XForm1D.getBeginY());
    }

    void loadEndX() {
        loadValue(this.m_XForm1D.getEndX());
    }

    void loadEndY() {
        loadValue(this.m_XForm1D.getEndY());
    }

    
}
