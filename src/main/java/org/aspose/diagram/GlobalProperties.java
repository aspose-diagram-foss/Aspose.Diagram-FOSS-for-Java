package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

/**
 * Holds global ink properties.
 */
class GlobalProperties {
    private RectangleInk mInkSpaceRectangle;
    private Hashtable mGuidTable = new Hashtable();
    private List<DrawingAttributes> mDrawingAttributesTable = new ArrayList<DrawingAttributes>();
    private List<StrokeDescriptorBlock> mStrokeDescriptorTable = new ArrayList<StrokeDescriptorBlock>();
    private List<TransformBlock> mTransformTable = new ArrayList<TransformBlock>();
    private List<MetricBlock> mMetricTable = new ArrayList<MetricBlock>();
    private List<CustomProperty> mCustomProperties = new ArrayList<CustomProperty>();
    private SizeInk mHimetricSize;
    private List<Integer> mStrokeIds;

    RectangleInk getInkSpaceRectangle() {
        return mInkSpaceRectangle;
    }

    void setInkSpaceRectangle(RectangleInk value) {
        mInkSpaceRectangle = value;
    }

    Hashtable getGuidTable() {
        return mGuidTable;
    }

    void setGuidTable(Hashtable value) {
        mGuidTable = value;
    }

    List<DrawingAttributes> getDrawingAttributesTable() {
        return mDrawingAttributesTable;
    }

    void setDrawingAttributesTable(List<DrawingAttributes> value) {
        mDrawingAttributesTable = value;
    }

    List<StrokeDescriptorBlock> getStrokeDescriptorTable() {
        return mStrokeDescriptorTable;
    }

    void setStrokeDescriptorTable(List<StrokeDescriptorBlock> value) {
        mStrokeDescriptorTable = value;
    }

    List<TransformBlock> getTransformTable() {
        return mTransformTable;
    }

    void setTransformTable(List<TransformBlock> value) {
        mTransformTable = value;
    }

    List<MetricBlock> getMetricTable() {
        return mMetricTable;
    }

    void setMetricTable(List<MetricBlock> value) {
        mMetricTable = value;
    }

    List<CustomProperty> getCustomProperties() {
        return mCustomProperties;
    }

    void setCustomProperties(List<CustomProperty> value) {
        mCustomProperties = value;
    }

    SizeInk getHimetricSize() {
        return mHimetricSize;
    }

    void setHimetricSize(SizeInk value) {
        mHimetricSize = value;
    }

    List<Integer> getStrokeIds() {
        return mStrokeIds;
    }

    void setStrokeIds(List<Integer> value) {
        mStrokeIds = value;
    }
}
