package org.aspose.diagram;

/**
 * Abstract class for formatting of text
 */
public abstract class FormatTxt {

    /**
     * Value
     *
     * @return the text value
     */
    public abstract String getValue();

    /**
     * Replace chars &amp; &lt; &gt; with correct ones
     *
     * @param value the original string
     * @return the string with XML‑escaped characters
     */
    protected String replaceTechChars(String value) {
        if (value == null) {
            return "";
        }
        value = value.replace("&", "&amp;");
        value = value.replace("<", "&lt;");
        value = value.replace(">", "&gt;");
        return value;
    }
}
