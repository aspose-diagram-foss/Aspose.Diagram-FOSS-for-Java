package org.aspose.diagram;

/**
 * Defines a minor font which is used in the font scheme.
 */
class MinorFontCollection extends TextFontCollection {

    /**
     * Constructor that forwards the parent node to the base class.
     */
    MinorFontCollection(Node parent) {
        super(parent);
    }

    /**
     * Overrides the NodeName property getter.
     *
     * @return the name of the XML node representing a minor font.
     */
    @Override
    String getNodeName() {
        return VsdxConst.Themes.MINOR_FONT;
    }
}
