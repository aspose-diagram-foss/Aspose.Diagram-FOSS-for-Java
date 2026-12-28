package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Page collection.
 */
public class PageCollection extends Collection<Page> implements AutoCloseable {

    // Private field
    private Node m_Node;

    // -------------------------------------------------------------------------
    // -------------------------------------------------------------------------
    PageCollection(Node parent) {
        setNode(new PageCollectionNode(this, parent));
    }

    // -------------------------------------------------------------------------
    // -------------------------------------------------------------------------
    Node getNode() {
        return m_Node;
    }

    void setNode(Node value) {
        this.m_Node = value;
    }

    String getNodeName() {
        return DiagramConst.PAGES;
    }

    // -------------------------------------------------------------------------
    // Public methods
    // -------------------------------------------------------------------------

    /**
     * Add the page in the collection.
     *
     * @param page the page to add
     * @return the index of the added page
     */
    @Override
    public int add(Page page) {
        page.getNode().setParent(getNode());

        Page p = getPage(page.getID());
        if (page.getID() < 0 || p != null) {
            page.setID(this.getMaxId() + 1);
        }
        page.setInternalDiagram(this.getDiagram());

        getInnerList().add(page);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Used for unit test to add in collection Mock object of Page.
     *
     * @param page the IPage implementation
     * @return the index of the added page
     */
    int add(IPage page) {
        Page concretePage = (Page) page;
        getInnerList().add(concretePage);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Gets the max ID.
     *
     * @return the maximum ID among pages
     */
    int getMaxId() {
        if (this.getInnerList().isEmpty())
            return 0;
        int max = ((Page) this.getInnerList().get(0)).getID();
        for (Page page : this.getInnerList()) {
            if (page.getID() > max)
                max = page.getID();
        }
        return max;
    }

    /**
     * Performs application-defined tasks associated with freeing, releasing, or
     * resetting unmanaged resources.
     */
    public void dispose() {
        for (int i = getCount() - 1; i >= 0; i--) {
            Page page = (Page) this.get(i);
            this.removeAt(i);
            page.dispose();
        }
    }

    /**
     * Close method required by AutoCloseable. Delegates to dispose().
     */
    @Override
    public void close() {
        dispose();
    }

    /**
     * Remove the page from the collection.
     *
     * @param page the page to remove
     */
    public void remove(Page page) {
        getInnerList().remove(page);
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID the page ID
     * @return the matching page or null
     */
    public Page getPage(int ID) {
        Page ret = null;
        if (ID != ShareConst.INT_DEFAULT_) {
            for (Page master : this.getInnerList()) {
                if (master.getID() == ID) {
                    ret = master;
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Gets the element at the specified name.
     *
     * @param name the page name
     * @return the matching page or null
     */
    public Page getPage(String name) {
        if (name == null || name.length() == 0)
            return null;
        // first find Name
        for (Page page : this.getInnerList()) {
            if (page.getName() != null && page.getName().equals(name)) {
                return page;
            }
        }
        // then find NameU
        for (Page page : this.getInnerList()) {
            if (page.getNameU() != null && page.getNameU().equals(name)) {
                return page;
            }
        }
        return null;
    }

    /**
     * Gets backpage from ID.
     *
     * @param id the back page ID
     * @return the matching page or null
     */
    Page getBackPage(int id) {
        if (this.getInnerList().isEmpty())
            return null;
        for (Page page : this.getInnerList()) {
            if (page.getBackPageID() == id)
                return page;
        }
        return null;
    }

    /**
     * Checks whether any page contains comments.
     *
     * @return true if at least one page has annotations
     */
    boolean haveComments() {
        for (Page page : this.getInnerList()) {
            if (page.getPageSheet().getAnnotations().getCount() > 0) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sorts background pages to the end of the collection.
     */
    void sortBackground() {
        ArrayList<Page> backPages = new ArrayList<Page>();
        for (Page page : this.getInnerList()) {
            if (page.getBackground() == BOOL.TRUE) {
                backPages.add(page);
            }
        }
        for (Page page : backPages) {
            this.getInnerList().remove(page);
        }
        Collections.sort(backPages, new ComparerPage());
        for (Page page : backPages) {
            this.getInnerList().add(page);
        }
    }

    // -------------------------------------------------------------------------
    // Private helper methods
    // -------------------------------------------------------------------------
    private Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent();
        return (Diagram) diagramNode.getObj();
    }

    // -------------------------------------------------------------------------
    // Nested classes
    // -------------------------------------------------------------------------

    /**
     * Node representing the collection in the diagram tree.
     */
    class PageCollectionNode extends Node {
        private PageCollection m_obj;

        PageCollectionNode(PageCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PageCollectionNode(PageCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }

    /**
     * Comparator for sorting pages by ID.
     */
    class ComparerPage implements Comparator<Page> {
        @Override
        public int compare(Page obj1, Page obj2) {
            int ret = 0;
            Page page1 = obj1;
            Page page2 = obj2;
            if (page1 != null && page2 != null) {
                ret = Integer.compare(page1.getID(), page2.getID());
            }
            return ret;
        }
    }
}
