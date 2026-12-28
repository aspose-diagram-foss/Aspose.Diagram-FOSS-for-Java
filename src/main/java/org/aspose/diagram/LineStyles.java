package org.aspose.diagram;

class LineStyles {
    // Private fields
    private Node m_Node;
    private LineStyleCollection m_FmtSchemeLineStyles;
    private LineStyleCollection m_FmtConnectorSchemeLineStyles;

    LineStyles(Node parent) {
        this.m_Node = new LineStylesNode(this, parent);
        this.m_FmtSchemeLineStyles = new FmtSchemeLineStyles(getNode());
        this.m_FmtConnectorSchemeLineStyles = new FmtConnectorSchemeLineStyles(getNode());
    }

    LineStyleCollection getFmtSchemeLineStyles() {
        return this.m_FmtSchemeLineStyles;
    }

    LineStyleCollection getFmtConnectorSchemeLineStyles() {
        return this.m_FmtConnectorSchemeLineStyles;
    }

    boolean isDefault() {
        return this.m_FmtSchemeLineStyles.getCount() == 0 && this.m_FmtConnectorSchemeLineStyles.getCount() == 0;
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LINE_STYLES;
    }

    static class LineStylesNode extends Node {
        // Private field
        private LineStyles m_obj;

        LineStylesNode(LineStyles obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineStylesNode(LineStyles obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }

        
    }
}
