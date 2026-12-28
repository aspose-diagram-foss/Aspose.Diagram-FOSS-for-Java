package org.aspose.diagram;

/**
 * Rule value.
 */
public class RuleValue {

    // Private fields
    private String m_Formula;
    private String m_Value;

    /**
     * Constructor.
     *
     * @param formula the formula string
     * @param value   the value string
     */
    public RuleValue(String formula, String value) {
        this.m_Formula = formula;
        this.m_Value = value;
    }

    boolean isDefault() {
        return m_Value.equals(ShareConst.EMPTY) && m_Formula.equals(ShareConst.EMPTY);
    }

    /**
     * Represents the element's formula. This attribute can contain one of the following strings:
     * "someFormula" if the formula exists locally, "No Formula" if the formula is locally deleted or blocked,
     * or "Inh" if the formula is inherited. If the attribute is not present, the element's formula is a simple constant.
     *
     * @return the formula string
     */
    public String getFormula() {
        return m_Formula;
    }

    /**
     * Sets the element's formula. This attribute can contain one of the following strings: "someFormula" if the formula exists locally, "No Formula" if the formula is locally deleted or blocked, or "Inh" if the formula is inherited. If the attribute is not present, the element's formula is a simple constant.
     *
     * @param formula the new element's formula. This attribute can contain one of the following strings: "someFormula" if the formula exists locally, "No Formula" if the formula is locally deleted or blocked, or "Inh" if the formula is inherited. If the attribute is not present, the element's formula is a simple constant.
     */
    public void setFormula(String formula) {
        this.m_Formula = formula;
    }

    /**
     * Rule value.
     *
     * @return the value string
     */
    public String getValue() {
        return m_Value;
    }

    /**
     * Sets the value.
     *
     * @param value the new value.
     */
    public void setValue(String value) {
        this.m_Value = value;
    }
}
