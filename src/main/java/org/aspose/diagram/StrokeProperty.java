package org.aspose.diagram;

/**
 * Represents a stroke property (tag/data pair).
 */
class StrokeProperty {
    private int mTag;
    private byte[] mData;

    int getTag() {
        return mTag;
    }

    void setTag(int value) {
        mTag = value;
    }

    byte[] getData() {
        return mData;
    }

    void setData(byte[] value) {
        mData = value;
    }

    StrokeProperty(int tag, byte[] data) {
        setTag(tag);
        setData(data);
    }
}
