package org.aspose.diagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an Ink object containing global properties and strokes.
 */
class InkObject {
    private GlobalProperties mGlobalProperties;
    private List<Stroke> mStrokes = new ArrayList<Stroke>();

    GlobalProperties getGlobalProperties() {
        return mGlobalProperties;
    }

    void setGlobalProperties(GlobalProperties value) {
        mGlobalProperties = value;
    }

    List<Stroke> getStrokes() {
        return mStrokes;
    }

    void setStrokes(List<Stroke> value) {
        mStrokes = value;
    }

    PointInk getCenterPoint() {
        PointInk result = new PointInk(0, 0);
        double centerX = 0;
        double centerY = 0;
        if (mStrokes.size() >= 1) {
            double minX = ((PointInk) mStrokes.get(0).getPoints().get(0)).getX();
            double maxX = ((PointInk) mStrokes.get(0).getPoints().get(0)).getX();
            double minY = ((PointInk) mStrokes.get(0).getPoints().get(0)).getY();
            double maxY = ((PointInk) mStrokes.get(0).getPoints().get(0)).getY();

            for (Stroke stroke : mStrokes) {
                for (int i = 1; i < stroke.getPoints().size(); i++) {
                    PointInk p = (PointInk) stroke.getPoints().get(i);
                    if (p.getX() < minX) minX = p.getX();
                    if (p.getX() > maxX) maxX = p.getX();
                    if (p.getY() < minY) minY = p.getY();
                    if (p.getY() > maxY) maxY = p.getY();
                }
            }

            centerX = (minX + maxX) / 2;
            centerY = (minY + maxY) / 2;
            result = new PointInk(centerX, centerY);
        }
        return result;
    }
}
