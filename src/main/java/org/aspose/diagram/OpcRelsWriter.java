package org.aspose.diagram;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Provides static method for writing relationships package part
 */
class OpcRelsWriter {
    private OpcRelsWriter() {
        // Prevent instantiation
    }

    static void write(OpcPackageBase packageBase, boolean isPrettyFormat) throws IOException {
        writeCore(packageBase, packageBase.getRels(), "", isPrettyFormat);

        ArrayList<OpcPackagePart> partsWithRels = new ArrayList<OpcPackagePart>();

        for (OpcPackagePart part : packageBase.getParts()) {
            if (part.getRels().getCount() > 0) {
                partsWithRels.add(part);
            }
        }

        for (OpcPackagePart part : partsWithRels) {
            writeCore(packageBase, part.getRels(), part.getName(), isPrettyFormat);
        }
    }

    private static void writeCore(OpcPackageBase packageBase, OpcRelationshipCollection rels, String uri, boolean isPrettyFormat) throws IOException {
        // Build URI for relationships.
        int lastSlashIndex = uri.lastIndexOf('/');
        String path = uri.substring(0, lastSlashIndex + 1);
        String name = uri.substring(lastSlashIndex + 1);
        // AN: Relationship part names should start with a slash. If there is no slash at the beginning of the part name,
        // we should add it. This is needed to write Flat Opc packages correctly.
        String relsUri = String.format(
                "%s%s_rels/%s.rels",
                path.startsWith("/") ? "" : "/",
                path,
                name);

        OpcPackagePart part = new OpcPackagePart(relsUri, OpcContentType.RELATIONSHIPS);
        AnyXmlBuilder builder = new AnyXmlBuilder(part.getStream().toOutputStream(), isPrettyFormat);

        builder.startDocument("Relationships");
        builder.writeAttributeString("xmlns", "http://schemas.openxmlformats.org/package/2006/relationships");

        for (OpcRelationship rel : rels) {
            builder.startElement("Relationship");

            builder.writeAttributeString("Id", rel.getId());
            builder.writeAttributeString("Type", rel.getType());
            builder.writeAttributeString("Target", rel.getTarget());

            if (rel.isExternal()) {
                builder.writeAttributeString("TargetMode", "External");
            }

            builder.endElement();
        }

        builder.endDocument();

        packageBase.getParts().add(part);
    }
}
