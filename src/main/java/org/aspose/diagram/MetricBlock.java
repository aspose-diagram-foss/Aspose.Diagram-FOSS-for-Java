package org.aspose.diagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Holds metric blocks.
 */
class MetricBlock {
    private List<MetricBlockEntry> mEntries = new ArrayList<MetricBlockEntry>();

    List<MetricBlockEntry> getEntries() {
        return mEntries;
    }

    void setEntries(List<MetricBlockEntry> value) {
        mEntries = value;
    }
}
