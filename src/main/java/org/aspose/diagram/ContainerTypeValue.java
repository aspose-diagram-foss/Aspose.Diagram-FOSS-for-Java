package org.aspose.diagram;

/**
 * May be one of the following values: Document, Page, or Master. Only relevant when WindowType is specified as Drawing or Sheet.
 */
public final class ContainerTypeValue {
    // Prevent instantiation
    private ContainerTypeValue() {
    }

    /** Document. */
    public static final int DOCUMENT = 0;
    /** Page. */
    public static final int PAGE = 1;
    /** Master. */
    public static final int MASTER = 2;
    /** Style. */
    public static final int STYLE = 3;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
