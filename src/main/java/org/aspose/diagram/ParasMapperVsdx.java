package org.aspose.diagram;

/**
 * Mapper for Para class (Vsdx).
 */
class ParasMapperVsdx extends VsdxMapperSection {

    // Private fields
    private ParaCollection m_Paras;
    private Para m_Para;
    private Diagram m_Diagram;

    // Public constructor
    ParasMapperVsdx(Node parentNode, ParaCollection paras, Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Paras = paras;
        this.m_Diagram = diagram;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newPara();
                    break;
                case DGConst.ParaConst.IND_FIRST:
                    loadIndFirst();
                    break;
                case DGConst.ParaConst.IND_LEFT:
                    loadIndLeft();
                    break;
                case DGConst.ParaConst.IND_RIGHT:
                    loadIndRight();
                    break;
                case DGConst.ParaConst.SP_LINE:
                    loadSpLine();
                    break;
                case DGConst.ParaConst.SP_BEFORE:
                    loadSpBefore();
                    break;
                case DGConst.ParaConst.SP_AFTER:
                    loadSpAfter();
                    break;
                case DGConst.ParaConst.HORZ_ALIGN:
                    loadHorzAlign();
                    break;
                case DGConst.ParaConst.BULLET:
                    loadBullet();
                    break;
                case DGConst.ParaConst.BULLET_STR:
                    loadBulletStr();
                    break;
                case DGConst.ParaConst.BULLET_FONT:
                    loadBulletFont();
                    break;
                case DGConst.ParaConst.LOCALIZE_BULLET_FONT:
                    loadLocalizeBulletFont();
                    break;
                case DGConst.ParaConst.BULLET_FONT_SIZE:
                    loadBulletFontSize();
                    break;
                case DGConst.ParaConst.TEXT_POS_AFTER_BULLET:
                    loadTextPosAfterBullet();
                    break;
                case DGConst.ParaConst.FLAGS:
                    loadFlags();
                    break;
                default:
                    // unknown element – ignore
                    break;
            }
        }
    }

    // Private methods – Load

    void newPara() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);

        if (m_Paras.isExist(ix)) {
            m_Para = m_Paras.get(ix);
        } else {
            m_Para = new Para(getNode());
            m_Para.setIX(ix);
            m_Paras.add(m_Para);
        }
    }

    void loadIndFirst() {
        loadValue(m_Para.getIndFirst());
    }

    void loadIndLeft() {
        loadValue(m_Para.getIndLeft());
    }

    void loadIndRight() {
        loadValue(m_Para.getIndRight());
    }

    void loadSpLine() {
        loadValue(m_Para.getSpLine());
    }

    void loadSpBefore() {
        loadValue(m_Para.getSpBefore());
    }

    void loadSpAfter() {
        loadValue(m_Para.getSpAfter());
    }

    void loadHorzAlign() {
        loadValue(m_Para.getHorzAlign().getUfe());
        m_Para.getHorzAlign().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadBullet() {
        loadValue(m_Para.getBullet().getUfe());
        m_Para.getBullet().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadBulletStr() {
        loadValue(m_Para.getBulletStr());
    }

    void loadBulletFont() {
        loadValue(m_Para.getBulletFont().getUfe());
        StrValue strFont = new StrValue("");
        loadValue(strFont);
        if (VsdxUtils.isInt(strFont.getValue())) {
            m_Para.getBulletFont().setValue(Integer.parseInt(strFont.getValue()));
        } else {
            Font font = null;
            if (strFont.getValue().length() > 0) {
                font = m_Diagram.getFonts().getFontByName(strFont.getValue());
            }
            int newVal = (font != null) ? font.getID() : m_Para.getBulletFont().getValue();
            m_Para.getBulletFont().setValue(newVal);
        }
    }

    void loadLocalizeBulletFont() {
        loadValue(m_Para.getLocalizeBulletFont().getUfe());
        m_Para.getLocalizeBulletFont().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadBulletFontSize() {
        loadValue(m_Para.getBulletFontSize());
    }

    void loadTextPosAfterBullet() {
        loadValue(m_Para.getTextPosAfterBullet());
    }

    void loadFlags() {
        loadValue(m_Para.getFlags());
    }


}
