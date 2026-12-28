package org.aspose.diagram;

/**
 */
class OpcPackagePart {
    private final String mName;
    private String mContentType;
    private Stream mStream;
    private final OpcRelationshipCollection mRels;

    OpcPackagePart(String partName, String contentType) {
        MiscUtils.checkHasChars(partName, "partName");

        this.mName = partName;
        this.mContentType = contentType;
        this.mStream = new MemoryStream();

        this.mRels = new OpcRelationshipCollection(partName);
    }

    void writeDebug(String fileName) {
        Stream dstStream = File.create(fileName);
        try {
            // reset position to start
            this.mStream.setPosition(0);
            MiscUtils.copyStream(this.mStream, dstStream);
            this.mStream.setPosition(0);
        } finally {
            this.mStream.close();
        }
    }

    /**
     * Retrieves the target for the specified relationship id.
     * If the target is external, removes the file:/// prefix.
     * If the target is internal, returns the absolute part name.
     */
    String getRelationshipTarget(String relId) {
        if (!MiscUtils.hasChars(relId))
            return "";

        OpcRelationship rel = this.mRels.getById(relId);
        if (rel == null)
            return "";

        if (rel.isExternal()) {
            String target = rel.getTarget();
            // RK File paths are stored with the protocol prefix in DOCX, but without it
            // in the model and other formats, therefore it is best to remove it.
            if (target.startsWith("file:///")) {
                target = target.replace("file:///", "");
                target = UriUtil.unescapeHref(target);
            }
            return target;
        } else {
            // An internal relationship.
            if (UriUtil.isSubAddressOnly(rel.getTarget())) {
                // I think this is used when target is a bookmark. In this case just return the name as is.
                return rel.getTarget();
            } else {
                // The target is another part, return its absolute name.
                return getRelatedPartName(rel);
            }
        }
    }

    /**
     * Gets the absolute name of the related (child) part from the specified relationship.
     * The relationship must be from the relationship collection of this part.
     * The relationship must be internal.
     */
    String getRelatedPartName(OpcRelationship rel) {
        if (rel.isExternal())
            throw new InvalidOperationException("An internal target is expected here.");

        return OpcPackageBase.makeAbsolute(this.mName, rel.getTarget());
    }

    /**
     * The name of the part (with name path).
     *
     * This seems to corresponds to "part name" as per the OPC specification,
     * that is "/segment1/segment2" (starts with "/").
     */
    String getName() {
        return this.mName;
    }

    /**
     * The extension of the part name (without the dot).
     */
    String getExtension() {
        String ext = Path.getExtension(this.mName);
        if (ext != null && ext.startsWith(".")) {
            ext = ext.substring(1);
        }
        return ext;
    }

    /**
     * The MIME type of the content stream.
     */
    String getContentType() {
        return this.mContentType;
    }

    void setContentType(String value) {
        this.mContentType = value;
    }

    /**
     * The content data stream of the part.
     *
     * If the package is loaded into memory (normal method), then this is a MemoryStream.
     * But if the package is loaded using the memory-optimized method, then this is a FileStream of a temporary file.
     */
    Stream getStream() {
        return this.mStream;
    }

    void setStream(Stream value) {
        this.mStream = value;
    }

    /**
     * This is part of the memory-optimized method. Allows to get the part as a memory stream.
     */
    MemoryStream getAsMemoryStream() {
        return MiscUtils.copyStreamIfNotMemory(this.mStream);
    }

    /**
     * Relationships for this package part.
     */
    OpcRelationshipCollection getRels() {
        return this.mRels;
    }
}
