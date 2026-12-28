package org.aspose.diagram;

/**
 * Represents a single drawing attribute (tag/value pair).
 */
class DrawingAttribute {
    private int mTag;
    private Object mValue;

    int getTag() {
        return mTag;
    }

    void setTag(int value) {
        mTag = value;
    }

    Object getValue() {
        return mValue;
    }

    void setValue(Object value) {
        mValue = value;
    }

    DrawingAttribute(int tag, Object value) {
        setTag(tag);
        setValue(value);
    }
}
