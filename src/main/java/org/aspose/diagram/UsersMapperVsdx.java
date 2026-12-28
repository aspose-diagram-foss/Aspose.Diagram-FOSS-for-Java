package org.aspose.diagram;

/**
 * Mapper for User class (Vsdx).
 */
class UsersMapperVsdx extends VsdxMapperSection {

    // Private fields
    private User m_User;
    private UserCollection m_Users;

    // Public constructor
    UsersMapperVsdx(Node parentNode, UserCollection users, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Users = users;
    }

    // Protected overridden methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) { // some element exist
            if (element.getValue().equals(VsdxConst.ROW)) {
                newUser();
            } else if (element.getValue().equals(DGConst.UserConst.VALUE)) {
                loadValue();
            } else if (element.getValue().equals(DGConst.UserConst.PROMPT)) {
                loadPrompt();
            }
        }
    }

    @Override
    protected void readAttributes() {

    }

    // Public methods
    void newUser() {
        m_User = new User(this.getNode());
        m_User.setName(getXmlHelperR().readAttribute(VsdxConst.LOCAL_NAME, m_User.getName()));
        m_User.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_User.getDel()));
        m_User.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, m_User.getNameU()));
        m_User.setID(m_Users.add(m_User) + 1);

        if (m_User.getNameU().length() > 0 && (m_User.getName() == null || m_User.getName().length() == 0)) {
            m_User.setName(m_User.getNameU());
        }
    }

    void loadValue() {
        loadValue(m_User.getValue().getUfev());
        m_User.getValue().setVal(getXmlHelperR().readAttribute(VsdxConst.V, m_User.getValue().getVal()));
    }

    void loadPrompt() {
        loadValue(m_User.getPrompt());
    }

}
