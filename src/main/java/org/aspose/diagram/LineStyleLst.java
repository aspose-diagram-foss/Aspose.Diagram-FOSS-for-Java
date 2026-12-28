package org.aspose.diagram;

/**
 * Note: VsdxConst.Themes.LineStyleLst constant was renamed to LINE_STYLE_LST per C# const mapping rules.
 */
class LineStyleLst extends Collection<QkLn> {

    private Node m_Node;

    LineStyleLst(Node parent) {
        this.m_Node = new LineStyleLstNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LINE_STYLE_LST;
    }

    @Override
    int add(QkLn line) {
        line.getNode().setParent(getNode());
        getInnerList().add(line);
        int index = getInnerList().size() - 1;
        return index;
    }

    void remove(QkLn line) {
    	getInnerList().remove(line);
    }

    QkLn getLineByIX(int IX) {
        for (QkLn itemline : getInnerList()) {
            if (itemline.getIX() == IX) {
                return itemline;
            }
        }
        return null;
    }


    static class LineStyleLstNode extends Node {

        private LineStyleLst m_obj;

        LineStyleLstNode(LineStyleLst obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineStyleLstNode(LineStyleLst obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
