package org.aspose.diagram;

import java.io.IOException;

/**
 * Provides static method for building "Core File Properties" package part.
 */
final class OpcCorePropertiesWriter {

    private OpcCorePropertiesWriter() {
        // Prevent instantiation
    }

    /**
     * Builds "Core File Properties" part for the specified document.
     * @throws IOException 
     */
    static void write(AnyXmlBuilder builder,
                             String title,
                             String subject,
                             String creator,
                             String keywords,
                             String description,
                             String lastModifiedBy,
                             String revision,
                             DateTime lastPrinted,
                             DateTime created,
                             DateTime modified,
                             String category) throws IOException {
        builder.startDocument("cp:coreProperties");

        builder.writeAttributeString("xmlns:cp", "http://schemas.openxmlformats.org/package/2006/metadata/core-properties");
        builder.writeAttributeString("xmlns:dc", "http://purl.org/dc/elements/1.1/");
        builder.writeAttributeString("xmlns:dcterms", "http://purl.org/dc/terms/");
        builder.writeAttributeString("xmlns:dcmitype", "http://purl.org/dc/dcmitype/");
        builder.writeAttributeString("xmlns:xsi", "http://www.w3.org/2001/XMLSchema-instance");

        builder.writeOptionalElement("dc:title", title);
        builder.writeOptionalElement("dc:subject", subject);
        builder.writeOptionalElement("dc:creator", creator);
        builder.writeOptionalElement("cp:keywords", keywords);
        builder.writeOptionalElement("dc:description", description);
        builder.writeOptionalElement("cp:lastModifiedBy", lastModifiedBy);
        builder.writeElement("cp:revision", revision);
        builder.writeOptionalElement("cp:lastPrinted", lastPrinted);
        writeOptionalDate(builder, "created", created);
        writeOptionalDate(builder, "modified", modified);
        builder.writeOptionalElement("cp:category", category);

        builder.endDocument();
    }

    private static void writeOptionalDate(AnyXmlBuilder builder, String name, DateTime value) throws IOException {
        if (value.getYear() > 1) {
            builder.startElement("dcterms:" + name);
            builder.writeAttributeString("xsi:type", "dcterms:W3CDTF");
            builder.writeString(PalFormatter.dateTimeToXml(value));
            builder.endElement();
        }
    }
}
