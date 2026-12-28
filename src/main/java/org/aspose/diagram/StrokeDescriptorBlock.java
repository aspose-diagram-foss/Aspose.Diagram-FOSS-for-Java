package org.aspose.diagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Describes a stroke descriptor block.
 */
class StrokeDescriptorBlock {
    private boolean mHasXData = true;
    private boolean mHasYData = true;
    private List<Integer> mPacketProperties = new ArrayList<Integer>();
    private int mButtonCount;
    private List<Integer> mButtonTags = new ArrayList<Integer>();
    private List<Integer> mStrokePropertyTags = new ArrayList<Integer>();

    boolean isHasXData() {
        return mHasXData;
    }

    void setHasXData(boolean value) {
        mHasXData = value;
    }

    boolean isHasYData() {
        return mHasYData;
    }

    void setHasYData(boolean value) {
        mHasYData = value;
    }

    List<Integer> getPacketProperties() {
        return mPacketProperties;
    }

    void setPacketProperties(List<Integer> value) {
        mPacketProperties = value;
    }

    int getButtonCount() {
        return mButtonCount;
    }

    void setButtonCount(int value) {
        mButtonCount = value;
    }

    List<Integer> getButtonTags() {
        return mButtonTags;
    }

    void setButtonTags(List<Integer> value) {
        mButtonTags = value;
    }

    List<Integer> getStrokePropertyTags() {
        return mStrokePropertyTags;
    }

    void setStrokePropertyTags(List<Integer> value) {
        mStrokePropertyTags = value;
    }
}
