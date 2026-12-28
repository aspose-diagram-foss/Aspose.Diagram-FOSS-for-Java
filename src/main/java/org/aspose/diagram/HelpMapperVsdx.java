package org.aspose.diagram;

/**
 * Mapper for Help class (XML).
 */
class HelpMapperVsdx extends VsdxMapper {

    // Private field
    private Help m_Help;

    /**
     * Constructor.
     *
     * @param help       the Help instance
     * @param xmlHelper  the VsdxXmlHelper instance
     */
    HelpMapperVsdx(Help help, VsdxXmlHelper xmlHelper) {
        super(help.getNode(), xmlHelper);
        this.m_Help = help;
    }

    /**
     * Loads child elements based on the element name.
     *
     * @param value the element name
     */
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.HelpConst.HELP_TOPIC:
                loadHelpTopic();
                break;
            case DGConst.HelpConst.COPYRIGHT:
                loadCopyright();
                break;
            default:
                // No action for other values
                break;
        }
    }


    /**
     * Loads the HelpTopic value.
     */
    void loadHelpTopic() {
        loadValue(m_Help.getHelpTopic());
    }

    /**
     * Loads the Copyright value.
     */
    void loadCopyright() {
        loadValue(m_Help.getCopyright());
    }

    
}
