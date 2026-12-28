package org.aspose.diagram;

/**
 */
class LineEx {
    // Fields
    private Node m_Node;
    private int m_Rndg = ShareConst.IntDefault;
    private int m_Start = ShareConst.IntDefault;
    private int m_StartSize = ArrowSizeValue.UNDEFINED;
    private int m_End = ShareConst.IntDefault;
    private int m_EndSize = ArrowSizeValue.UNDEFINED;
    private int m_Pattern = ShareConst.IntDefault;

    // Public constructor
    LineEx(Node parent) {
        m_Node = new LineExNode(this, parent);
    }

    // Property accessors
    int getRndg() {
        return m_Rndg;
    }

    void setRndg(int value) {
        m_Rndg = value;
    }

    int getStart() {
        return m_Start;
    }

    void setStart(int value) {
        m_Start = value;
    }

    int getStartSize() {
        return m_StartSize;
    }

    void setStartSize(int value) {
        m_StartSize = value;
    }

    int getEnd() {
        return m_End;
    }

    void setEnd(int value) {
        m_End = value;
    }

    int getEndSize() {
        return m_EndSize;
    }

    void setEndSize(int value) {
        m_EndSize = value;
    }

    int getPattern() {
        return m_Pattern;
    }

    void setPattern(int value) {
        m_Pattern = value;
    }

    boolean isDefault() {
        return (m_Rndg == ShareConst.IntDefault)
                && (m_Start == ShareConst.IntDefault)
                && (m_StartSize == ArrowSizeValue.UNDEFINED)
                && (m_End == ShareConst.IntDefault)
                && (m_EndSize == ArrowSizeValue.UNDEFINED)
                && (m_Pattern == ShareConst.IntDefault);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LINE_EX;
    }

    /**
     * Nested class representing the node used by LineEx.
     */
    class LineExNode extends Node {
        private LineEx m_obj;

        LineExNode(LineEx obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineExNode(LineEx obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + m_obj.getNodeName();
        }
    }
}
