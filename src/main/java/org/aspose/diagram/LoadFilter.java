package org.aspose.diagram;

/**
 * Represents the filter that provides options for loading data when loading diagram from template.
 *
 * <p>User may specify the filter options or implement their own LoadFilter to specify how to load data.</p>
 *
 * <pre>
 * LoadOptions opts = new LoadOptions();
 * opts.setLoadFilter(new LoadFilterPage());
 * Diagram diagram = new Diagram("template.vsdx", opts);
 * // Custom LoadFilter implementation
 * class LoadFilterPage extends LoadFilter {
 *     {@code @Override}
 *     public void startPage(Page page) {
 *         if (page.getName().equals("Page-1")) {
 *             setLoadDataFilterOptions(LoadDataFilterOptions.ALL);
 *         } else {
 *             setLoadDataFilterOptions(LoadDataFilterOptions.DOCUMENT_PROPERTIES);
 *         }
 *     }
 * }
 * </pre>
 */
public class LoadFilter {
    /**
     * The default filter options used by this filter.
     */
    private int m_LoadDataFilterOptions;

    /**
     * Constructs one LoadFilter with default filter options LoadDataFilterOptions.All.
     */
    public LoadFilter() {
        // LoadDataFilterOptions.ALL is the int constant representing the enum value.
        this.m_LoadDataFilterOptions = LoadDataFilterOptions.ALL;
    }

    /**
     * Constructs one LoadFilter with given filter options.
     *
     * @param opts the default filter options
     */
    public LoadFilter(int opts) {
        this.m_LoadDataFilterOptions = opts;
    }

    /**
     * The filter options to denote what data should be loaded.
     *
     * @return the current filter options
     */
    public int getLoadDataFilterOptions() {
        return this.m_LoadDataFilterOptions;
    }

    /**
     * Sets the filter options to denote what data should be loaded.
     *
     * @param value the new filter options
     */
    public void setLoadDataFilterOptions(int value) {
        this.m_LoadDataFilterOptions = value;
    }

    
}
