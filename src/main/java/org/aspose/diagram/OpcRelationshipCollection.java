package org.aspose.diagram;

import java.util.Iterator;

/**
 */
class OpcRelationshipCollection implements Iterable<OpcRelationship> {
    private final String mPartName;
    private final SortedStringList<OpcRelationship> mIdToRelTable;
    private final SortedStringList<OpcRelationship> mTargetToRelTable;
    private int mRelIdCounter = 1;

    OpcRelationshipCollection(String partName) {
        this.mPartName = partName;
        this.mIdToRelTable = new SortedStringList<OpcRelationship>(true);
        this.mTargetToRelTable = new SortedStringList<OpcRelationship>(false);
    }

    /**
     * Adds a relationship. Returns the relationship id.
     * If a relationship to the specified target already exists, returns the existing relationship id.
     */
    String add(String relType, String absoluteTarget, boolean isExternal) {
        if (isExternal) {
            // RK It looks like MS Word writes full URL with protocol for file paths.
            if (UriUtil.isFilePath(absoluteTarget)) {
                absoluteTarget = "file:///" + absoluteTarget;
                absoluteTarget = UriUtil.escapeHref(absoluteTarget);
            }
        } else {
            absoluteTarget = OpcPackage.makeRelative(mPartName, absoluteTarget);
        }

        OpcRelationship rel = mTargetToRelTable.get(absoluteTarget);
        if (rel != null) {
            // RK We are returning the existing relationship id and it is a good thing for OOXML files.
            // For example, the main document can refer to the same image multiple times,
            // it is just one relationship.
            return rel.getId();
        } else {
            String relId = String.format("rId%d", mRelIdCounter);
            mRelIdCounter++;

            add(relId, relType, absoluteTarget, isExternal);
            return relId;
        }
    }

    /**
     * This is used to add relationships when loading a package.
     * For resiliency purposes, if a duplicate id is encountered, it overrides the existing value.
     */
    void add(String relId, String relType, String absoluteTarget, boolean isExternal) {
        OpcRelationship rel = new OpcRelationship(relId, relType, absoluteTarget, isExternal);
        mIdToRelTable.put(relId, rel);
        mTargetToRelTable.put(absoluteTarget, rel);
    }

    /**
     * Gets relationship by its id. Returns null if not found.
     */
    OpcRelationship getById(String id) {
        return mIdToRelTable.get(id);
    }

    /**
     * Gets a first relationship that matches the specified relationship type.
     */
    OpcRelationship getFirstByType(String type) {
        for (OpcRelationship rel : mIdToRelTable.getValueList()) {
            if (rel.getType().equals(type)) {
                return rel;
            }
        }
        return null;
    }

    /**
     * Implements Iterable.iterator()
     */
    @Override
    public Iterator<OpcRelationship> iterator() {
        return mIdToRelTable.getValueList().iterator();
    }

    /**
     * Gets the number of relationships.
     */
    int getCount() {
        return mIdToRelTable.getCount();
    }

    int size() {
        return getCount();
    }

    /**
     * Gets the name of the part to which these relationships belong to.
     */
    String getPartName() {
        return mPartName;
    }
}
