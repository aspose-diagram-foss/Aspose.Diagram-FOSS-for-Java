package org.aspose.diagram;

/**
 * It is base class for all XML mappers.
 */
abstract class XMLMapper extends Mapper {

    // Private fields
    private XMLHelperR m_XmlHelperR;
    private XMLHelperW m_XmlHelperW;
    private Node m_node;

    // Public constructor
    XMLMapper(Node node, XMLHelper xmlHelper) {
        this.m_node = node;
        init(xmlHelper);
    }

    XMLHelperR getXmlHelperR() {
        return m_XmlHelperR;
    }

    XMLHelperW getXmlHelperW() {
        return m_XmlHelperW;
    }

    Node getNode() {
        return m_node;
    }

    @Override
    void load() {
        try {
            readAttributes();
        } catch (Exception exc) {
            Except.diagramException(
                Resource.getString("elemerr2",
                                   getNode().getNodeName(),
                                   getNode().getPath())
                + ShareConst.PROB
                + exc.getMessage()
            );
        }
        readChildElements();
    }

    @Override
    void save() {
        if (!getNode().isDefault()) {
            getXmlHelperW().writeElementStart(getNode().getNodeName());
            saveAttributes();
            saveChildElements();
            getXmlHelperW().writeElementEnd();
        }
    }

    protected void readAttributes() {
    }

    protected void readChildElements() {
    }

    protected void saveAttributes() {
    }

    protected void saveChildElements() {
    }

    private void init(XMLHelper xmlHelper) {
        if (xmlHelper instanceof XMLHelperR) {
            m_XmlHelperR = (XMLHelperR) xmlHelper;
        }
        if (xmlHelper instanceof XMLHelperW) {
            m_XmlHelperW = (XMLHelperW) xmlHelper;
        }
    }
}
