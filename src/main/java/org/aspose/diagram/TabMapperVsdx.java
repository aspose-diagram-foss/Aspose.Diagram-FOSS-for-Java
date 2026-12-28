package org.aspose.diagram;

/**
 * Mapper for Tab class (XML).
 */
class TabMapperVsdx extends VsdxMapperSection {

    // Private fields
    private TabCollection m_tabs;
    private Tab m_Tab;
    private int m_posCount = 0;
    private int m_aliCount = 0;

    /**
     * Public constructor.
     *
     * @param tabs      TabCollection instance
     * @param xmlHelper VsdxXmlHelper instance
     */
    TabMapperVsdx(TabCollection tabs, VsdxXmlHelper xmlHelper) {
        super(tabs.getNode(), xmlHelper);
        this.m_tabs = tabs;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
            try {
                if (element.getValue().startsWith(DGConst.TabsConst.POSITION)) {
                    loadPositions();
                } else if (element.getValue().startsWith(DGConst.TabsConst.ALIGNMENT)) {
                    loadAlignments();
                } else if (element.getValue().startsWith(DGConst.TabsConst.LEADER)) {
                    loadLeader();
                }
            } catch (Exception exc) {
                Except.diagramException(
                        Resource.getString("elemerr2", element.getValue(), getNode().getPath())
                                + ShareConst.PROB + exc.getMessage());
            }
        }
    }

    @Override
    protected void readAttributes() {

    }

    // Private methods

    private void loadPositions() {
        m_Tab = new Tab(m_tabs.getNode());
        m_tabs.add(m_Tab); // IX?
        m_Tab.setIX(m_posCount);
        DoubleValue m_Position = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        loadValue(m_Position);
        m_Tab.setPosition(m_Position);
        m_posCount++;
    }

    private void loadAlignments() {
        Alignment m_Alignment = new Alignment(AlignmentValue.UNDEFINED);
        loadValue(m_Alignment.getUfe());
        m_Alignment.setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
        m_Tab.setAlignment(m_Alignment);
    }

    private void loadLeader() {
        loadValue(m_Tab.getLeader());
    }
}
