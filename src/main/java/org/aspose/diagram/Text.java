package org.aspose.diagram;

/**
 * Contains the text of a shape.
 */
public class Text {

    // Private fields
    private FormatTxtCollection m_Value = new FormatTxtCollection();
    private Node m_Node;

    // Constructors
    /**
     * Constructor.
     */
    public Text() {
        this(null);
    }

    Text(Node parent) {
        m_Node = new TextNode(this, parent);
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.TextConst.TEXT;
    }

    boolean isDefault() {
        return m_Value.isDefault();
    }

    /**
     * FormatTxt collection which contains the text of a shape.
     *
     * @return formatTxt collection which contains the text of a shape.
     */
    public FormatTxtCollection getValue() {
        return m_Value;
    }

    String getMaxTextValue() {
        String maxText = "";
        for (int i = 0; i < getValue().size(); i++) {
            FormatTxt formatTxt = getValue().get(i);

            if (formatTxt instanceof Txt) {
                Txt txt = (Txt) formatTxt;
                if (txt.getText().length() > maxText.length()) {
                    maxText = txt.getText();
                }
            }
        }
        return maxText;
    }

    Shape getShape() {
        Shape.ShapeNode shapeNode = (Shape.ShapeNode) this.getNode().getParent();
        return (Shape) shapeNode.getObj();
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Text copy = new Text(getNode());
        copy.m_Value = new FormatTxtCollection();

        for (FormatTxt txt : this.m_Value) {
            if (txt instanceof Txt) {
                Txt t = (Txt) txt;
                Txt newTxt = new Txt(t.getValue());
                newTxt.setText(t.getText());
                copy.m_Value.add(newTxt);
            } else if (txt instanceof Tp) {
                Tp t = (Tp) txt;
                Tp newTxt = new Tp(t.getIX());
                copy.m_Value.add(newTxt);
            } else if (txt instanceof Cp) {
                Cp t = (Cp) txt;
                Cp newTxt = new Cp(t.getIX());
                copy.m_Value.add(newTxt);
            } else if (txt instanceof Pp) {
                Pp t = (Pp) txt;
                Pp newTxt = new Pp(t.getIX());
                copy.m_Value.add(newTxt);
            } else if (txt instanceof Fld) {
                Fld t = (Fld) txt;
                Fld newTxt = new Fld(t.getIX(), getShape());
                copy.m_Value.add(newTxt);
            }
        }
        return copy;
    }

    // Internal Class
    static class TextNode extends Node {
        // Private fields
        private Text m_obj;

        TextNode(Text obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        TextNode(Text obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
