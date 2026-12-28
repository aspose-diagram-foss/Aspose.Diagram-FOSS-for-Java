package org.aspose.diagram;

import java.io.*;
import java.util.*;

/**
 * Base class for FlatOpcPackage and OpcPackage.
 */
abstract class OpcPackageBase {
    static final String ROOT_PART_NAME = "/";
    static final String STEP_UP_SEGMENT = "../";

    private final OpcRelationshipCollection mRels = new OpcRelationshipCollection(ROOT_PART_NAME);
    private final OpcPackagePartCollection mParts = new OpcPackagePartCollection();

    /**
     * Loads all relationship parts in the package.
     */
    void loadRelationships() {
        for (OpcPackagePart part : mParts) {
            // Relationship parts will have names like "/word/_rels/document.xml.rels" or "/_rels/.rels"
            if ("rels".equals(part.getExtension())) {
                // Remove "/_rels" and ".rels" and we end up with the name of the source part.
                String sourcePartName = part.getName().replace("/_rels", "").replace(".rels", "");
                if ("/".equals(sourcePartName)) {
                    readRelationships(part, mRels);
                } else {
                    OpcPackagePart srcPart = fetchPartByName(sourcePartName);
                    if (srcPart != null) {
                        readRelationships(part, srcPart.getRels());
                    }
                }
            }
        }
    }

    /**
     * Reads relationships from the specified part into the specified relationship collection.
     */
    private static void readRelationships(OpcPackagePart part, OpcRelationshipCollection rels) {
        AnyXmlReader partReader = new AnyXmlReader(part.getStream().getInputStream());
        while (partReader.readChild("Relationships")) {
            String localName = partReader.getLocalName();
            if ("Relationship".equals(localName)) {
                // Example:
                //   <Relationship Id="rId1" Type="http://.../attachedTemplate" Target="file:///C:\...\template1.dot" TargetMode="External"/>
                String id = null;
                String type = null;
                String target = null;
                boolean isExternal = false;

                while (partReader.moveToNextAttribute()) {
                    String attrName = partReader.getLocalName();
                    if ("Id".equals(attrName)) {
                        id = partReader.getValue();
                    } else if ("Type".equals(attrName)) {
                        type = partReader.getValue();
                    } else if ("Target".equals(attrName)) {
                        target = partReader.getValue();
                    } else if ("TargetMode".equals(attrName)) {
                        isExternal = "External".equals(partReader.getValue());
                    }
                }

                rels.add(id, type, target, isExternal);
            } else {
                partReader.ignoreElement();
            }
        }
    }

    /** Gets the collection of all parts in the package (including Content_Types.xml and rels). */
    OpcPackagePartCollection getParts() {
        return mParts;
    }

    /** Gets the relationships collection for this package. */
    OpcRelationshipCollection getRels() {
        return mRels;
    }

    /** Gets a part by name or returns null if the part does not exist. */
    OpcPackagePart getPartByName(String name) {
        return mParts.get(name);
    }

    /** Gets a part by name or returns null if the part does not exist (no exception thrown). */
    OpcPackagePart fetchPartByName(String name) {
        OpcPackagePart result = getPartByName(name);
        return result;
    }

    /**
     * Proper way of getting singleton parts by relationship type.
     * @param parentPart The parent part of the part we are getting. Null if the parent is the package.
     * @param relType    The relationship type from the parent to the child part.
     * @return The child part or null.
     */
    OpcPackagePart getPartByRelationshipType(OpcPackagePart parentPart, String relType) {
        OpcRelationshipCollection rels;
        String rootName;
        if (parentPart == null) {
            rels = mRels;
            rootName = ROOT_PART_NAME;
        } else {
            rels = parentPart.getRels();
            rootName = parentPart.getName();
        }

        OpcRelationship rel = rels.getFirstByType(relType);
        if (rel != null) {
            return fetchPartByName(makeAbsolute(rootName, rel.getTarget()));
        } else {
            return null;
        }
    }

    /** Same as getPartByRelationshipType but throws if the part cannot be found. */
    OpcPackagePart fetchPartByRelationshipType(OpcPackagePart parentPart, String relType) {
        OpcPackagePart result = getPartByRelationshipType(parentPart, relType);
        if (result == null) {
            throw new InvalidOperationException(String.format("Cannot find target of relationship '%s'", relType));
        } else {
            return result;
        }
    }

