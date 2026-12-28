package org.aspose.diagram;

import java.io.InputStream;
import java.util.Hashtable;

/**
 * Note: C# const became a public static final field.
 */
class VsdxOpcHelper {
    static final String OLE_OBJECT_CONTENT_TYPE = "application/vnd.openxmlformats-officedocument.oleObject";

    private OpcPackage m_opcPackage;

    VsdxOpcHelper(String fileName) {
        m_opcPackage = new OpcPackage(fileName);
    }

    VsdxOpcHelper(InputStream stream) {
        m_opcPackage = new OpcPackage(stream);
    }

    VsdxOpcHelper(Stream stream) {
        m_opcPackage = new OpcPackage(stream.getInputStream());
    }

    byte[] getPreviewPicture() {
        OpcPackagePart thumbnail = m_opcPackage.getPartByName(VsdxConst.OpcPartName.THUMBNAIL);
        if (thumbnail != null) {
            return MiscUtils.copyStreamToByteArray(thumbnail.getStream());
        } else {
            return new byte[0];
        }
    }

    InputStream getDocument(String opcPartName) {
        OpcPackagePart part = m_opcPackage.getPartByName(opcPartName);
        if (part != null) {
            return part.getStream().getInputStream();
        } else {
            return null;
        }
    }

    String getDocumentPath(String opcParentPartName, String relId) {
        String path = null;
        OpcPackagePart parentPart = m_opcPackage.getPartByName(opcParentPartName);
        if (parentPart != null) {
            for (OpcRelationship itemRel : parentPart.getRels()) {
                if (itemRel.getId().equals(relId)) {
                    String relPartName = OpcPackage.makeAbsolute(parentPart.getName(), itemRel.getTarget());
                    return relPartName;
                }
            }
        }
        return path;
    }

    Hashtable getImages(String opcParentPartName, String relId) {
        Hashtable ole = new Hashtable();
        OpcPackagePart parentPart = m_opcPackage.getPartByName(opcParentPartName);
        if (parentPart == null) {
            return null;
        }
        for (OpcRelationship itemRel : parentPart.getRels()) {
            if (itemRel.getId().equals(relId)) {
                tryExtractImages(parentPart, itemRel, ole, null, false);
            }
        }
        return ole;
    }

