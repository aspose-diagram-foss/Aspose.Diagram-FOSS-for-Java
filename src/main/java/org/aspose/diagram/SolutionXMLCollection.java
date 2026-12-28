package org.aspose.diagram;

/**
 * SolutionXML collection.
 */
public class SolutionXMLCollection extends Collection<SolutionXML> {
    private Node m_Node;

    SolutionXMLCollection(Node parent) {
        setNode(new SolutionXMLCollectionNode(this, parent));
    }

    Node getNode() {
        return m_Node;
    }

    void setNode(Node value) {
        this.m_Node = value;
    }

    String getNodeName() {
        return DGConst.SOLUTIONS;
    }

    /**
     * Add the SolutionXML in the collection.
     *
     * @param solutionXml the SolutionXML to add
     * @return the index at which the element was added
     */
    public int add(SolutionXML solutionXml) {
        getInnerList().add(solutionXml);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the SolutionXML from the collection.
     *
     * @param solutionXml the SolutionXML to remove
     */
    public void remove(SolutionXML solutionXml) {
        getInnerList().remove(solutionXml);
    }

    /**
     * Gets the element at the specified attribute Name. Returns null if an element is not exist.
     *
     * @param name the Name attribute to search for
     * @return the matching SolutionXML or null
     */
    public SolutionXML get(String name) {
        SolutionXML ret = null;
        for (SolutionXML solutionXml : getInnerList()) {
            if (solutionXml.getName().equals(name)) {
                ret = solutionXml;
            }
        }
        return ret;
    }

    /**
     * Nested class representing the collection node.
     */
    static class SolutionXMLCollectionNode extends Node {
        private SolutionXMLCollection m_obj;

        SolutionXMLCollectionNode(SolutionXMLCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SolutionXMLCollectionNode(SolutionXMLCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
