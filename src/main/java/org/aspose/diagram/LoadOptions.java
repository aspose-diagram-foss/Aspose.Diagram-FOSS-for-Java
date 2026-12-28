package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Locale;

/**
 * Allows to specify additional options when loading a diagram into a Diagram object.
 */
public class LoadOptions {

    // Private fields
    private int format = LoadFileFormat.VSDX; // default format
    private ArrayList pages = new ArrayList();

    boolean m_IsCloudEvaluated = true;

    private LoadFilter m_LoadFilter = new LoadFilter();
    private AbstractInterruptMonitor m_InterruptMonitor;
    private Locale m_CultureInfo;

    /**
     * Initializes a new instance of this class with default values.
     */
    public LoadOptions() {
        // default constructor
    }

    /**
     * Initializes a new instance of this class with the format specified.
     *
     * @param format load file format (int constant from LoadFileFormat)
     */
    public LoadOptions(int format) {
        this.format = format;
    }

    /**
     * Specifies the format of the diagram to be loaded.
     * Default is LoadFileFormat.VSDX.
     *
     * @return the load format
     */
    public int getLoadFormat() {
        return this.format;
    }

    /**
     * Sets the format of the diagram to be loaded.
     *
     * @param value the load format (int constant from LoadFileFormat)
     */
    public void setLoadFormat(int value) {
        this.format = value;
    }

    /**
     * Gets the list of page indices to be loaded.
     *
     * @return the pages list
     */
    public ArrayList getPages() {
        return this.pages;
    }

    /**
     * Sets the list of page indices to be loaded.
     *
     * @param value the pages list
     */
    public void setPages(ArrayList value) {
        this.pages = value;
    }

    /**
     * Gets the filter that denotes how to load data.
     *
     * @return the load filter
     */
    public LoadFilter getLoadFilter() {
        return m_LoadFilter;
    }

    /**
     * Sets the filter that denotes how to load data.
     *
     * @param value the load filter
     */
    public void setLoadFilter(LoadFilter value) {
        m_LoadFilter = value;
    }

    /**
     * Gets the interrupt monitor.
     *
     * @return the interrupt monitor
     */
    public AbstractInterruptMonitor getInterruptMonitor() {
        return m_InterruptMonitor;
    }

    /**
     * Sets the interrupt monitor.
     *
     * @param value the interrupt monitor
     */
    public void setInterruptMonitor(AbstractInterruptMonitor value) {
        m_InterruptMonitor = value;
    }

    /**
     * Gets the system culture info at the time the file was loaded.
     *
     * @return the culture info
     */
    public Locale getCultureInfo() {
        return m_CultureInfo;
    }

    /**
     * Sets the system culture info at the time the file was loaded.
     *
     * @param value the culture info
     */
    public void setCultureInfo(Locale value) {
        m_CultureInfo = value;
    }
}
