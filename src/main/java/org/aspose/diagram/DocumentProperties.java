package org.aspose.diagram;

import java.util.Date;

/**
 * Contains document property elements such as the document's title, author, and so on.
 */
public class DocumentProperties {

    // Private fields
    private String m_Title = ShareConst.EMPTY;
    private String m_Subject = ShareConst.EMPTY;
    private String m_Creator = ShareConst.EMPTY;
    private String m_Manager = ShareConst.EMPTY;
    private String m_Company = ShareConst.EMPTY;
    private String m_Category = ShareConst.EMPTY;
    private String m_Keywords = ShareConst.EMPTY;
    private String m_Desc = ShareConst.EMPTY;
    private String m_HyperlinkBase = ShareConst.EMPTY;
    private String m_AlternateNames = ShareConst.EMPTY;
    private String m_Template = ShareConst.EMPTY;
    private String m_BuildNumberCreated = ShareConst.EMPTY;
    private String m_BuildNumberEdited = ShareConst.EMPTY;
    private String m_Language = ShareConst.EMPTY;
    private byte[] m_PreviewPicture = null;
    private CustomPropCollection m_CustomProps;

    private Date m_TimeCreated = ShareConst.DateDefault;
    private Date m_TimeSaved = ShareConst.DateDefault;
    private Date m_TimeEdited = ShareConst.DateDefault;
    private Date m_TimePrinted = ShareConst.DateDefault;
    private Node m_Node;

    /**
     */
    DocumentProperties(Node parent) {
        this.m_Node = new DocumentPropertiesNode(this, parent);
        this.m_CustomProps = new CustomPropCollection(getNode());
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DocPropConst.DOCUMENT_PROPERTIES;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Title.equals(ShareConst.EMPTY) &&
               m_Subject.equals(ShareConst.EMPTY) &&
               m_Creator.equals(ShareConst.EMPTY) &&
               m_Manager.equals(ShareConst.EMPTY) &&
               m_Company.equals(ShareConst.EMPTY) &&
               m_Category.equals(ShareConst.EMPTY) &&
               m_Keywords.equals(ShareConst.EMPTY) &&
               m_Desc.equals(ShareConst.EMPTY) &&
               m_HyperlinkBase.equals(ShareConst.EMPTY) &&
               m_AlternateNames.equals(ShareConst.EMPTY) &&
               m_Template.equals(ShareConst.EMPTY) &&
               m_BuildNumberCreated.equals(ShareConst.EMPTY) &&
               m_BuildNumberEdited.equals(ShareConst.EMPTY) &&
               m_PreviewPicture == null &&
               m_CustomProps.isDefault() &&
               m_TimeCreated.equals(ShareConst.DateDefault) &&
               m_TimeSaved.equals(ShareConst.DateDefault) &&
               m_TimeEdited.equals(ShareConst.DateDefault) &&
               m_TimePrinted.equals(ShareConst.DateDefault);
    }

    // Public properties with getters/setters

    /**
     * Contains a user-defined text string that serves as a descriptive title for the document. Maximum length is 63 characters.
     *
     * @return a user-defined text string that serves as a descriptive title for the document. Maximum length is 63 characters.
     */
    public String getTitle() {
        return m_Title;
    }

    /**
     * Sets a user-defined text string that serves as a descriptive title for the document. Maximum length is 63 characters.
     *
     * @param value the new user-defined text string that serves as a descriptive title for the document. Maximum length is 63 characters.
     */
    public void setTitle(String value) {
        m_Title = value;
    }

    /**
     * Contains a user-defined text string that describes the contents of the document. Maximum length is 63 characters.
     *
     * @return a user-defined text string that describes the contents of the document. Maximum length is 63 characters.
     */
    public String getSubject() {
        return m_Subject;
    }

    /**
     * Sets a user-defined text string that describes the contents of the document. Maximum length is 63 characters.
     *
     * @param value the new user-defined text string that describes the contents of the document. Maximum length is 63 characters.
     */
    public void setSubject(String value) {
        m_Subject = value;
    }

    /**
     * Identifies who created or last updated the file. The maximum length is 63 characters.
     *
     * @return identifies who created or last updated the file. The maximum length is 63 characters.
     */
    public String getCreator() {
        return m_Creator;
    }

    /**
     * Sets the creator.
     *
     * @param value the new creator.
     */
    public void setCreator(String value) {
        m_Creator = value;
    }

