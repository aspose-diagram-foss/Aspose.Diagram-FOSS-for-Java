package org.aspose.diagram;

/**
 * FormatTxt collection which contains the text of a shape.
 */
public class FormatTxtCollection extends Collection<FormatTxt> {

    FormatTxtCollection() {
        // empty constructor
    }

    /**
     * Add the FormatTxt object in the collection.
     *
     * @param item the FormatTxt item to add
     * @return the index at which the item was added
     */
    public int add(FormatTxt item) {
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the FormatTxt object from the collection.
     *
     * @param item the FormatTxt item to remove
     */
    public void remove(FormatTxt item) {
        getInnerList().remove(item);
    }

    /**
     * Contains the text of a shape with formatting.
     *
     * @return the pure text without formatting codes
     */
    String getPureText() {
        String value = "";
        for (FormatTxt formatTxt : getInnerList()) {
            if (formatTxt instanceof Fld) {
                String str = formatTxt.getValue();
                int index = str.indexOf(">");
                if (index != -1) {
                    String c = str.substring(index + 1);
                    int closeIndex = c.indexOf("<");
                    if (closeIndex != -1) {
                        String text = c.substring(0, closeIndex);
                        value += text;
                    }
                }
            }
            if (formatTxt instanceof Txt) {
                value += formatTxt.getValue();
            }
        }
        return value;
    }

    /**
     * Contains the text of a shape with formatting.
     *
     * @return the concatenated text of all FormatTxt items
     */
    public String getText() {
        String value = "";
        for (FormatTxt formatTxt : getInnerList()) {
            value += formatTxt.getValue();
        }
        return value;
    }

    /**
     * Set the text of a shape without formatting.
     *
     * @param text the text to set
     */
    public void setWholeText(String text) {
        getInnerList().clear();
        Txt txt = new Txt(text);
        getInnerList().add(txt);
    }
}
