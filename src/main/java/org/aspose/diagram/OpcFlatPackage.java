package org.aspose.diagram;

import java.io.*;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Class reads/writes Flat Opc packages.
 * Keeps all parts of the package in memory at all times.
 */
class OpcFlatPackage extends OpcPackageBase {
    /** Creates a new empty package. */
    OpcFlatPackage() {
    }

    /**
     * Opens a package from a file and loads all parts into memory,
     * reads content types and relationships.
     */
    OpcFlatPackage(String filename) throws IOException {
        try (InputStream stream = new FileInputStream(filename)) {
            loadCore(stream);
        }
    }

    /**
     * Opens a package from a stream and loads all parts into memory,
     * reads content types and relationships.
     *
     * @param stream It is the responsibility of the caller to close the stream.
     */
    OpcFlatPackage(InputStream stream) throws IOException {
        loadCore(stream);
    }

    /** Loads parts and relationships from the given stream. */
    private void loadCore(InputStream stream) throws IOException {
        loadParts(stream);
        loadRelationships(); // method from OpcPackageBase
    }

    /** Loads all parts into the parts collection. */
    private void loadParts(InputStream stream) throws IOException {
        AnyXmlReader flatOpcReader = new AnyXmlReader(stream);
        while (flatOpcReader.readChild("package")) {
            // Child elements of package should be part elements.
            // If some other element is encountered, just ignore it.
            if (!"part".equals(flatOpcReader.getLocalName())) {
                flatOpcReader.ignoreElement();
                continue;
            }

            OpcPackagePart part = readFlatOpcPackagePart(flatOpcReader);
            getParts().add(part); // Parts property from base class
        }
    }

    /** Reads a single part from the Flat Opc package. */
    private static OpcPackagePart readFlatOpcPackagePart(AnyXmlReader flatOpcReader) throws IOException {
        // Read name and content type attributes.
        String partName = flatOpcReader.readAttribute("name", "");
        String contentType = flatOpcReader.readAttribute("contentType", "");

        // Read compression attribute, it is present only when part contains binary data.
        // It is not used yet. I am not sure whether it is needed at all.
        flatOpcReader.readAttribute("compression", "store"); // compression

        OpcPackagePart part = new OpcPackagePart(partName, contentType);

        // Read part data. It can be XML data or binary data.
        flatOpcReader.readChild("part");
        switch (flatOpcReader.getLocalName()) {
            case "xmlData": {
                OutputStreamWriter xmlDataWriter = new OutputStreamWriter(part.getStream().toOutputStream());
                flatOpcReader.readChild("xmlData");
                xmlDataWriter.write(flatOpcReader.readOuterXml());
                xmlDataWriter.flush();
                break;
            }
            case "binaryData": {
                String base64text = flatOpcReader.readString();
                byte[] binData = Base64.getDecoder().decode(base64text);
                part.getStream().write(binData, 0, binData.length);
                break;
            }
        }

        // Reset stream position to the beginning.
        part.getStream().reset();

        return part;
    }

    /** Saves the package to the supplied output stream. */
    void save(OutputStream stream) throws IOException {
        AnyXmlBuilder xmlBuilder = new AnyXmlBuilder(stream, true);

        xmlBuilder.getXmlWriter().writeStartDocument(true);
        xmlBuilder.getXmlWriter().writeProcessingInstruction(
                "mso-application", "progid=\"Word.Document\"");

        // Start document's root element - package.
        xmlBuilder.startElement("pkg:package");
        xmlBuilder.writeAttributeString("xmlns:pkg",
                "http://schemas.microsoft.com/office/2006/xmlPackage");

        for (OpcPackagePart part : getParts()) {
            // Ensure the part's stream is positioned at the start.
            part.getStream().reset();

            xmlBuilder.startElement("pkg:part");
            xmlBuilder.writeAttributeString("pkg:name", part.getName());
            xmlBuilder.writeAttributeString("pkg:contentType", part.getContentType());

            // ContentType of package parts, which contain XML data normally ends with "+xml"
            // or equals "application/xml". So if ContentType does not end with "xml",
            // we can assume this is binary data.
            if (!part.getContentType().endsWith("xml")) {
                // If we write binaryData, we should also add compression attribute.
                xmlBuilder.writeAttributeString("pkg:compression", "store");

                xmlBuilder.startElement("pkg:binaryData");
                xmlBuilder.writeBase64(part.getStream());
                xmlBuilder.endElement();
            } else {
                BufferedReader xmlStringReader = new BufferedReader(
                        new InputStreamReader(part.getStream().getInputStream()));
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = xmlStringReader.readLine()) != null) {
                    sb.append(line).append('\n');
                }
                String xmlText = sb.toString();

                // Use regular expression to remove XML definition from the beginning of the XML string.
                // If the output XML document contains few XML definitions, it will be invalid.
                Pattern regex = Pattern.compile("<\\?.*\\?>");
                Matcher matcher = regex.matcher(xmlText);
                xmlText = matcher.replaceAll("");

                xmlBuilder.startElement("pkg:xmlData");
                xmlBuilder.writeRaw(xmlText);
                xmlBuilder.endElement();
            }
            xmlBuilder.endElement(); // end pkg:part
        }

        xmlBuilder.endDocument();
    }
}
