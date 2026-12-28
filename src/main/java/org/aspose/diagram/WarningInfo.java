package org.aspose.diagram;

/**
 * Warning info
 */
public class WarningInfo {
    private int m_WarningType; 
    private String m_Description;

    /**
     * Create warning info.
     *
     * @param warningType warning type
     * @param description warning description
     */
    public WarningInfo(int warningType, String description) {
        this.m_WarningType = warningType;
        this.m_Description = description;
    }

    /**
     * Get warning type.
     *
     * @return warning type as int (originally WarningType enum)
     */
    public int getWarningType() {
        return this.m_WarningType;
    }

    /**
     * Get description of warning info.
     *
     * @return warning description
     */
    public String getDescription() {
        return this.m_Description;
    }
}
