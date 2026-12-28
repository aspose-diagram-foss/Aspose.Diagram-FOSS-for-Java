package org.aspose.diagram;

/**
 * Represents a single metric block entry.
 */
class MetricBlockEntry {
    private int mPropertyTag;
    private int mLogicalMin;
    private int mLogicalMax;
    private byte mUnits;
    private float mResolution;

    int getPropertyTag() {
        return mPropertyTag;
    }

    void setPropertyTag(int value) {
        mPropertyTag = value;
    }

    int getLogicalMin() {
        return mLogicalMin;
    }

    void setLogicalMin(int value) {
        mLogicalMin = value;
    }

    int getLogicalMax() {
        return mLogicalMax;
    }

    void setLogicalMax(int value) {
        mLogicalMax = value;
    }

    byte getUnits() {
        return mUnits;
    }

    void setUnits(byte value) {
        mUnits = value;
    }

    float getResolution() {
        return mResolution;
    }

    void setResolution(float value) {
        mResolution = value;
    }
}
