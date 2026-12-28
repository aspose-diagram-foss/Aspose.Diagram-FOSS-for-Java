package org.aspose.diagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds a collection of drawing attributes.
 */
class DrawingAttributes implements Cloneable {
    static final double DEFAULT_WIDTH = 1.0;
    static final int DEFAULT_COLOR = -16777216;
    static final int DEFAULT_TIP = PenTip.BALL;
    static final boolean DEFAULT_FIT_TO_CURVE = false;
    static final boolean DEFAULT_IGNORE_PRESSURE = false;

    private double mWidth = DEFAULT_WIDTH;
    private int mColor = DEFAULT_COLOR;
    private int mTip = DEFAULT_TIP;
    private boolean mFitToCurve = DEFAULT_FIT_TO_CURVE;
    private boolean mIgnorePressure = DEFAULT_IGNORE_PRESSURE;
    private double mHeight = DEFAULT_WIDTH;

    double getWidth() {
        return mWidth;
    }

    void setWidth(double value) {
        mWidth = value;
    }

    int getColor() {
        return mColor;
    }

    void setColor(int value) {
        mColor = value;
    }

    int getTip() {
        return mTip;
    }

    void setTip(int value) {
        mTip = value;
    }

    boolean isFitToCurve() {
        return mFitToCurve;
    }

    void setFitToCurve(boolean value) {
        mFitToCurve = value;
    }

    boolean isIgnorePressure() {
        return mIgnorePressure;
    }

    void setIgnorePressure(boolean value) {
        mIgnorePressure = value;
    }

    double getHeight() {
        return mHeight;
    }

    void setHeight(double value) {
        mHeight = value;
    }

    @Override
    protected Object clone() {
        DrawingAttributes attrs = new DrawingAttributes();
        attrs.setWidth(this.getWidth());
        attrs.setColor(this.getColor());
        attrs.setTip(this.getTip());
        attrs.setFitToCurve(this.isFitToCurve());
        attrs.setIgnorePressure(this.isIgnorePressure());
        attrs.setHeight(this.getHeight());
        return attrs;
    }

    static DrawingAttributes fromTagList(List<DrawingAttribute> attributes) {
        DrawingAttributes da = new DrawingAttributes();
        for (DrawingAttribute attr : attributes) {
            switch (attr.getTag()) {
                case 18: // TAG_COLORREF
                    da.setColor((Integer) attr.getValue());
                    break;
                case 19: // TAG_PEN_WIDTH
                    da.setWidth((Float) attr.getValue());
                    da.setHeight(da.getWidth());
                    break;
                case 20: // TAG_PEN_HEIGHT
                    da.setHeight((Float) attr.getValue());
                    break;
                case 21: // TAG_PEN_TIP
                    da.setTip((Integer) attr.getValue());
                    break;
                case 22: // TAG_DRAWING_FLAGS
                    parseDrawingFlags((Integer) attr.getValue(), da);
                    break;
                case 0x48:
                    da.setColor((Integer) attr.getValue());
                    break;
                case 0x90:
                    da.setTip((Integer) attr.getValue());
                    break;
                case 0x45:
                    da.setWidth((Integer) attr.getValue() * 96.0 / 2540.0);
                    da.setHeight(da.getWidth());
                    break;
                case 0x46:
                    da.setHeight((Integer) attr.getValue() * 96.0 / 2540.0);
                    break;
                default:
                    // Unknown attribute – ignore
                    break;
            }
        }
        return da;
    }

    private static void parseDrawingFlags(int flags, DrawingAttributes da) {
        da.setFitToCurve((flags & 0x01) != 0);
        da.setIgnorePressure((flags & 0x02) != 0);
    }

    static int fromArgb(byte a, byte r, byte g, byte b) {
        return ((a & 0xFF) << 24) |
               ((r & 0xFF) << 16) |
               ((g & 0xFF) << 8) |
               (b & 0xFF);
    }

    void getArgb(byte[] out) {
        // out must be length 4: [a, r, g, b]
        out[0] = (byte) ((getColor() >> 24) & 0xFF);
        out[1] = (byte) ((getColor() >> 16) & 0xFF);
        out[2] = (byte) ((getColor() >> 8) & 0xFF);
        out[3] = (byte) (getColor() & 0xFF);
    }
}