    /**
     * Creates a package part that is a child of the specified part.
     * Adds the part to the collection and adds a relationship from the parent part to the created part.
     */
    OpcPackagePart createChildPart(OpcPackagePart parentPart,
                                           String childPartName,
                                           String contentType,
                                           String relType) {
        String[] dummyRelId = new String[1];
        OpcPackagePart part = createChildPart(parentPart, childPartName, contentType, relType, dummyRelId);
        return part;
    }

    /**
     * Same as above, but also returns the id of the created relationship.
     */
    OpcPackagePart createChildPart(OpcPackagePart parentPart,
                                           String childPartName,
                                           String contentType,
                                           String relType,
                                           String[] relId) {
        if (parentPart != null) {
            childPartName = makeAbsolute(parentPart.getName(), childPartName);
        }

        OpcPackagePart childPart = new OpcPackagePart(childPartName, contentType);
        mParts.add(childPart);

        OpcRelationshipCollection rels = (parentPart != null) ? parentPart.getRels() : mRels;
        relId[0] = rels.add(relType, childPart.getName(), false);

        return childPart;
    }

    /** When overridden saves package to stream. */
    void save(Stream stream) {
        // No default implementation.
    }

    /**
     * Makes the specified target relative to the part name.
     * Adds the "../" segments as appropriate.
     * If target is already relative, return as is.
     */
    static String makeRelative(String parentPartName, String targetName) {
        if (!targetName.startsWith("/")) {
            return targetName;
        }

        // Find the position where the difference starts.
        int lastSlashIdx = 0;
        int maxIdx = Math.min(parentPartName.length(), targetName.length());
        for (int i = 0; i < maxIdx; i++) {
            if (parentPartName.charAt(i) == '/') {
                lastSlashIdx = i;
            }
            if (parentPartName.charAt(i) != targetName.charAt(i)) {
                break;
            }
        }

        // Add enough ../ to cover for the remaining segments in the parent part name.
        int diffStartIdx = lastSlashIdx + 1;
        StringBuilder result = new StringBuilder();
        for (int i = diffStartIdx; i < parentPartName.length(); i++) {
            if (parentPartName.charAt(i) == '/') {
                result.append(STEP_UP_SEGMENT);
            }
        }

        // Add the remainder of the target name.
        result.append(targetName.substring(diffStartIdx));

        return result.toString();
    }

    /**
     * Builds a complete target name out of a relative target name.
     * Resolves the "../" segments in the part name.
     * If target name is absolute, returns it as is.
     * If target name is "NULL", returns empty string.
     */
    static String makeAbsolute(String parentPartName, String targetName) {
        if (targetName.startsWith("/")) {
            return targetName;
        }

        // AN (FIX 8253) In some cases rels Target can be equals "NULL" or "null"
        // MS Word does not throws when encounters such target as image uri, so we should not throw as well
        // such resource is not reachable anyway, so return an empty string
        if (MiscUtils.equalsIgnoreCase(targetName, "NULL")) {
            return "";
        }

        String result = removeLastSegment(parentPartName);

        int pos = 0;
        while (true) {
            int newPos = targetName.indexOf(STEP_UP_SEGMENT, pos);
            if (newPos >= pos) {
                // This code is for an unlikely case when the target name contains /../ in the middle,
                // for example "aaa/../bbb". It will copy "aaa/" to the output.
                if (newPos > pos) {
                    result += targetName.substring(pos, newPos);
                }

                // Execute the step up.
                result = removeLastSegment(result);
                pos = newPos + STEP_UP_SEGMENT.length();
            } else {
                // Flush the remainder of the target name to the result.
                result += targetName.substring(pos);
                return result;
            }
        }
    }

    /**
     * Removes the last segment from a path. Segments must be separated by "/" slashes.
     * If a slash is at the end of the string, it is not counted as a segment (e.g. ignored).
     */
    private static String removeLastSegment(String s) {
        if (!MiscUtils.hasChars(s)) {
            return s;
        }

        if (s.equals(ROOT_PART_NAME)) {
            return s;
        }

        int startIdx = s.length() - 1;
        for (int i = startIdx; i >= 0; i--) {
            if (s.charAt(i) == '/' && i < startIdx) {
                return s.substring(0, i + 1);
            }
        }

        return "";
    }
}
