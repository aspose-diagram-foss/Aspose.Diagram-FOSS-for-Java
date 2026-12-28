package org.aspose.diagram;

import java.util.Comparator;

/**
 * Compatibility interface for System.Collections.IComparer.
 * Extends java.util.Comparator so instances can be passed to TreeMap/Sort.
 */
interface IComparer extends Comparator<Object> {

    int compare(Object a, Object b);
}
