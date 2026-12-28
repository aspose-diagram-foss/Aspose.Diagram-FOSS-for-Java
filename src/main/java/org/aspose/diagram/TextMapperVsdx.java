package org.aspose.diagram;

/**
 * Mapper for Text class (XML).
 */
class TextMapperVsdx extends VsdxMapper {

    // Private fields
    private Text m_Text;
    private Shape m_Shape;

    /**
     * Mapper for Text class (XML).
     *
     * @param shape     the shape containing the text
     * @param xmlHelper the XML helper
     */
    TextMapperVsdx(Shape shape, VsdxXmlHelper xmlHelper) {
        super(shape.getText().getNode(), xmlHelper);
        this.m_Text = shape.getText();
        this.m_Shape = shape;
    }

    /**
     * We read here the following data:
     * <Text><cp IX="0"/><pp IX="0"/><tp IX="0"/>This character run is formatted as 10 point bold text, while<cp IX="1"/> this character run is formatted as 12 point italic text.</Text>
     */
    @Override
    protected void readChildElements() {
        NullableString textOrElement = new NullableString();
        textOrElement.setValue("");
        NullableBool isText = new NullableBool();
        isText.setValue(false);
        getXmlHelperR().setReadWhitespace(true);
        while (getXmlHelperR().readTextOrElement(isText, textOrElement, m_Text.getNode().getNodeName())) {
            try {
                if (isText.isValue()) {
                    m_Text.getValue().add(new Txt(textOrElement.getValue()));
                } else { // element
                    switch (textOrElement.getValue()) {
                        case DGConst.TextConst.CP:
                            loadCp();
                            break;
                        case DGConst.TextConst.PP:
                            loadPp();
                            break;
                        case DGConst.TextConst.TP:
                            loadTp();
                            break;
                        case DGConst.TextConst.FLD:
                            loadFld();
                            break;
                    }
                }
            } catch (Exception exc) {
                Except.diagramException(
                        Resource.getString("elemerr2", textOrElement.getValue(), m_Text.getNode().getPath())
                                + exc.getMessage());
                getXmlHelperR().setReadWhitespace(false);
            }
        }
        getXmlHelperR().setReadWhitespace(false);
    }

    void loadCp() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (ix != ShareConst.INT_DEFAULT) {
            m_Text.getValue().add(new Cp(ix));
        }
    }

    void loadPp() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (ix != ShareConst.INT_DEFAULT) {
            m_Text.getValue().add(new Pp(ix));
        }
    }

    void loadTp() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (ix != ShareConst.INT_DEFAULT) {
            m_Text.getValue().add(new Tp(ix));
        }
    }

    void loadFld() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (ix != ShareConst.INT_DEFAULT) {
            m_Text.getValue().add(new Fld(ix, m_Shape));
        }

        /*
        <Text>
        <cp IX="0"/>
        <fld IX="0">Office</fld>
        <fld IX="1"/>
        <fld IX="2">100 sq. ft.</fld>
        <fld IX="3"/>
        </Text>
        */
        // we should differ Txt from fld. Office is not Txt.
        NullableString textOrElement = new NullableString();
        textOrElement.setValue("");
        NullableBool isText = new NullableBool();
        getXmlHelperR().readTextOrElement(isText, textOrElement, DGConst.TextConst.FLD);
    }
}
