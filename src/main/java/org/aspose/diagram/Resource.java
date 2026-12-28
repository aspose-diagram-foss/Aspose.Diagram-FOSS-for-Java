package org.aspose.diagram;

import java.util.Hashtable;

/**
 * Class to encapsulate work with resources.
 */
class Resource {
    // Private static field
    private static Hashtable m_Resouces = new Hashtable();

    // Static initializer
    static {
        m_Resouces.put("atterr", "Attribute {0} is not valid.");
        m_Resouces.put("elemerr", "Error in element {0}.");
        m_Resouces.put("elemerr2", "Error in element {0} in {1}.");
        m_Resouces.put("fileexterr", "The file extension {0} is unknown. Please provide the file format exactly.");
        m_Resouces.put("funcnotfound", "Function {0} for key {1} was not found.");
        m_Resouces.put("keynotfound", "Key {0} was not found.");
        m_Resouces.put("loadxmlerr", "Error in xml data in element {0} in {1}.");
        m_Resouces.put("noexpelem", "There is not expected element {0}.");
        m_Resouces.put("streamseekerr", "The stream does not support seeking. You have to provide the data format exactly.");
        m_Resouces.put("strreferr", "The stream is not array of string references.");
        m_Resouces.put("unexpectelemerr", "Element {0} in {1} does not correspond with DatadiagramML schema.");
        m_Resouces.put("unexptype", "Unexpected property type {0}.");
        m_Resouces.put("unknowmeserr", "Unknown measure {0}.");
        m_Resouces.put("unknowtypeerr", "Unknown type of a shape {0}.");
        m_Resouces.put("unknowtypeerr2", "Unknown Window type {0}.");
        m_Resouces.put("unknowtypeerr3", "Unknown Container type {0}.");
        m_Resouces.put("versionerr", "Error while checking version.");
        m_Resouces.put("versionerr2", "Visio files with versions below 11 are not supported. Please convert the file to Visio 2003/2007/2010 format.");
        m_Resouces.put("name0", "No Style");
        m_Resouces.put("name1", "Text Only");
        m_Resouces.put("name2", "None");
        m_Resouces.put("name3", "Normal");
        m_Resouces.put("saveformaterr", "The save format is not supported.");
        m_Resouces.put("saveformaterr2", "Export to the {0} format has not been implemented yet.");
        m_Resouces.put("saveformaterr3", "ImageSaveOptions save format can be TIFF, PNG, BMP, EMF or JPEG only.");
        m_Resouces.put("imagebrightnesserr", "The value {0} is not acceptable as image brightness as it must be between 0 and 1.");
        m_Resouces.put("imagecontrasterr", "The value {0} is not acceptable as image contrast as it must be between 0 and 1.");
        m_Resouces.put("imagejpegqualityerr", "The value {0} is not acceptable as jpeg quality as it must be between 0 and 100.");
        m_Resouces.put("imagepagecounterr", "The value {0} is not acceptable as image page count as it must be greater than 0.");
        m_Resouces.put("imagepageindexerr", "The value {0} is not acceptable as image page index as it must be greater than or equal to 0.");
        m_Resouces.put("imagescaleerr", "The value {0} is not acceptable as image scale as it must be greater than 0.");
        m_Resouces.put("imagecontentzoomerr", "The value {0} is not acceptable as image content zoom as it must be greater than 0.");
        m_Resouces.put("saveoptionserr", "The diagram SaveOptions is not specified.");
        m_Resouces.put("saveoptionsnotsupportederr", "The save file format {0} is not supported.");
        m_Resouces.put("pageoutofrangeerr", "The page number {0} is out of range.");
        m_Resouces.put("evalwatermark", "Created with Evaluation version of Aspose.Diagram (c).");
        m_Resouces.put("streamvsderr", "The stream is not vsd format. You have to provide vsd format data.");
        m_Resouces.put("pagesizeerr", "Width or Height of page size for generated image is not valid.");
        m_Resouces.put("formulastringerr", "Cannot convert shape to its formula string");
        m_Resouces.put("layoutoptionserr", "The diagram LayoutOptions is not specified.");
        m_Resouces.put("notimplementederr", "The LayoutStyle {0} is not implemented yet.");
        m_Resouces.put("wrongcombinationerr", "Wrong combination LayoutOtions.LayoutStyle = {0} and LayoutOtions.Direction = '{1}'");
        m_Resouces.put("masternameerr", "Master with name {0} does not present in the template.");
        m_Resouces.put("masteriderr", "Master with ID {0} does not present in the template.");
        m_Resouces.put("shapenullerr", "Shape in parameters can not be null.");
        m_Resouces.put("mastertypeerr", "The type {0} is not supported yet.");
        m_Resouces.put("masternotpresenterr", "Master with name {0} does not present in the collection of Masters.");
        m_Resouces.put("shapeiderr", "Shape with ID {0} does not present on the page.");
        m_Resouces.put("shapenotconnecotorerr", "Shape {0} with ID {1} is not a Dynamic connector.");
        m_Resouces.put("savehtmlorxamltostreamerr", "Export to Stream for {0} format is not supported.");
        m_Resouces.put("savepdfformaterr", "PDFSaveOptions save format can be PDF only.");
        m_Resouces.put("savehtmlformaterr", "HTMLSaveOptions save format can be HTML only.");
        m_Resouces.put("savexamlformaterr", "XAMLSaveOptions save format can be XAML only.");
        m_Resouces.put("savexpsformaterr", "XPSSaveOptions save format can be XPS only.");
        m_Resouces.put("1dshapeerr", "The source object can't be a 1-D shape.");
        m_Resouces.put("partofmastererr", "The source object can't be a part of a master.");
        m_Resouces.put("saveswfformaterr", "SWFSaveOptions save format can be SWF only.");
        m_Resouces.put("connectionisnotpresenterr", "The DataConnection with ID = {0} is not present in the collection.");
        m_Resouces.put("dataconnectiontypeerr", "The DataConnectionType {0} is not supported.");
        m_Resouces.put("updatedataerr", "Error occurs while updating data from DataSource. Error description: {0}.");
        m_Resouces.put("detectdataprovidererr", "The data provider can not be detected. Please check connection string.");
        m_Resouces.put("xmldocumenterr", "XML Document {0} not found");
        m_Resouces.put("unknowncoordinatetypeerr", "Unknown type of a coordinate: {0}.");
    }

    /**
     * Retrieves a resource string by key.
     *
     * @param key the resource key
     * @return the associated string, or null if the key is not present
     */
    static String getString(String key) {
        return (String) m_Resouces.get(key);
    }

    /**
     * Retrieves a formatted resource string.
     *
     * @param key  the resource key
     * @param args arguments to format into the string
     * @return the formatted string
     */
    static String getString(String key, String... args) {
        return String.format(getString(key), (Object[]) args);
    }
}
