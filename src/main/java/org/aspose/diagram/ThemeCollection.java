package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Contains the list of themes.
 */
class ThemeCollection extends Collection<Theme> {

    // Private fields
    private Node m_Node;

    ThemeCollection(Node parent) {
        this.m_Node = new ThemeCollectionNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DiagramConst.THEMES;
    }

    // Public methods
    /**
     * Add the Theme object in the collection.
     *
     * @param theme the theme to add
     * @return the index at which the theme was added
     */
    int add(Theme theme) {
        theme.getNode().setParent(this.getNode());
        this.getInnerList().add(theme);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Theme object from the collection.
     *
     * @param theme the theme to remove
     */
    void remove(Theme theme) {
        this.getInnerList().remove(theme);
    }

    Theme getThemeBySchemeId(int schemeId) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getSchemeID() == schemeId) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByColorSchemeId(int schemeId) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getColorScheme().getSchemeID() == schemeId) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByColorSchemeGuid(String schemeGuid) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getColorScheme().getSchemeGUID().toString().toUpperCase()
                    .equals(schemeGuid.toUpperCase())) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByFontSchemeId(int schemeId) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getFontScheme().getSchemeID() == schemeId) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByEffectSchemeId(int schemeId) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getEffectScheme().getSchemeID() == schemeId) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByConnectorSchemeId(int schemeId) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if (itemTheme.getConnectorScheme().getSchemeID() == schemeId) {
                return itemTheme;
            }
        }
        return null;
    }

    Theme getThemeByThemeProps(ThemeProps props) {
        for (Theme itemTheme : (ArrayList<Theme>) this.getInnerList()) {
            if ((itemTheme.getSchemeID() == props.getThemeIndex().getValue())
                    && (itemTheme.getColorScheme().getSchemeID() == props.getColorSchemeIndex().getValue())
                    && (itemTheme.getConnectorScheme().getSchemeID() == props.getConnectorSchemeIndex().getValue())
                    && (itemTheme.getEffectScheme().getSchemeID() == props.getEffectSchemeIndex().getValue())
                    && (itemTheme.getFontScheme().getSchemeID() == props.getFontSchemeIndex().getValue())) {
                return itemTheme;
            }
        }
        return null;
    }

    void confirmThemeImported(int themeIndex) throws Exception {
        Theme t1 = this.getThemeByColorSchemeId(themeIndex);
        Theme t2 = this.getThemeByConnectorSchemeId(themeIndex);
        Theme t3 = this.getThemeByEffectSchemeId(themeIndex);
        Theme t4 = this.getThemeByFontSchemeId(themeIndex);
        Theme t5 = this.getThemeBySchemeId(themeIndex);
        if (t1 == null || t2 == null || t3 == null || t4 == null || t5 == null) {
            String filepath = Theme.getThemeTemplateName(themeIndex);
            Theme theme = new Theme(this.getNode());
            theme.m_KeepFn = filepath;
            ThemeMapperVsdx themeReader = new ThemeMapperVsdx(theme,
                    new VsdxXmlHelperR(PalSystem.fetchResourceStream(filepath), false));
            themeReader.load();
            this.add(theme);
        }
    }


    static class ThemeCollectionNode extends Node {

        // Private fields
        private ThemeCollection m_obj;

        ThemeCollectionNode(ThemeCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ThemeCollectionNode(ThemeCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
