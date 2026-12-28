package org.aspose.diagram;

/**
 * Defines a major font which is used in the font scheme.
 */
class MajorFontCollection extends TextFontCollection {

    MajorFontCollection(Node parent) {
        super(parent);
    }

    @Override
    String getNodeName() {
        return VsdxConst.Themes.MAJOR_FONT;
    }
}
