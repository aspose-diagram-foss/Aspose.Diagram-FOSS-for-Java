package org.aspose.diagram;

/**
 * Text of the shape
 */
public class Txt extends FormatTxt {
    // Private field
    private String m_value;

    /**
     * Constructor
     *
     * @param value Text of the shape.
     */
    public Txt(String value) {
        this.m_value = value;
    }

    /**
     * Value
     *
     * @return the processed text value
     */
    @Override
    public String getValue() {
        return replaceTechChars(this.m_value);
    }

    /**
     * Contains the text of a shape.
     *
     * @return the raw text
     */
    public String getText() {
        return this.m_value;
    }

    /**
     * Sets the text of the shape.
     *
     * @param value the new text
     */
    public void setText(String value) {
        this.m_value = value;
    }
}
