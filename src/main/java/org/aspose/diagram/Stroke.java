package org.aspose.diagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single stroke.
 */
class Stroke {
    private int mDrawingAttributesIndex;
    private int mStrokeDescriptorIndex;
    private int mTransformIndex;
    private int mMetricIndex;
    private int mPointCount;
    private List<PointInk> mPoints = new ArrayList<PointInk>();
    private DrawingAttributes mAttributes = new DrawingAttributes();
    private List<Integer> mXCoordinates;
    private List<Integer> mYCoordinates;
    private List<StrokeProperty> mProperties = new ArrayList<StrokeProperty>();

    int getDrawingAttributesIndex() {
        return mDrawingAttributesIndex;
    }

    void setDrawingAttributesIndex(int value) {
        mDrawingAttributesIndex = value;
    }

    int getStrokeDescriptorIndex() {
        return mStrokeDescriptorIndex;
    }

    void setStrokeDescriptorIndex(int value) {
        mStrokeDescriptorIndex = value;
    }

    int getTransformIndex() {
        return mTransformIndex;
    }

    void setTransformIndex(int value) {
        mTransformIndex = value;
    }

    int getMetricIndex() {
        return mMetricIndex;
    }

    void setMetricIndex(int value) {
        mMetricIndex = value;
    }

    int getPointCount() {
        return mPointCount;
    }

    void setPointCount(int value) {
        mPointCount = value;
    }

    List<PointInk> getPoints() {
        return mPoints;
    }

    void setPoints(List<PointInk> value) {
        mPoints = value;
    }

    DrawingAttributes getAttributes() {
        return mAttributes;
    }

    void setAttributes(DrawingAttributes value) {
        mAttributes = value;
    }

    List<Integer> getXCoordinates() {
        return mXCoordinates;
    }

    void setXCoordinates(List<Integer> value) {
        mXCoordinates = value;
    }

    List<Integer> getYCoordinates() {
        return mYCoordinates;
    }

    void setYCoordinates(List<Integer> value) {
        mYCoordinates = value;
    }

    List<StrokeProperty> getProperties() {
        return mProperties;
    }

    void setProperties(List<StrokeProperty> value) {
        mProperties = value;
    }
}
