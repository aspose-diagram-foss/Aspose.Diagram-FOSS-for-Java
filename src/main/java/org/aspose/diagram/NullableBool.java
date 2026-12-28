package org.aspose.diagram;

/**
 */
class NullableBool {
    // Private fields
    private boolean value;
    private boolean isDefined;

    boolean isValue() {
        return this.value;
    }

    void setValue(boolean value) {
        this.isDefined = true;
        this.value = value;
    }

    boolean isDefined() {
        return this.isDefined;
    }
}
