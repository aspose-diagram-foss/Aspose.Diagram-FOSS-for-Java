package org.aspose.diagram;

class ExpHelp {
    private Help m_help;
    private XmlTextWriter m_writer;

    ExpHelp(Help help, XmlTextWriter writer) {
        this.m_help = help;
        this.m_writer = writer;
    }

    void write() {
        writeHelpTopic();
        writeCopyright();
    }

    void writeHelpTopic() {
        m_writer.saveValue(DGConst.HelpConst.HELP_TOPIC, m_help.getHelpTopic());
    }

    void writeCopyright() {
        m_writer.saveValue(DGConst.HelpConst.COPYRIGHT, m_help.getCopyright());
    }
}
