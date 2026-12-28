package org.aspose.diagram;

/**
 */
class NullableString {

    // Private fields
    private String value;
    private boolean isDefined;

    String getValue() {
        return this.value;
    }

    void setValue(String value) {
        this.isDefined = true;
        this.value = value;
    }

    boolean isDefined() {
        return this.isDefined;
    }
}
