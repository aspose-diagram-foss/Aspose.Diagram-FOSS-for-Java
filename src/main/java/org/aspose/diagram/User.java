package org.aspose.diagram;

/**
 * Contains a work area for entering formulas in user-specific elements that are referred to by other elements and add-on tools.
 */
public class User implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Value m_Value;
    private Str2Value m_Prompt = new Str2Value(ShareConst.EMPTY);

    // Constructors
    public User() {
        this(null);
    }

    User(Node parent) {
        m_Node = new UserNode(this, parent);
        m_Value = new Value(DGConst.VALUE, m_Node);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.UserConst.USER;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Value.isDefault() &&
               m_Prompt.isDefault();
    }

    /**
     * Contains solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @return solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     */
    public Value getValue() {
        return m_Value;
    }

    /**
     * Sets the solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @param value the new value.
     */
    public void setValue(Value value) {
        this.m_Value = value;
    }

    /**
     * The name of the element.
     *
     * @return the name of the element.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the element.
     *
     * @param name the new name of the element.
     */
    public void setName(String name) {
        this.m_Name = name;
    }


    /**
     * The universal name of the element.
     *
     * @return the universal name of the element.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the element.
     *
     * @param nameU the new universal name of the element.
     */
    public void setNameU(String nameU) {
        this.m_NameU = nameU;
    }

    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_ID;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param id the new unique ID of the element within its parent element.
     */
    public void setID(int id) {
        this.m_ID = id;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param del the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int del) {
        this.m_Del = del;
    }

    /**
     * It specifies a descriptive prompt or comment for the user-defined element.
     *
     * @return it specifies a descriptive prompt or comment for the user-defined element.
     */
    public Str2Value getPrompt() {
        return m_Prompt;
    }

    /**
     * Sets the prompt.
     *
     * @param prompt the new prompt.
     */
    public void setPrompt(Str2Value prompt) {
        this.m_Prompt = prompt;
    }

    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Internal class representing the node for a User.
     */
    static class UserNode extends Node {
        private User m_obj;

        UserNode(User obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        UserNode(User obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
