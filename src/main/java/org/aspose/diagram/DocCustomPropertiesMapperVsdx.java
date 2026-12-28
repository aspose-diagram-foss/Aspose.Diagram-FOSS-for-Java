package org.aspose.diagram;

/**
 * Mapper for Document Custom Properties class (Vsdx).
 */
class DocCustomPropertiesMapperVsdx extends VsdxMapper {

    // Private fields
    private Diagram m_diagram;

    /**
     * Constructor.
     *
     * @param diagram   the diagram instance
     * @param xmlHelper the XML helper
     */
    DocCustomPropertiesMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getDocumentProps().getNode(), xmlHelper);
        this.m_diagram = diagram;
    }

    @Override
    void load() {
        if (getXmlHelperR() != null) {
            try {
                NullableString element = new NullableString();
                element.setValue("");
                if (!getXmlHelperR().readElement(element) || !element.getValue().equals(VsdxConst.DOC_PROPERTIES)) {
                    Except.diagramException(Resource.getString("noexpelem", VsdxConst.DOC_PROPERTIES));
                    // TODO: change VsdxConst.DocProperties
                }

                while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
                    switch (element.getValue()) {
                        case DocPropConst.Vsdx.CUSTOM_PROPERTY:
                            loadCustomProperty();
                            break;
                        
                        default:
                            // No action for other elements
                            break;
                    }
                }

            } finally {
                getXmlHelperR().dispose();
            }
        }
    }

    // -------------------------------------------------------------------------
    // Private methods
    // -------------------------------------------------------------------------

    void loadCustomProperty() {
        String propName = getXmlHelperR().readAttribute(DocPropConst.Vsdx.CUSTOM_PROPERTY_NAME, "");
        if (propName != null && propName.length() > 0) {
            try {
                switch (propName) {
                    case DocPropConst.Vsdx.ALTERNATE_NAMES:
                        loadAlternateNames();
                        break;
                    case DocPropConst.BUILD_NUMBER_CREATED:
                        loadBuildNumberCreated();
                        break;
                    case DocPropConst.BUILD_NUMBER_EDITED:
                        loadBuildNumberEdited();
                        break;
                    case DocPropConst.TIME_EDITED:
                        try {
                            loadTimeEdited();
                            break;
                        } catch (Exception e) {
                            break;
                        }
                    case DocPropConst.Vsdx.IS_METRIC:
                        loadIsMetric();
                        break;
                    default:
                        addCustomProp(propName);
                        break;
                }
            } catch (Exception e) {
                // Swallow exception
            }
        }
    }

    void loadAlternateNames() {
        if (getXmlHelperR().readElement(DocPropConst.Vsdx.STRING)) {
            m_diagram.getDocumentProps().setAlternateNames(getXmlHelperR().readTextValue());
        }
    }

    void loadBuildNumberCreated() {
        if (getXmlHelperR().readElement(DocPropConst.Vsdx.NUMBER)) {
            m_diagram.getDocumentProps().setBuildNumberCreated(MiscUtils.version(getXmlHelperR().readLongValue()));
        }
    }

    void loadBuildNumberEdited() {
        if (getXmlHelperR().readElement(DocPropConst.Vsdx.NUMBER)) {
            m_diagram.getDocumentProps().setBuildNumberEdited(MiscUtils.version(getXmlHelperR().readLongValue()));
        }
    }

    void loadTimeEdited() {
        if (getXmlHelperR().readElement(DocPropConst.Vsdx.DATE)) {
            m_diagram.getDocumentProps().setTimeEdited(
                    getXmlHelperR().readDateTimeUTCValue(m_diagram.getDocumentProps().getTimeEdited()));
        }
    }

    void loadIsMetric() {
        if (getXmlHelperR().readElement(DocPropConst.Vsdx.BOOLEAN)) {
            m_diagram.setMetric(getXmlHelperR().readBoolValue());
        }
    }

    void addCustomProp(String name) {
        CustomProp cp = new CustomProp();
        cp.setName(name);
        NullableString proptype = new NullableString();
        proptype.setValue("");
        if (getXmlHelperR().readElement(proptype)) {
            cp.setPropType(stringToEnum(proptype.getValue()));
            String value = getXmlHelperR().readTextValue();
            setValue(cp, value);
            m_diagram.getDocumentProps().getCustomProps().add(cp);
        }
    }

    int stringToEnum(String proptype) {
        int ret = PropType.STRING;
        switch (proptype) {
            case DocPropConst.Vsdx.STRING:
                ret = PropType.STRING;
                break;
            case DocPropConst.Vsdx.BOOLEAN:
                ret = PropType.BOOL;
                break;
            case DocPropConst.Vsdx.NUMBER:
                ret = PropType.NUMBER;
                break;
            case DocPropConst.Vsdx.DATE:
                ret = PropType.DATE;
                break;
            default:
                
                break;
        }
        return ret;
    }

    void setValue(CustomProp prop, String value) {
        switch (prop.getPropType()) {
            case PropType.STRING:
                prop.getCustomValue().setValueString(value);
                break;
            case PropType.BOOL:
                prop.getCustomValue().setValueBool(VsdxUtils.tryParseStringBoolValue(value));
                break;
            case PropType.NUMBER:
                prop.getCustomValue().setValueNumber(Double.parseDouble(value));
                break;
            case PropType.DATE:
                prop.getCustomValue().setValueDate(DateTime.parseIso(value));
                break;
            default:
                // No action for unknown types
                break;
        }
    }

}
