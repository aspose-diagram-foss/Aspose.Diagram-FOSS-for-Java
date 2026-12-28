package org.aspose.diagram;

class DataRelationship {
    String originId;
    String id;
    String type;
    String target;
    String targetMode;
    int blipId;
    byte[] data;

    DataRelationship() {
        this.id = null;
        this.type = null;
        this.target = null;
        this.targetMode = null;
        this.blipId = -1;
    }

    int getBlipId(boolean addRef) {
        return this.blipId;
    }

    /** Java accessor for the public id field (used by ExpWholeImpl). */
    String getId() {
        return this.id;
    }

    DataRelationship(String id, String type, String target, String targetMode) {
        this.id = id;
        this.type = type;
        if (targetMode != null && targetMode.equals("External")
                && target != null && target.length() > 3 && target.charAt(1) == ':'
                && (target.charAt(2) == '/' || target.charAt(2) == '\\')
                && ((target.charAt(0) >= 'a' && target.charAt(0) <= 'z')
                    || (target.charAt(0) >= 'A' && target.charAt(0) <= 'Z'))) {
            target = "file:///" + target;
        }
        this.target = target;
        this.targetMode = targetMode;
    }
}
