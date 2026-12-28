package org.aspose.diagram;

/**
 * Abstract class for the x- and y-coordinates.
 */
public abstract class Coordinate implements java.lang.Cloneable {

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public abstract int getIX();

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param ix the new zero-based index of the element within its parent element.
     */
    public abstract void setIX(int ix);

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public abstract int getDel();

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param del the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public abstract void setDel(int del);

    abstract Node getNode();

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        // MemberwiseClone has no direct Java equivalent; using Object.clone() for shallow copy.
        Object copy;
        try {
            copy = super.clone();
        } catch (CloneNotSupportedException e) {
            // This should not happen because we implement java.lang.Cloneable
            throw new RuntimeException(e);
        }
        CloneHelper.createDeepCopy(copy);
        return copy;
    }
}
