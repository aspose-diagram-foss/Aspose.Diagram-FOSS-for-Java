package org.aspose.diagram;

/**
 * Represents a size in HIMETRIC units.
 */
class SizeInk {
    private int mWidth;
    private int mHeight;

    int getWidth() {
        return mWidth;
    }

    void setWidth(int value) {
        mWidth = value;
    }

    int getHeight() {
        return mHeight;
    }

    void setHeight(int value) {
        mHeight = value;
    }

    SizeInk(int width, int height) {
        setWidth(width);
        setHeight(height);
    }
}
