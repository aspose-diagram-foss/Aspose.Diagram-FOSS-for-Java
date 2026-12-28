package org.aspose.diagram;

/**
 * Mapper for FillPropsMapperVsdx class (Vsdx).
 */
class FillPropsMapperVsdx extends VsdxMapper {
    // Private fields
    private FillProps m_FillProps;

    // Public Constructors
    FillPropsMapperVsdx(FillProps fillProps, VsdxXmlHelper xmlHelper) {
        super(fillProps.getNode(), xmlHelper);
        this.m_FillProps = fillProps;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        this.m_FillProps.setPattern(
                getXmlHelperR().readAttributeInt(VsdxConst.Themes.PATTERN, this.m_FillProps.getPattern()));
    }
}
