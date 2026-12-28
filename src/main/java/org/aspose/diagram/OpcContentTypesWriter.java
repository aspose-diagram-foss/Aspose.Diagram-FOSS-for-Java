package org.aspose.diagram;

import java.io.IOException;
import java.util.Map;

/**
 * Provides static method for writing "Content Types" package part.
 * (Original class was internal static in C#.)
 */
final class OpcContentTypesWriter {

    private OpcContentTypesWriter() {
        // Prevent instantiation.
    }

    /**
     * Writes content types for the specified document.
     *
     * @param opcPackage     the OPC package
     * @param isPrettyFormat true to format XML nicely
     */
    static void write(OpcPackage opcPackage, boolean isPrettyFormat) throws IOException {
        // This iterates over all parts and collects two lists to write: default and override content types.
        SortedStringList<String> defaultTypes = new SortedStringList<String>();
        SortedStringList<String> overrideTypes = new SortedStringList<String>();

        for (OpcPackagePart part : opcPackage.getParts()) {
            String contentType = part.getContentType();
            switch (contentType) {
                case OpcContentType.RELATIONSHIPS:
                    // VA Content type for rels is added explicitly in the code below.
                    // RK I'm not exactly sure what is the reason, but lets leave it.
                    break;
                case OpcContentType.IMAGE_BMP:
                case OpcContentType.IMAGE_EMF:
                case OpcContentType.IMAGE_GIF:
                case OpcContentType.IMAGE_JPEG:
                case OpcContentType.IMAGE_PICT_COMPRESSED:
                case OpcContentType.IMAGE_PNG:
                case OpcContentType.IMAGE_WMF:
                case OpcContentType.ODTTF:
                    defaultTypes.put(part.getExtension(), contentType);
                    break;
                default:
                    // For all other parts, add them as overrides.
                    overrideTypes.put(part.getName(), contentType);
                    break;
            }
        }

        // Create the content types part.
        OpcPackagePart contentTypesPart = new OpcPackagePart("/[Content_Types].xml", "");
        opcPackage.getParts().add(contentTypesPart);

        AnyXmlBuilder builder = new AnyXmlBuilder(contentTypesPart.getStream().toOutputStream(), isPrettyFormat);
        builder.startDocument("Types");
        builder.writeAttributeString("xmlns", "http://schemas.openxmlformats.org/package/2006/content-types");

        // Write default content types.
        for (Map.Entry<String, String> entry : defaultTypes.entrySet()) {
            writeDefaultElement(entry.getKey(), entry.getValue(), builder);
        }
        writeDefaultElement("rels", OpcContentType.RELATIONSHIPS, builder);
        writeDefaultElement("xml", OpcContentType.XML, builder);

        // Write overrides for content types.
        for (Map.Entry<String, String> entry : overrideTypes.entrySet()) {
            writeOverrideElement(entry.getKey(), entry.getValue(), builder);
        }

        builder.endDocument();
    }

    private static void writeDefaultElement(String extension, String contentType, AnyXmlBuilder builder) throws IOException {
        // Example:
        //   <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml" />
        builder.startElement("Default");
        builder.writeAttributeString("Extension", extension);
        builder.writeAttributeString("ContentType", contentType);
        builder.endElement();
    }

    private static void writeOverrideElement(String partName, String contentType, AnyXmlBuilder builder) throws IOException {
        // Example:
        //   <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml" />
        builder.startElement("Override");
        builder.writeAttributeString("PartName", partName);
        builder.writeAttributeString("ContentType", contentType);
        builder.endElement();
    }
}