    /**
     * Contains a user-entered text string identifying the person in charge of the project or department. The maximum length is 63 characters.
     *
     * @return a user-entered text string identifying the person in charge of the project or department. The maximum length is 63 characters.
     */
    public String getManager() {
        return m_Manager;
    }

    /**
     * Sets a user-entered text string identifying the person in charge of the project or department. The maximum length is 63 characters.
     *
     * @param value the new user-entered text string identifying the person in charge of the project or department. The maximum length is 63 characters.
     */
    public void setManager(String value) {
        m_Manager = value;
    }

    /**
     * Contains user-entered information identifying the company creating the drawing or the company the drawing is being created for. Maximum length is 63 characters.
     *
     * @return user-entered information identifying the company creating the drawing or the company the drawing is being created for. Maximum length is 63 characters.
     */
    public String getCompany() {
        return m_Company;
    }

    /**
     * Sets the user-entered information identifying the company creating the drawing or the company the drawing is being created for. Maximum length is 63 characters.
     *
     * @param value the new company.
     */
    public void setCompany(String value) {
        m_Company = value;
    }

    /**
     * Specifies the descriptive text for the type of drawing, such as flowchart or office layout. This text can also be entered in the Microsoft Visio user interface in the Category box in the Properties dialog box.
     *
     * @return the descriptive text for the type of drawing, such as flowchart or office layout. This text can also be entered in the Microsoft Visio user interface in the Category box in the Properties dialog box.
     */
    public String getCategory() {
        return m_Category;
    }

    /**
     * Sets the descriptive text for the type of drawing, such as flowchart or office layout. This text can also be entered in the Microsoft Visio user interface in the Category box in the Properties dialog box.
     *
     * @param value the new descriptive text for the type of drawing, such as flowchart or office layout. This text can also be entered in the Microsoft Visio user interface in the Category box in the Properties dialog box.
     */
    public void setCategory(String value) {
        m_Category = value;
    }

    /**
     * Contains a text string that identifies topics or other important information about the file, such as project name, client name, or version number. The maximum string length is 63 characters.
     *
     * @return a text string that identifies topics or other important information about the file, such as project name, client name, or version number. The maximum string length is 63 characters.
     */
    public String getKeywords() {
        return m_Keywords;
    }

    /**
     * Sets a text string that identifies topics or other important information about the file, such as project name, client name, or version number. The maximum string length is 63 characters.
     *
     * @param value the new text string that identifies topics or other important information about the file, such as project name, client name, or version number. The maximum string length is 63 characters.
     */
    public void setKeywords(String value) {
        m_Keywords = value;
    }

    /**
     * Specifies the language.
     *
     * @return the language.
     */
    public String getLanguage() {
        return m_Language;
    }

    /**
     * Sets the language.
     *
     * @param value the new language.
     */
    public void setLanguage(String value) {
        m_Language = value;
    }

    /**
     * Contains a descriptive text string for a document. Use this element to store important information about the document, such as its purpose, recent changes, or pending changes. The maximum is 191 characters.
     *
     * @return a descriptive text string for a document. Use this element to store important information about the document, such as its purpose, recent changes, or pending changes. The maximum is 191 characters.
     */
    public String getDesc() {
        return m_Desc;
    }

    /**
     * Sets a descriptive text string for a document. Use this element to store important information about the document, such as its purpose, recent changes, or pending changes. The maximum is 191 characters.
     *
     * @param value the new descriptive text string for a document. Use this element to store important information about the document, such as its purpose, recent changes, or pending changes. The maximum is 191 characters.
     */
    public void setDesc(String value) {
        m_Desc = value;
    }

    /**
     * Contains the path to be used for relative hyperlinks (hyperlinks for which the linked file location is described in relation to the Microsoft Visio diagram). By default, a hyperlink path is relative to the current document unless a different path is specified in this element. Maximum length is 256 characters.
     *
     * @return the path to be used for relative hyperlinks (hyperlinks for which the linked file location is described in relation to the Microsoft Visio diagram). By default, a hyperlink path is relative to the current document unless a different path is specified in this element. Maximum length is 256 characters.
     */
    public String getHyperlinkBase() {
        return m_HyperlinkBase;
    }

