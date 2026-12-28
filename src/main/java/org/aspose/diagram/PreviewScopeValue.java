package org.aspose.diagram;

/**
 * Specifies whether the document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
 */
public final class PreviewScopeValue {
    // Prevent instantiation
    private PreviewScopeValue() {
    }

    /** First page. */
    public static final int FIRST_PAGE = 0;
    /** No preview. */
    public static final int NO_PREVIEW = 1;
    /** All pages. */
    public static final int ALL_PAGES = 2;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
