package org.aspose.diagram;

/**
 * Write Windows for vsdx
 */
class ExpWindows {
    private WindowCollection m_windows;

    ExpWindows(WindowCollection windows) {
        this.m_windows = windows;
    }

    void write(XmlTextWriter writer) {
        writer.writeStartDocument(false);

        writer.writeStartElement("Windows");
        writeRootAttr(writer);

        for (Window window : m_windows) {
            writeWindow(window, writer);
        }

        writer.writeEndElement(); // end of root element
        writer.writeEndDocument();

        writer.flush();
    }

    private void writeRootAttr(XmlTextWriter writer) {
        if (m_windows.getClientWidth() < 0) {
            writer.writeAttributeString(WindowConst.CLIENT_WIDTH, "0");
        } else {
            writer.writeAttributeString(WindowConst.CLIENT_WIDTH,
                    MiscUtils.intToString(m_windows.getClientWidth()));
        }

        if (m_windows.getClientHeight() < 0) {
            writer.writeAttributeString(WindowConst.CLIENT_HEIGHT, "0");
        } else {
            writer.writeAttributeString(WindowConst.CLIENT_HEIGHT,
                    MiscUtils.intToString(m_windows.getClientHeight()));
        }

        VSDXWriterHelper.writeNameSpaceAttribute(writer);
    }

    private void writeWindow(Window window, XmlTextWriter writer) {
        writer.writeStartElement(WindowConst.WINDOW);
        saveAttributes(window, writer);

        writer.writeElementString(WindowConst.STENCIL_GROUP, window.getStencilGroup());
        writer.writeElementValue(WindowConst.STENCIL_GROUP_POS, window.getStencilGroupPos());
        writer.writeElementBool(WindowConst.SHOW_RULERS, window.getShowRulers());
        writer.writeElementBool(WindowConst.SHOW_GRID, window.getShowGrid());
        writer.writeElementBool(WindowConst.SHOW_PAGE_BREAKS, window.getShowPageBreaks());
        writer.writeElementBool(WindowConst.SHOW_GUIDES, window.getShowGuides());
        writer.writeElementBool(WindowConst.SHOW_CONNECTION_POINTS, window.getShowConnectionPoints());
        writer.writeElementValue(WindowConst.GLUE_SETTINGS, (int) window.getGlueSettings());
        writer.writeElementValue(WindowConst.SNAP_SETTINGS, (int) window.getSnapSettings());
        writer.writeElementValue(WindowConst.SNAP_EXTENSIONS, (int) window.getSnapExtensions());
        saveSnapAngles(window, writer);
        writer.writeElementBool(WindowConst.DYNAMIC_GRID_ENABLED, window.getDynamicGridEnabled());
        writer.writeElementValue(WindowConst.TAB_SPLITTER_POS, window.getTabSplitterPos());
        writer.writeEndElement();
    }

    void saveSnapAngles(Window window, XmlTextWriter writer) {
        if (!window.getSnapAngles().isDefault()) {
            writer.writeStartElement(WindowConst.SNAP_ANGLES);
            for (double value : window.getSnapAngles()) {
                writer.writeElementValue(WindowConst.SNAP_ANGLE, value);
            }
            writer.writeEndElement();
        }
    }

    private void saveAttributes(Window window, XmlTextWriter writer) {
        writer.writeAttribute(WindowConst.ID, window.getID());
        writer.writeAttributeString(WindowConst.WINDOW_TYPE,
                MiscUtils.windowTypeValueToString(window.getWindowType()));
        writer.writeAttribute(WindowConst.WINDOW_STATE, (int) window.getWindowState());
        writer.writeAttributeString(WindowConst.DOCUMENT, window.getDocument());
        writer.writeAttribute(WindowConst.WINDOW_LEFT, window.getWindowLeft());
        writer.writeAttribute(WindowConst.WINDOW_TOP, window.getWindowTop());
        writer.writeAttribute(WindowConst.WINDOW_WIDTH, window.getWindowWidth());
        writer.writeAttribute(WindowConst.WINDOW_HEIGHT, window.getWindowHeight());

        if (window.getMaster() != null) {
            writer.writeAttribute(WindowConst.MASTER, window.getMaster().getID());
        }

        writer.writeAttributeString(WindowConst.CONTAINER_TYPE,
                MiscUtils.containerTypeValueToString(window.getContainerType()));
        writer.writeAttribute(WindowConst.CONTAINER, window.getContainer());
        writer.writeAttribute(WindowConst.SHEET, window.getSheet());
        writer.writeBoolAttribute(WindowConst.READ_ONLY, window.getReadOnly());
        writer.writeAttribute(WindowConst.PARENT_WINDOW, window.getParentWindow());

        if (window.getPage() != null) {
            writer.writeAttribute(WindowConst.PAGE, window.getPage().getID());
        }

        writer.writeAttribute(WindowConst.VIEW_SCALE, window.getViewScale());
        writer.writeAttribute(WindowConst.VIEW_CENTER_X, window.getViewCenterX());
        writer.writeAttribute(WindowConst.VIEW_CENTER_Y, window.getViewCenterY());
    }
}