    /**
     * Sets the path to be used for relative hyperlinks (hyperlinks for which the linked file location is described in relation to the Microsoft Visio diagram). By default, a hyperlink path is relative to the current document unless a different path is specified in this element. Maximum length is 256 characters.
     *
     * @param value the new path to be used for relative hyperlinks (hyperlinks for which the linked file location is described in relation to the Microsoft Visio diagram). By default, a hyperlink path is relative to the current document unless a different path is specified in this element. Maximum length is 256 characters.
     */
    public void setHyperlinkBase(String value) {
        m_HyperlinkBase = value;
    }

    /**
     * Specifies the alternate names for a document.
     *
     * @return the alternate names for a document.
     */
    public String getAlternateNames() {
        return m_AlternateNames;
    }

    /**
     * Sets the alternate names for a document.
     *
     * @param value the new alternate names for a document.
     */
    public void setAlternateNames(String value) {
        m_AlternateNames = value;
    }

    /**
     * Contains a string value specifying the file name of the template from which the document was created.
     *
     * @return a string value specifying the file name of the template from which the document was created.
     */
    public String getTemplate() {
        return m_Template;
    }

    /**
     * Sets a string value specifying the file name of the template from which the document was created.
     *
     * @param value the new string value specifying the file name of the template from which the document was created.
     */
    public void setTemplate(String value) {
        m_Template = value;
    }

    /**
     * Contains the full build number of the instance used to create the document.
     *
     * @return the full build number of the instance used to create the document.
     */
    public String getBuildNumberCreated() {
        return m_BuildNumberCreated;
    }

    /**
     * Sets the full build number of the instance used to create the document.
     *
     * @param value the new full build number of the instance used to create the document.
     */
    public void setBuildNumberCreated(String value) {
        m_BuildNumberCreated = value;
    }

    /**
     * Contains the build number of the instance last used to edit the document.
     *
     * @return the build number of the instance last used to edit the document.
     */
    public String getBuildNumberEdited() {
        return m_BuildNumberEdited;
    }

    /**
     * Sets the build number of the instance last used to edit the document.
     *
     * @param value the new build number of the instance last used to edit the document.
     */
    public void setBuildNumberEdited(String value) {
        m_BuildNumberEdited = value;
    }

    /**
     * Contains a metafile stream that serves as a preview of the document.
     *
     * @return a metafile stream that serves as a preview of the document.
     */
    public byte[] getPreviewPicture() {
        return m_PreviewPicture;
    }

    /**
     * Sets a metafile stream that serves as a preview of the document.
     *
     * @param value the new metafile stream that serves as a preview of the document.
     */
    public void setPreviewPicture(byte[] value) {
        m_PreviewPicture = value;
    }

    /**
     * Contains date and time value indicating when the document was created.
     *
     * @return date and time value indicating when the document was created.
     */
    public Date getTimeCreated() {
        return m_TimeCreated;
    }

    /**
     * Sets the date and time value indicating when the document was created.
     *
     * @param value the new time created.
     */
    public void setTimeCreated(Date value) {
        m_TimeCreated = value;
    }

    /**
     * Contains date and time value indicating when the document was last saved.
     *
     * @return date and time value indicating when the document was last saved.
     */
    public Date getTimeSaved() {
        return m_TimeSaved;
    }

    /**
     * Sets the date and time value indicating when the document was last saved.
     *
     * @param value the new time saved.
     */
    public void setTimeSaved(Date value) {
        m_TimeSaved = value;
    }

    /**
     * Contains date and time value indicating when the document was last edited.
     *
     * @return date and time value indicating when the document was last edited.
     */
    public Date getTimeEdited() {
        return m_TimeEdited;
    }

    /**
     * Sets the date and time value indicating when the document was last edited.
     *
     * @param value the new time edited.
     */
    public void setTimeEdited(Date value) {
        m_TimeEdited = value;
    }

    /**
     * Contains date and time value indicating when the document was last printed.
     *
     * @return date and time value indicating when the document was last printed.
     */
    public Date getTimePrinted() {
        return m_TimePrinted;
    }

    /**
     * Sets the date and time value indicating when the document was last printed.
     *
     * @param value the new time printed.
     */
    public void setTimePrinted(Date value) {
        m_TimePrinted = value;
    }

    /**
     * Collection of CustomProp.
     *
     * @return collection of CustomProp.
     */
    public CustomPropCollection getCustomProps() {
        return m_CustomProps;
    }

    /**
     */
    static class DocumentPropertiesNode extends Node {
        private DocumentProperties m_obj;

        /**
         */
        DocumentPropertiesNode(DocumentProperties obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         */
        DocumentPropertiesNode(DocumentProperties obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }

}