    private void tryExtractImages(OpcPackagePart parentPart,
                                  OpcRelationship itemRel,
                                  Hashtable oleData,
                                  DataImpOleObject obj,
                                  boolean hasChild) {
        String relPartName = OpcPackage.makeAbsolute(parentPart.getName(), itemRel.getTarget());
        OpcPackagePart childPart = m_opcPackage.getPartByName(relPartName);
        if (childPart == null) {
            return;
        }
        if (childPart.getRels().size() == 0 && obj != null && oleData != null) {
            oleData.put(itemRel.getId(), obj);
        }
        for (OpcRelationship itemChildRel : childPart.getRels()) {
            if (obj == null) {
                obj = new DataImpOleObject();
            }
            String relImgOrOLEPartName = OpcPackage.makeAbsolute(childPart.getName(), itemChildRel.getTarget());
            OpcPackagePart imageOrOLE = m_opcPackage.getPartByName(relImgOrOLEPartName);
            if (imageOrOLE != null) {
                String ct = imageOrOLE.getContentType();
                boolean isImage = ct.equals(OpcContentType.IMAGE_BMP) ||
                                  ct.equals(OpcContentType.IMAGE_TIFF) ||
                                  ct.equals(OpcContentType.IMAGE_EMF) ||
                                  ct.equals(OpcContentType.IMAGE_GIF) ||
                                  ct.equals(OpcContentType.IMAGE_JPEG) ||
                                  ct.equals(OpcContentType.IMAGE_PNG) ||
                                  ct.equals(OpcContentType.IMAGE_WMF);
                if (isImage) {
                    if (oleData == null) {
                        oleData = new Hashtable();
                    }
                    if (obj.foreignData == null) {
                        obj.foreignData = new ForeignData();
                    }
                    obj.foreignData.setImageData(MiscUtils.copyStreamToByteArray(imageOrOLE.getStream()));
                    obj.foreignData.getRelMap().put(itemChildRel.getTarget(), obj.foreignData);

                    boolean specialCase = oleData.containsKey(itemChildRel.getId()) ||
                                          hasChild ||
                                          childPart.getContentType().equals(OpcContentType.WORD) ||
                                          childPart.getContentType().equals(OpcContentType.DOCX) ||
                                          childPart.getContentType().equals(OpcContentType.XLSX) ||
                                          childPart.getContentType().equals(OpcContentType.XLS) ||
                                          childPart.getContentType().equals(OpcContentType.VSD) ||
                                          childPart.getContentType().equals(OpcContentType.VSDX) ||
                                          childPart.getContentType().equals(OpcContentType.ACTIVE_X) ||
                                          childPart.getContentType().equals(OpcContentType.SLIDE);
                    if (specialCase) {
                        oleData.put(itemRel.getId(), obj);
                    } else {
                        oleData.put(itemChildRel.getId(), obj);
                    }
                    obj = null;
                } else if (ct.equals(OLE_OBJECT_CONTENT_TYPE) ||
                           ct.equals(OpcContentType.WORD) ||
                           ct.equals(OpcContentType.DOCX) ||
                           ct.equals(OpcContentType.XLSX) ||
                           ct.equals(OpcContentType.XLS) ||
                           ct.equals(OpcContentType.VSD) ||
                           ct.equals(OpcContentType.VSDX) ||
                           ct.equals(OpcContentType.ACTIVE_X) ||
                           ct.equals(OpcContentType.SLIDE) ||
                           ct.equals(OpcContentType.PPTX)) {
                    obj = new DataImpOleObject();
                    obj.foreignData = new ForeignData();
                    obj.foreignData.setInnerFileFormatType(
                            FileFormatUtil.extensionToFileFormatFormat(imageOrOLE.getExtension(),
                                    FileFormatType.UNKNOWN));
                    obj.foreignData.setObjectSourceFullName(imageOrOLE.getName());
                    obj.foreignData.setObjectData(imageOrOLE.getAsMemoryStream().toArray());

                    if ("bin".equals(imageOrOLE.getExtension())
                            && obj.foreignData.getInnerFileFormatType() == FileFormatType.UNKNOWN) {
                        try {
                            FileSystem fileSystem = new FileSystem(imageOrOLE.getAsMemoryStream());
                            MemoryStorage root = fileSystem.getRoot();
                            MemoryStream ole = root.getStream("\u0001Ole");
                            if (ole != null) {
                                int offset = 16;
                                byte[] data = ole.toArray();
                                int len = BinUtils.readInt(data, offset);
                                offset += len;
                                offset += 22;
                                int strLen = BinUtils.readInt(data, offset);
                                offset += strLen; // 0xFFFFADDE
                                offset += 24;
                                strLen = BinUtils.readInt(data, offset + 4);
                                offset += 4 + strLen + 4;
                                offset += 22;
                                strLen = BinUtils.readInt(data, offset);
                                offset += strLen + 4;
                                offset += 28;
                                strLen = BinUtils.readInt(data, offset);
                                byte[] temp = new byte[strLen];
                                System.arraycopy(data, offset + 6, temp, 0, strLen);
                                obj.foreignData.setObjectSourceFullName(
                                        new String(temp, java.nio.charset.StandardCharsets.UTF_16LE));
                            }
                        } catch (Exception e) {
                            // ignored
                        }
                    }

                    tryExtractImages(childPart, itemChildRel, oleData, obj, true);
                    obj = null;
                }
            }
        }
    }

    OpcPackagePartCollection getDocumentsByContentType(String contentType) {
        OpcPackagePartCollection docs = new OpcPackagePartCollection();
        for (OpcPackagePart itemPart : m_opcPackage.getParts()) {
            if (itemPart.getContentType().equals(contentType)) {
                docs.add(itemPart);
            }
        }
        return docs;
    }
}
