package org.aspose.diagram;

/**
 * Encapsulates properties related to validation for the document.
 */
public class ValidationProperties {

    // Private fields
    private DateTime m_LastValidated;
    private int m_ShowIgnored;

    /**
     * Constructor.
     *
     * @param lastValidated the date and time the document was last validated
     * @param showIgnored   whether to show ignored validation issues
     */
    public ValidationProperties(DateTime lastValidated, int showIgnored) {
        this.m_LastValidated = lastValidated;
        this.m_ShowIgnored = showIgnored;
    }

    boolean isDefault() {
        return m_LastValidated.equals(ShareConst.dateDefault) && m_ShowIgnored == ShareConst.BOOL_DEFAULT;
    }

    /**
     * Gets the date and time the document was last validated.
     *
     * @return the last validated date and time
     */
    public DateTime getLastValidated() {
        return m_LastValidated;
    }

    /**
     * Sets the date and time the document was last validated.
     *
     * @param value the new last validated date and time
     */
    public void setLastValidated(DateTime value) {
        this.m_LastValidated = value;
    }

    /**
     * Gets whether to show ignored validation issues in the Issues window.
     *
     * @return the BOOL value indicating show ignored flag
     */
    public int getShowIgnored() {
        return m_ShowIgnored;
    }

    /**
     * Sets whether to show ignored validation issues in the Issues window.
     *
     * @param value the BOOL value to set
     */
    public void setShowIgnored(int value) {
        this.m_ShowIgnored = value;
    }
}
