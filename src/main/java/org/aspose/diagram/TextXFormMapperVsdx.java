package org.aspose.diagram;

/**
 * Mapper for TextXForm class (XML).
 */
class TextXFormMapperVsdx extends VsdxMapper {

    // Private fields
    private TextXForm m_TextXForm;

    // Public constructor
    TextXFormMapperVsdx(TextXForm textXForm, VsdxXmlHelper xmlHelper) {
        super(textXForm.getNode(), xmlHelper);
        this.m_TextXForm = textXForm;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.TextXFormConst.TXT_PIN_X:
                loadTxtPinX();
                break;
            case DGConst.TextXFormConst.TXT_PIN_Y:
                loadTxtPinY();
                break;
            case DGConst.TextXFormConst.TXT_WIDTH:
                loadTxtWidth();
                break;
            case DGConst.TextXFormConst.TXT_HEIGHT:
                loadTxtHeight();
                break;
            case DGConst.TextXFormConst.TXT_LOC_PIN_X:
                loadTxtLocPinX();
                break;
            case DGConst.TextXFormConst.TXT_LOC_PIN_Y:
                loadTxtLocPinY();
                break;
            case DGConst.TextXFormConst.TXT_ANGLE:
                loadTxtAngle();
                break;
            default:
                // No action for other values
                break;
        }
    }


    void loadTxtPinX() {
        loadValue(m_TextXForm.getTxtPinX());
    }

    void loadTxtPinY() {
        loadValue(m_TextXForm.getTxtPinY());
    }

    void loadTxtWidth() {
        loadValue(m_TextXForm.getTxtWidth());
    }

    void loadTxtHeight() {
        loadValue(m_TextXForm.getTxtHeight());
    }

    void loadTxtLocPinX() {
        loadValue(m_TextXForm.getTxtLocPinX());
    }

    void loadTxtLocPinY() {
        loadValue(m_TextXForm.getTxtLocPinY());
    }

    void loadTxtAngle() {
        loadValue(m_TextXForm.getTxtAngle());
    }

    
}
