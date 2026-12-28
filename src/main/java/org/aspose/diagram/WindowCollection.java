package org.aspose.diagram;

import java.util.List;

/**
 * Window collection.
 */
public class WindowCollection extends Collection<Window> {
    // Private Fields
    private Node m_Node;
    private int m_ClientWidth = ShareConst.INT_DEFAULT;
    private int m_ClientHeight = ShareConst.INT_DEFAULT;

    WindowCollection(Node parent) {
        m_Node = new WindowCollectionNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.WINDOWS;
    }

    /**
     * Optional int.
     *
     * @return optional int.
     */
    public int getClientWidth() {
        return m_ClientWidth;
    }

    /**
     * Sets the client width.
     *
     * @param value the new client width.
     */
    public void setClientWidth(int value) {
        m_ClientWidth = value;
    }

    /**
     * Optional int.
     *
     * @return optional int.
     */
    public int getClientHeight() {
        return m_ClientHeight;
    }

    /**
     * Sets the client height.
     *
     * @param value the new client height.
     */
    public void setClientHeight(int value) {
        m_ClientHeight = value;
    }

    /**
     * Add the window in the collection.
     *
     * @param window the window to add
     * @return the index of the added window
     */
    public int add(Window window) {
        window.getNode().setParent(getNode());
        getInnerList().add(window);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the window from the collection.
     *
     * @param window the window to remove
     */
    public void remove(Window window) {
        getInnerList().remove(window);
    }

    static class WindowCollectionNode extends Node {
        private WindowCollection m_obj;

        WindowCollectionNode(WindowCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        WindowCollectionNode(WindowCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
