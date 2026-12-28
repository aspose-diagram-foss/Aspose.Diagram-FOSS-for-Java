package org.aspose.diagram;

import java.util.Iterator;

/**
 */
class OpcPackagePartCollection implements Iterable<OpcPackagePart> {
    private final SortedStringList<OpcPackagePart> mItems; 

    OpcPackagePartCollection() {
        // Have to use sorted string list to ensure the same order of items in .NET and Java so the golds are the same.
        mItems = new SortedStringList<OpcPackagePart>(false);
    }

    int getCount() {
        return mItems.getCount();
    }

    void add(OpcPackagePart part) {
        mItems.add(part.getName(), part);
    }

    boolean contains(String name) {
        return mItems.contains(name);
    }

    OpcPackagePart get(String name) {
        return mItems.get(name);
    }

    @Override
    public Iterator<OpcPackagePart> iterator() {
        return mItems.getValueList().iterator();
    }
}
