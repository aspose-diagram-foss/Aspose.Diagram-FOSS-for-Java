package org.aspose.diagram;

class QkLn {

    // Private fields
    private Node m_Node;
    private int m_cap;
    private int m_CompoundLineType;
    private int m_PrstDashType;
    private int m_lineWidth;
    private SolidFill m_SolidFill;
    private int m_IX;

    // Public constructor
    QkLn(Node parent) {
        this.m_Node = new LnNode(this, parent);
        this.m_SolidFill = new SolidFill(getNode());
    }

    // Public properties

    int getLineWidth() {
        return m_lineWidth;
    }

    void setLineWidth(int value) {
        this.m_lineWidth = value;
    }

    int getLineCap() {
        return m_cap;
    }

    void setLineCap(int value) {
        this.m_cap = value;
    }

    SolidFill getSolidFill() {
        return m_SolidFill;
    }

    void setSolidFill(SolidFill value) {
        this.m_SolidFill = value;
    }

    int getPrstDashType() {
        return m_PrstDashType;
    }

    void setPrstDashType(int value) {
        this.m_PrstDashType = value;
    }

    int getCompoundLineType() {
        return m_CompoundLineType;
    }

    void setCompoundLineType(int value) {
        this.m_CompoundLineType = value;
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    static QkLn getDefaultQkLn() {
        QkLn qkLn = new QkLn(null);
        qkLn.setLineWidth(10000);
        qkLn.setLineCap(LineCapValue.FLAT);
        qkLn.setPrstDashType(DashTypeValue.SOLID);
        qkLn.getSolidFill().setRgbClr(Color.Black);
        qkLn.setCompoundLineType(CompoundLineTypeValue.SNG);
        return qkLn;
    }

    /** Is default state of object. */
    boolean isDefault() {
        // Always returns false
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LN;
    }

    // Nested class LnNode
    class LnNode extends Node {
        private QkLn m_obj;

        // Constructors
        LnNode(QkLn obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LnNode(QkLn obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath()
                    + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
