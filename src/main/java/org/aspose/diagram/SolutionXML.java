package org.aspose.diagram;

/**
 * Contains solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
 */
public class SolutionXML implements Cloneable {

    // Private fields
    private String m_Name = "";
    private String m_XmlValue = "";
    private Node m_Node;
    private String m_relId = null;

    /**
     * Constructor.
     *
     * @param name     the name
     * @param xmlValue the XML value
     */
    public SolutionXML(String name, String xmlValue) {
        m_Name = name;
        m_XmlValue = xmlValue;
    }

    /**
     * Constructor.
     */
    public SolutionXML() {
        m_Node = new SolutionXMLNode(this, null);
    }

    SolutionXML(Node parent) {
        m_Node = new SolutionXMLNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.SOLUTION;
    }

    String getRelId() {
        return m_relId;
    }

    void setRelId(String value) {
        m_relId = value;
    }

    /**
     * A unique name to identify the XML data set.
     *
     * @return a unique name to identify the XML data set.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the unique name to identify the XML data set.
     *
     * @param value the new unique name to identify the XML data set.
     */
    public void setName(String value) {
        m_Name = value;
    }

    // Private helper method
    private Diagram getDiagram() {
        if (this.getNode() == null ||
            this.getNode().getParent() == null ||
            this.getNode().getParent().getParent() == null) {
            return null;
        }
        Diagram.DiagramNode diagramNode =
                (Diagram.DiagramNode) this.getNode().getParent().getParent();
        return (Diagram) diagramNode.getObj();
    }

    int getIndex() {
        Diagram dia = getDiagram();
        if (dia == null) {
            return 0;
        } else {
            for (int i = 0; i < dia.getSolutionXMLs().size(); i++) {
                SolutionXML solution = dia.getSolutionXMLs().get(i);
                if (solution == this) {
                    return i;
                }
            }
            return -1;
        }
    }

    /**
     * Contains solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @return solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     */
    public String getXmlValue() {
        return m_XmlValue;
    }

    /**
     * Sets the solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @param value the new xml value.
     */
    public void setXmlValue(String value) {
        m_XmlValue = value;
    }

    boolean isDefault() {
        return m_Name.equals(ShareConst.EMPTY) && m_XmlValue.equals(ShareConst.EMPTY);
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            SolutionXML copy = (SolutionXML) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Node class representing a SolutionXML node in the document tree.
     */
    static class SolutionXMLNode extends Node {
        private SolutionXML m_obj;

        SolutionXMLNode(SolutionXML obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SolutionXMLNode(SolutionXML obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getName());
        }
    }
}
