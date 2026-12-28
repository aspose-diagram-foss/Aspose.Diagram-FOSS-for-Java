package org.aspose.diagram;

/**
 * This class adds the master and related styles in the diagram.
 */
class MastersHelper {

    static int addMaster(Diagram diagram, Master master) {
        int lineID = addStyleIfNeedRecursively(diagram, master.getPageSheet().getLineStyle());
        master.getPageSheet().getLineStyle().setID(lineID == -1 ? 0 : lineID);

        int fillID = addStyleIfNeedRecursively(diagram, master.getPageSheet().getFillStyle());
        master.getPageSheet().getFillStyle().setID(fillID == -1 ? 0 : fillID);

        int textID = addStyleIfNeedRecursively(diagram, master.getPageSheet().getTextStyle());
        master.getPageSheet().getTextStyle().setID(textID == -1 ? 0 : textID);

        addShapesStyle(diagram, master.getShapes());

        master.setRelId("rId" + (diagram.getMasters().getMaxRelID() + 1));
        int id = diagram.getMasters().add(master);
        return id;
    }

    private static void addShapesStyle(Diagram diagram, ShapeCollection shapes) {
        for (Shape itemShape : shapes) {
            if (itemShape.getShapes() != null && itemShape.getShapes().getCount() > 0) {
                addShapesStyle(diagram, itemShape.getShapes());
            }
            itemShape.getLineStyle().setLineStyle_(addStyleIfNeedRecursively(diagram, itemShape.getLineStyle()));
            itemShape.getFillStyle().setFillStyle_(addStyleIfNeedRecursively(diagram, itemShape.getFillStyle()));
            itemShape.getTextStyle().setTextStyle_(addStyleIfNeedRecursively(diagram, itemShape.getTextStyle()));
        }
    }

    private static int addStyleIfNeedRecursively(Diagram diagram, StyleSheet style) {
        if (style != null) {
            int styleID = -1;
            if (!diagram.getStyleSheets().contains(style)
                    && !diagram.getStyleSheets().containsNameU(style.getNameU())
                    && !diagram.getStyleSheets().containsName(style.getName())) {
                if (diagram.getStyleSheets().containsID(style.getID())) {
                    style.setID(diagram.getStyleSheets().getCount() + 1);
                }
                styleID = diagram.getStyleSheets().add(style);
            } else {
                styleID = diagram.getStyleSheets().getEqualStyleID(style);
            }

            style.setLineStyle_(addStyleIfNeedRecursively(diagram, style.getLineStyle()));
            if (style.getLineStyle() != null) {
                style.getLineStyle().setLineStyle_(addStyleIfNeedRecursively(diagram, style.getLineStyle()));
            }

            style.setFillStyle_(addStyleIfNeedRecursively(diagram, style.getFillStyle()));
            if (style.getFillStyle() != null) {
                style.getFillStyle().setFillStyle_(addStyleIfNeedRecursively(diagram, style.getFillStyle()));
            }

            style.setTextStyle_(addStyleIfNeedRecursively(diagram, style.getTextStyle()));
            if (style.getTextStyle() != null) {
                style.getTextStyle().setTextStyle_(addStyleIfNeedRecursively(diagram, style.getTextStyle()));
            }

            return styleID;
        } else {
            return -1;
        }
    }

    static void addStyleIfNeed(Diagram diagram, Master master) {
        if (master.getNode().getParent() == null) {
            return;
        }
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) master.getNode().getParent().getParent();
        Diagram src = (Diagram) diagramNode.getObj();
        Diagram dest = diagram;
        if (dest != src) {
            if (src.getStyleSheets().getCount() > dest.getStyleSheets().getCount()) {
                for (int i = dest.getStyleSheets().getCount(); i < src.getStyleSheets().getCount(); i++) {
                    StyleSheet style = src.getStyleSheets().get(i);
                    if (!dest.getStyleSheets().containsID(style.getID())
                            && !dest.getStyleSheets().containsNameU(style.getNameU())) {
                        dest.getStyleSheets().add(style);
                    }
                }
            }
        }
    }
}
