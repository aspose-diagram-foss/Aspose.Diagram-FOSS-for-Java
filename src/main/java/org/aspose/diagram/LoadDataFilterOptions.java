package org.aspose.diagram;

/**
 * Represents the options to filter data when loading diagram from template.
 * <p>
 * NOTE: This class was originally a C# enum. It has been converted to a
 * defined below to represent the original enum values.
 * </p>
 */
public final class LoadDataFilterOptions {
    // Prevent instantiation
    private LoadDataFilterOptions() {
    }

    /** Load all */
    public static final int ALL = 0x7FFFFFFF;
    /** Load document properties */
    public static final int DOCUMENT_PROPERTIES = 0x00000001;
    /** Load VBA projects */
    public static final int VBA = 0x00000002;
    /** Load SolutionXML */
    public static final int SOLUTION_XML = 0x00000004;
    /** Load Font */
    public static final int FONT = 0x00000008;
    /** Load Page foreground */
    public static final int FOREGROUND_PAGE = 0x00000010;
}
