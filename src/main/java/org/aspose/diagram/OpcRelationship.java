package org.aspose.diagram;

/**
 * Represents an OPC relationship.
 */
class OpcRelationship {
    private final String mId;
    private final String mType;
    private final String mTarget;
    private final boolean mIsExternal;

    OpcRelationship(String id, String type, String target, boolean isExternal) {
        // Check that arguments are not empty.
        MiscUtils.checkHasChars(id, "id");
        MiscUtils.checkHasChars(type, "type");
        MiscUtils.checkHasChars(target, "target");

        this.mId = id;
        this.mTarget = target;
        this.mType = type;
        this.mIsExternal = isExternal;
    }

    /**
     * Gets the relationship identifier.
     */
    String getId() {
        return mId;
    }

    /**
     * Gets the relationship type.
     */
    String getType() {
        return mType;
    }

    /**
     * This value is as read from the package (escaped URI).
     *
     * When the target is internal, can be absolute or relative.
     * If absolute, then it basically equals the target part name.
     * If relative, it needs to be converted to absolute to form a complete target part name.
     *
     * When the target is external, this is probably always absolute.
     */
    String getTarget() {
        return mTarget;
    }

    /**
     * Indicates whether the target is external.
     */
    boolean isExternal() {
        return mIsExternal;
    }
}
