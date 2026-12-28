package org.aspose.diagram;

import java.io.IOException;

/**
 * Mapper for ConnectorScheme class (Vsdx).
 */
class ConnectorSchemeMapperVsdx extends VsdxMapper {
    // Private fields
    private EffectScheme m_ConnectorScheme;

    // Public Constructors
    ConnectorSchemeMapperVsdx(EffectScheme connectorScheme, VsdxXmlHelper xmlHelper) {
        super(connectorScheme.getNode(), xmlHelper);
        this.m_ConnectorScheme = connectorScheme;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        m_ConnectorScheme.setName(getXmlHelperR().readAttribute(VsdxConst.Themes.NAME, m_ConnectorScheme.getName()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (VsdxConst.Themes.FILL_STYLE_LST.equals(element.getValue())) {
                loadFillStyleLst();
            } else if (VsdxConst.Themes.LINE_STYLE_LST.equals(element.getValue())) {
                loadLineStyleLst();
            } else if (VsdxConst.Themes.EFFECT_STYLE_LST.equals(element.getValue())) {
                loadEffectStyleLst();
            } else if (VsdxConst.Themes.BG_FILL_STYLE_LST.equals(element.getValue())) {
                loadBgFillStyleLst();
            }
        }
    }

    // Load methods
    void loadFillStyleLst() throws Exception {
        new FillStyleLstMapperVsdx(m_ConnectorScheme.getFillStyleLst(), getXmlHelperR()).load();
    }

    void loadBgFillStyleLst() throws Exception {
        new FillStyleLstMapperVsdx(m_ConnectorScheme.getBgFillStyleLst(), getXmlHelperR()).load();
    }

    void loadLineStyleLst() throws Exception {
        new LineStyleLstMapperVsdx(m_ConnectorScheme.getLineStyleLst(), getXmlHelperR()).load();
    }

    void loadEffectStyleLst() throws Exception {
        new EffectStyleLstMapperVsdx(m_ConnectorScheme.getEffectStyleLst(), getXmlHelperR()).load();
    }
}
