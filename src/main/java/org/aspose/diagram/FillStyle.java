package org.aspose.diagram;

/**
 * This element specifies a theme scheme fill.
 * there are 6 subclass, (ISO/IEC29500: 2008)
 * blipFill (Picture Fill)	§20.1.8.14
 * gradFill(Gradient Fill)    §20.1.8.33
 * grpFill(Group Fill)    §20.1.8.35
 * noFill(No Fill)    §20.1.8.44
 * pattFill(Pattern Fill) §20.1.8.47
 * solidFill(Solid Fill)  §20.1.8.54
 */
abstract class FillStyle {
    // Private fields
    private int m_IX;

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    boolean isDefault() {
        // Original implementation always returns false
        return false;
    }

    abstract Node getNode();

    abstract String getNodeName();
}
