package org.aspose.diagram;

/**
 * Value.
 */
public class Value implements Cloneable {

    // Private fields
    private UnitFormulaErrV m_Ufev;
    private String m_Val = ShareConst.EMPTY;
    private Node m_Node;
    private String m_NodeName;
    private SolutionXML m_SolutionXML = new SolutionXML();


    Value(String nodename) {
        this(nodename, null);
    }

    Value(String nodename, Node parent) {
        m_Ufev = new UnitFormulaErrV(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY, ShareConst.EMPTY);
        m_NodeName = nodename;
        m_Node = new ValueNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return m_NodeName;
    }

    boolean isDefault() {
        return m_Ufev.isDefault() && m_Val.equals(ShareConst.EMPTY);
    }

    /**
     * Specified attributes of an element.
     *
     * @return specified attributes of an element.
     */
    public UnitFormulaErrV getUfev() {
        return m_Ufev;
    }

    /**
     * Sets the ufev.
     *
     * @param value the new ufev.
     */
    public void setUfev(UnitFormulaErrV value) {
        m_Ufev = value;
    }

    /**
     * Text value.
     *
     * @return text value.
     */
    public String getVal() {
        return m_Val;
    }

    /**
     * Sets the val.
     *
     * @param value the new val.
     */
    public void setVal(String value) {
        m_Val = value;
    }

    /**
     * Contains solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @return solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     */
    public SolutionXML getSolutionXML() {
        return m_SolutionXML;
    }

    /**
     * Sets the solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @param value the new solution xml.
     */
    public void setSolutionXML(SolutionXML value) {
        m_SolutionXML = value;
    }

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof Value) {
            Value value = (Value) obj;
            ret = (m_Ufev.equals(value.m_Ufev) && m_Val == value.getVal());
        }
        return ret;
    }

    @Override
    public int hashCode() {
        return super.hashCode(); 
    }

    @Override
    public Object clone() {
        try {
            Value copy = (Value) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    static class ValueNode extends Node {

        private Value m_obj;

        ValueNode(Value obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        ValueNode(Value obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
