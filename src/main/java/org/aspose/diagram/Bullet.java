package org.aspose.diagram;

/**
 * Determines the bullet style.
 */
public class Bullet {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value bullet value
     */
    public Bullet(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == BulletValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the bullet style.
     *
     * @return bullet value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the bullet style.
     *
     * @param value bullet value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return unit formula error
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Bullet) {
            Bullet other = (Bullet) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
    }

    /**
     * Serves as a hash function for a particular type.
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
