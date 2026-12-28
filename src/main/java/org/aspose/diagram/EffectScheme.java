package org.aspose.diagram;

/**
 * Specifies a set of six quick style slices of fill, line, and effect properties,
 * as specified in [ISO/IEC29500-1:2011] section 20.1.4.1.14. These formats are used
 * in non-connector shapes, masters, and styles.
 */
class EffectScheme {
    // Private fields
    private Node m_Node;
    private String m_name;
    private int m_SchemeID;
    private Guid m_SchemeGUID;
    private String m_nodeName;

    private LineStyleLst m_LineStyleLst;
    private FillStyleLst m_FillStyleLst;
    private EffectStyleLst m_EffectStyleLst;
    private FillStyleLst m_BgFillStyleLst;

    // Constructor
    EffectScheme(Node parent, String nodeName) {
        this.m_nodeName = nodeName;
        this.m_Node = new EffectSchemeNode(this, parent);
        this.m_LineStyleLst = new LineStyleLst(getNode());
        this.m_FillStyleLst = new FillStyleLst(getNode());
        this.m_EffectStyleLst = new EffectStyleLst(getNode());
        this.m_BgFillStyleLst = new FillStyleLst(getNode(), true);
    }

    // getters/setters
    String getName() {
        return m_name;
    }

    void setName(String value) {
        this.m_name = value;
    }

    int getSchemeID() {
        return m_SchemeID;
    }

    void setSchemeID(int value) {
        this.m_SchemeID = value;
    }

    Guid getSchemeGUID() {
        return m_SchemeGUID;
    }

    void setSchemeGUID(Guid value) {
        this.m_SchemeGUID = value;
    }

    LineStyleLst getLineStyleLst() {
        return m_LineStyleLst;
    }

    FillStyleLst getFillStyleLst() {
        return m_FillStyleLst;
    }

    EffectStyleLst getEffectStyleLst() {
        return m_EffectStyleLst;
    }

    FillStyleLst getBgFillStyleLst() {
        return m_BgFillStyleLst;
    }

    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return m_nodeName;
    }

    // Nested class
    static class EffectSchemeNode extends Node {
        private EffectScheme m_obj;

        // Constructor
        EffectSchemeNode(EffectScheme obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EffectSchemeNode(EffectScheme obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getSchemeID());
        }
    }
}
