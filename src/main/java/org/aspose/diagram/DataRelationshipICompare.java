package org.aspose.diagram;

import java.util.Comparator;

class DataRelationshipICompare implements Comparator<Object> {
    @Override
    public int compare(Object obj1, Object obj2) {
        DataRelationship a1 = (DataRelationship) obj1;
        DataRelationship a2 = (DataRelationship) obj2;

        int a1Id = OpenXMLUtil.getStringEndNumber(a1.id);
        int a2Id = OpenXMLUtil.getStringEndNumber(a2.id);
        if (a1Id > a2Id) {
            return 1;
        } else if (a2Id > a1Id) {
            return -1;
        } else {
            return 0;
        }
    }
}
