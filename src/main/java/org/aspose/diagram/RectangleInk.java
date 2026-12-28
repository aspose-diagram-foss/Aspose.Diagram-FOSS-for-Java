package org.aspose.diagram;

/**
 * Represents a rectangle in ink space.
 */
class RectangleInk {
    private int mLeft;
    private int mTop;
    private int mRight;
    private int mBottom;
    double width;
    double height;

    int getLeft() {
        return mLeft;
    }

    void setLeft(int value) {
        mLeft = value;
    }

    int getTop() {
        return mTop;
    }

    void setTop(int value) {
        mTop = value;
    }

    int getRight() {
        return mRight;
    }

    void setRight(int value) {
        mRight = value;
    }

    int getBottom() {
        return mBottom;
    }

    void setBottom(int value) {
        mBottom = value;
    }

    RectangleInk(int left, int top, int right, int bottom) {
        setLeft(left);
        setTop(top);
        setRight(right);
        setBottom(bottom);
        width = right - left;
        height = bottom - top;
    }
}
