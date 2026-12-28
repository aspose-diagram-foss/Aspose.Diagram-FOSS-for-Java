package org.aspose.diagram;

/**
 * Mapper for ColorEntry class (Vsdx).
 */
class ColorEntryMapperVsdx extends VsdxMapper {

    // Private fields
    private ColorEntry m_ColorEntry;

    // Public Constructors
    ColorEntryMapperVsdx(ColorEntry colorEntry, VsdxXmlHelperR vsdxXmlHelper) {
        super(colorEntry.getNode(), vsdxXmlHelper);
        this.m_ColorEntry = colorEntry;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        m_ColorEntry.setIX(getXmlHelperR().readAttributeInt(DiagramConst.IX, m_ColorEntry.getIX()));
        m_ColorEntry.setColor(MiscUtils.colorFromString(
                getXmlHelperR().readAttribute(DiagramConst.RGB, ShareConst.COLOR_RGB)));
    }

}
