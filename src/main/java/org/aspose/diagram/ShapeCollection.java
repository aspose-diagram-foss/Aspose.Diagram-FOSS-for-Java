package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Collection of Shapes.
 */
public class ShapeCollection extends Collection<Shape> {

    // Constants
    static final int CHANGE_FLAG_STYLE = 0x01;
    static final int CHANGE_FLAG_SHAPE = 0x02;

    private int m_ChangedFlags = 0x00;
    private Node m_Node;

    boolean isChanged() {
        return m_ChangedFlags != 0;
    }

    void clearChanged() {
        m_ChangedFlags = 0;
    }

    /** Collection of Shapes. */
    ShapeCollection(Node parent) {
        m_Node = new ShapeCollectionNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return ShapeConst.SHAPES;
    }

    /**
     * Add the shape in the collection.
     *
     * @param item shape to add
     * @return index of the added shape
     */
    @Override
    public int add(Shape item) {
        item.getNode().setParent(getNode());

        setParentObjects(item);
        Shape shape = getShape(item.getID());

        if (item.getID() <= 0) {
            item.setID(this.getMaxId() + 1);
        }
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Performs application-defined tasks associated with freeing, releasing, or
     * resetting unmanaged resources.
     */
    void dispose() {
        for (int i = getCount() - 1; i >= 0; i--) {
            Shape shape = (Shape) this.get(i);
            this.removeAt(i);
        }
    }

    /**
     * Remove the shape from the collection.
     *
     * @param item shape to remove
     */
    public void remove(Shape item) {
        getInnerList().remove(item);
    }

    /**
     * Remove the shapes including DEPENDSON shapes from the collection.
     *
     * @param item shape whose dependencies are to be removed
     */
    public void removeDependsOn(Shape item) {
        long[] ids = item.dependsOnShapes();
        for (long id : ids) {
            Shape shape = this.getShape(id);
            getInnerList().remove(shape);
        }
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified name.
     *
     * @param name shape name
     * @return matching shape or null
     */
    public Shape getShape(String name) {
        Shape ret = null;
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getName().equals(name) || shape.getNameU().equals(name)) {
                ret = shape;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element including its child shape at the specified name.
     *
     * @param name shape name
     * @return matching shape or null
     */
    public Shape getShapeIncludingChild(String name) {
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getName().equals(name) || shape.getNameU().equals(name)) {
                return shape;
            } else {
                if (shape.getShapes() != null && shape.getShapes().getCount() > 0) {
                    Shape ret = shape.getShapes().getShapeIncludingChild(name);
                    if (ret != null) {
                        return ret;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Gets the element including its child shape at the specified id.
     *
     * @param id shape id
     * @return matching shape or null
     */
    public Shape getShapeIncludingChild(int id) {
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getID() == id) {
                return shape;
            } else {
                if (shape.getShapes() != null && shape.getShapes().getCount() > 0) {
                    Shape ret = shape.getShapes().getShapeIncludingChild(id);
                    if (ret != null) {
                        return ret;
                    }
                }
            }
        }
        return null;
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID shape id
     * @return matching shape or null
     */
    public Shape getShape(long ID) {
        Shape ret = null;
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getID() == ID) {
                ret = shape;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element at the specified ID taking into account all child.
     *
     * @param ID shape id
     * @return matching shape or null
     */
    Shape findShape(long ID) {
        Shape ret = null;
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getID() == ID) {
                ret = shape;
                break;
            }

            if (shape.getShapes() != null) {
                ret = shape.getShapes().findShape(ID);
                if (ret != null) {
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Gets the max ID.
     *
     * @return maximum ID value
     */
    long getMaxId() {
        if (getInnerList().size() == 0) {
            return 0;
        }
        long max = ((Shape) getInnerList().get(0)).getID();
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            long shapeMax = findMaxIDForShape(shape);
            if (shapeMax > max) {
                max = shapeMax;
            }
        }
        return max;
    }

    private long findMaxIDForShape(Shape shape) {
        long max = shape.getID();

        if (shape.getShapes() != null && shape.getShapes().getCount() > 0) {
            for (Object childObj : shape.getShapes().getInnerList()) {
                Shape child = (Shape) childObj;
                long childMax = findMaxIDForShape(child);
                if (childMax > max && child.getDel() != BOOL.TRUE) {
                    max = childMax;
                }
            }
        }
        return max;
    }

    /**
     * Gets the element at the specified MasterShape ID.
     *
     * @param masterShapeID master shape id
     * @return matching master shape or null
     */
    Shape getMasterShapeByID(long masterShapeID) {
        Shape ret = null;
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.getType() == TypeValue.GROUP) {
                ret = shape.getShapes().getMasterShapeByID(masterShapeID);
            } else {
                if (shape.getMasterShape() != null && shape.getMasterShape().getID() == masterShapeID) {
                    ret = shape;
                    break;
                }
            }
        }
        return ret;
    }

    boolean hasText() {
        for (Object obj : getInnerList()) {
            Shape shape = (Shape) obj;
            if (shape.isHasText()) {
                return true;
            } else {
                if (shape.getShapes() != null && shape.getShapes().getCount() > 0) {
                    return shape.getShapes().hasText();
                }
            }
        }
        return false;
    }

    private void setParentObjects(Shape item) {
        int count = 0;
        Node node = item.getNode().getParent();
        while (node != null) {
            if (count > 20) {
                break;
            }
            if (node instanceof Shape.ShapeNode && item.getParentShape() == null) {
                item.setParentShape(((Shape.ShapeNode) node).getObj());
            }
            if (node instanceof Diagram.DiagramNode) {
                item.setDiagram(((Diagram.DiagramNode) node).getObj());
            }
            if (node instanceof Page.PageNode) {
                item.setPage(((Page.PageNode) node).getObj());
            }
            node = node.getParent();
            count++;
        }
    }


    static class ShapeCollectionNode extends Node {
        private ShapeCollection m_obj;

        ShapeCollectionNode(ShapeCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ShapeCollectionNode(ShapeCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        ShapeCollection getObj() {
            return m_obj;
        }
    }
}
