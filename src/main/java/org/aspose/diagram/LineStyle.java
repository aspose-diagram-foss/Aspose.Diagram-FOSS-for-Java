package org.aspose.diagram;

class LineStyle {
    // Private fields
    private Node m_Node;
    private LineEx m_LineEx;
    private int m_IX;

    LineStyle(Node parent) {
        this.m_Node = new LineStyleNode(this, parent);
        this.m_LineEx = new LineEx(getNode()); // property access rewritten to getter
    }

    LineEx getLineEx() {
        return m_LineEx;
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    static LineStyle getDefaultLineStyle() {
        LineStyle lineStyle = new LineStyle(null);
        LineEx lineEx = lineStyle.getLineEx();
        lineEx.setRndg(0);
        lineEx.setStart(0);
        lineEx.setStartSize(ArrowSizeValue.MEDIUM);
        lineEx.setEnd(0);
        lineEx.setEndSize(ArrowSizeValue.MEDIUM);
        lineEx.setPattern(1);
        return lineStyle;
    }

    boolean isDefault() {
        // Original implementation always returns false
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LINE_STYLE;
    }

    static class LineStyleNode extends Node {
        private LineStyle m_obj;

        LineStyleNode(LineStyle obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineStyleNode(LineStyle obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
