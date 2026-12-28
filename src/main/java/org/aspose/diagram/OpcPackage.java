package org.aspose.diagram;

import java.util.Hashtable;

/**
 * Reads and writes OPC packages.
 * Keeps all parts of the package in memory at all times.
 */
class OpcPackage extends OpcPackageBase {
    // Constructors

    OpcPackage() {
    }

    OpcPackage(String filename) {
        try (Stream stream = new FileStream(filename, FileMode.Open, FileAccess.Read, FileShare.ReadWrite)) {
            loadCore(stream);
        } catch (Exception e) {
            // Propagate as unchecked exception
            throw new RuntimeException(e);
        }
    }

    OpcPackage(Stream stream) {
        loadCore(stream);
    }

    /** Opens a package from a raw input stream (Java alternative for .NET Stream callers). */
    OpcPackage(java.io.InputStream stream) {
        this(new Stream(stream));
    }

    // Overrides

    @Override
    void save(Stream stream) {
        PalZipWriter zipWriter = new PalZipWriter(stream);
        OpcPackagePartCollection parts = getParts();
        for (OpcPackagePart part : parts) {
            // Reset stream position before writing
            part.getStream().setPosition(0);
            zipWriter.addEntry(partNameToZipName(part.getName()), part.getStream());
        }
        zipWriter.finish();
    }

    // Private helpers

    private void loadCore(Stream stream) {
        loadParts(stream);

        Hashtable contentTypes = readContentTypes();
        assignContentTypesToParts(contentTypes);

        loadRelationships();
    }

    private void loadParts(Stream stream) {
        PalZipReader zipReader = new PalZipReader(stream);
        while (zipReader.moveToNextEntry()) {
            OpcPackagePart part = new OpcPackagePart(zipNameToPartName(zipReader.getEntryFileName()), "");
            getParts().add(part);

            part.setStream(zipReader.extractEntryToStream());

            part.getStream().setPosition(0);
        }
    }

    private Hashtable readContentTypes() {
        Hashtable contentTypes = new Hashtable();

        OpcPackagePart part = fetchPartByName("/[Content_Types].xml");
        if (part == null) {
            return contentTypes;
        }
        AnyXmlReader partReader = new AnyXmlReader(part.getStream().getInputStream());
        while (partReader.readChild("Types")) {
            switch (partReader.getLocalName()) {
                case "Default":
                    readDefaultContentType(partReader, contentTypes);
                    break;
                case "Override":
                    readOverrideContentType(partReader, contentTypes);
                    break;
                default:
                    partReader.ignoreElement();
                    break;
            }
        }

        return contentTypes;
    }

    private static void readDefaultContentType(AnyXmlReader partReader, Hashtable contentTypes) {
        String contentType = null;
        String extension = null;

        while (partReader.moveToNextAttribute()) {
            switch (partReader.getLocalName()) {
                case "Extension":
                    extension = partReader.getValue();
                    break;
                case "ContentType":
                    contentType = partReader.getValue();
                    break;
            }
        }

        if (MiscUtils.hasChars(contentType) && MiscUtils.hasChars(extension)) {
            contentTypes.put(extension, contentType);
        }
    }

    private static void readOverrideContentType(AnyXmlReader partReader, Hashtable contentTypes) {
        String contentType = null;
        String partName = null;

        while (partReader.moveToNextAttribute()) {
            switch (partReader.getLocalName()) {
                case "PartName":
                    partName = partReader.getValue();
                    break;
                case "ContentType":
                    contentType = partReader.getValue();
                    break;
            }
        }

        if (MiscUtils.hasChars(contentType) && MiscUtils.hasChars(partName)) {
            contentTypes.put(partName, contentType);
        }
    }

    private void assignContentTypesToParts(Hashtable contentTypes) {
        for (OpcPackagePart part : getParts()) {
            // First try to get content type for the part name (override)
            String contentType = (String) contentTypes.get(part.getName());

            // Then try to get content type for the part extension (default)
            if (!MiscUtils.hasChars(contentType)) {
                contentType = (String) contentTypes.get(part.getExtension());
            }

            part.setContentType(contentType);
        }
    }

    private static String partNameToZipName(String partName) {
        // Trim leading '/' characters
        int i = 0;
        while (i < partName.length() && partName.charAt(i) == '/') {
            i++;
        }
        return partName.substring(i);
    }

    private static String zipNameToPartName(String zipName) {
        return "/" + zipName.replace("\\", "/");
    }
}
