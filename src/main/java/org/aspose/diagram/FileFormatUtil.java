package org.aspose.diagram;

import java.io.*;
import java.nio.*;
import java.nio.charset.StandardCharsets;
import java.util.zip.*;

/**
 * Provides utility methods for converting file format enums to strings or file extensions and back.
 */
public class FileFormatUtil {

    /**
     * Detects and returns the information about a format of a visio stored in a stream.
     *
     * @param stream the input stream
     * @return a FileFormatInfo object that contains the detected information
     */
    public static FileFormatInfo detectFileFormat(Stream stream) {
        return getFileType(null, stream, null);
    }

    static String getFileName(String path) {
        return Path.getFileName(path);
    }

    static String getExtension(String path) {
        return Path.getExtension(path);
    }

    static int extensionToFileFormatFormat(String extension, int type) {
        int formatType = type;
        if (extension != null) {
            switch (extension.toLowerCase()) {
                case "xls":
                case "xlt":
                    formatType = FileFormatType.EXCEL97_TO2003;
                    break;
                case "xlsx":
                    formatType = FileFormatType.XLSX;
                    break;
                case "xlsm":
                    formatType = FileFormatType.XLSM;
                    break;
                case "xlam":
                    formatType = FileFormatType.XLAM;
                    break;
                case "xml":
                    formatType = FileFormatType.EXCEL2003_XML;
                    break;
                case "xltx":
                    formatType = FileFormatType.XLTX;
                    break;
                case "xlsb":
                    formatType = FileFormatType.XLSB;
                    break;
                case "xltm":
                    formatType = FileFormatType.XLTM;
                    break;
                case "htm":
                case "html":
                    formatType = FileFormatType.HTML;
                    break;
                case "txt":
                    formatType = FileFormatType.TAB_DELIMITED;
                    break;
                case "csv":
                    formatType = FileFormatType.CSV;
                    break;
                case "pdf":
                    formatType = FileFormatType.PDF;
                    break;
                case "ods":
                    formatType = FileFormatType.ODS;
                    break;
                case "xps":
                    formatType = FileFormatType.XPS;
                    break;
                case "tiff":
                    formatType = FileFormatType.TIFF;
                    break;
                case "svg":
                    formatType = FileFormatType.SVG;
                    break;
                case "dif":
                    formatType = FileFormatType.DIF;
                    break;
                case "docx":
                    formatType = FileFormatType.DOCX;
                    break;
                case "docm":
                    formatType = FileFormatType.DOCM;
                    break;
                case "dotm":
                    formatType = FileFormatType.DOTM;
                    break;
                case "dotx":
                    formatType = FileFormatType.DOTX;
                    break;
                case "sldx":
                    formatType = FileFormatType.SLDX;
                    break;
                case "pptm":
                    formatType = FileFormatType.PPTM;
                    break;
                case "ppsx":
                    formatType = FileFormatType.PPSX;
                    break;
                case "pptx":
                    formatType = FileFormatType.PPTX;
                    break;
                case "ppsm":
                    formatType = FileFormatType.PPSM;
                    break;
                case "potx":
                    formatType = FileFormatType.POTX;
                    break;
                case "potm":
                    formatType = FileFormatType.POTM;
                    break;
                case "doc":
                    formatType = FileFormatType.DOC;
                    break;
                case "ppt":
                    formatType = FileFormatType.PPT;
                    break;
                case "msg":
                    formatType = FileFormatType.MAPI_MESSAGE;
                    break;
                case "vsd":
                    formatType = FileFormatType.VSD;
                    break;
                case "vsdx":
                    formatType = FileFormatType.VSDX;
                    break;
                case "vdx":
                    formatType = FileFormatType.VDX;
                    break;
            }
        }
        return formatType;
    }

    static String fileFormatToExtension(int format, String defaultExtension) {
        switch (format) {
            case FileFormatType.CSV:
                return ".csv";
            case FileFormatType.EXCEL97_TO2003:
                return ".xls";
            case FileFormatType.HTML:
                return ".html";
            case FileFormatType.ODS:
                return ".ods";
            case FileFormatType.PDF:
                return ".pdf";
            case FileFormatType.EXCEL2003_XML:
                return ".xml";
            case FileFormatType.TAB_DELIMITED:
                return ".txt";
            case FileFormatType.XLSB:
                return ".xlsb";
            case FileFormatType.XLSM:
                return ".xlsm";
            case FileFormatType.XLSX:
                return ".xlsx";
            case FileFormatType.XLTX:
                return ".xltx";
            case FileFormatType.XLTM:
                return ".xltm";
            case FileFormatType.DIF:
                return ".dif";
            case FileFormatType.DOC:
                return ".doc";
            case FileFormatType.DOCX:
                return ".docx";
            case FileFormatType.DOCM:
                return ".docm";
            case FileFormatType.DOTX:
                return ".dotx";
            case FileFormatType.DOTM:
                return ".dotm";
            case FileFormatType.MS_EQUATION:
                return ".bin";
            case FileFormatType.MAPI_MESSAGE:
                return ".msg";
            case FileFormatType.PPTM:
                return ".pptm";
            case FileFormatType.PPTX:
                return ".pptx";
            case FileFormatType.POTX:
                return ".potx";
            case FileFormatType.POTM:
                return ".potm";
            case FileFormatType.PPSX:
                return ".ppsx";
            case FileFormatType.PPSM:
                return ".ppsm";
            case FileFormatType.SVG:
                return ".svg";
            case FileFormatType.TIFF:
                return ".tiff";
            case FileFormatType.XPS:
                return ".xps";
            case FileFormatType.VSD:
                return ".vsd";
            case FileFormatType.VSDX:
                return ".vsdx";
            case FileFormatType.SLDX:
                return ".sldx";
        }
        return defaultExtension;
    }

    static String readString(BinaryReader reader, int count, boolean isUnicode) {
        if (isUnicode) {
            byte[] data = reader.readBytes(count * 2);
            return Encoding.Unicode.getString(data);
        } else {
            byte[] data = reader.readBytes(count);
            return Encoding.ASCII.getString(data);
        }
    }

    static boolean isCompundFile(byte[] data) {
        if (data == null || data.length < 8)
            return false;
        long signature = BitConverter.toInt64(data, 0);
        return signature == Header.SIGNATURE;
    }

    static int getTextFormat(Stream stream, BinaryReader reader, long signature) {
        int skip = 0;
        if ((signature & 0xFFFFFF) == 0xBFBBEF) { // utf8
            stream.seek(3, SeekOrigin.Current);
            signature >>= 24;
        } else if ((signature & 0xFFFF) == 0xFEFF || (signature & 0xFFFF) == 0xFFFE) { // UTF16
            reader = new BinaryReader(stream, Encoding.Unicode);
            stream.seek(2, SeekOrigin.Current);
            skip = 1;
            signature >>= 16;
        }
        while ((signature & 0xFF) == 0x0A || (signature & 0xFF) == 0x0D || (signature & 0xFF) == 0x09) {
            signature >>= 8;
            stream.seek(1, SeekOrigin.Current);
        }
        if ((signature & 0xFF) == (int) '<') {
            String key = FileFormatUtil.readString(reader, 5, skip > 0).toLowerCase();

            if (key.equals("<?xml")) {
                stream.seek(0, SeekOrigin.Begin);
                return 1;
            } else if (key.equals("<html") || key.equals("<tabl")) {
                stream.seek(0, SeekOrigin.Begin);
                return 2;
            } else if (key.equals("<!doc")) { // <!DOCTYPE
                key += FileFormatUtil.readString(reader, 9, skip > 0).toLowerCase();
                if (key.equals("<!doctype html")) {
                    stream.seek(0, SeekOrigin.Begin);
                    return 2;
                }
            }
        }

        if ((signature & 0xFF) == (int) 'M') {
            String key = FileFormatUtil.readString(reader, 4, skip > 0).toLowerCase();

            if (key.equals("mime")) {
                stream.seek(0, SeekOrigin.Begin);
                return 3;
            }
        } else if ((signature & 0xFFFFFFFFFFL) == 0x3A6D6F7246L) { // From:
            StreamReader sReader = new StreamReader(stream);
            boolean flag = true;
            while (flag && sReader.peek() != -1) {
                String line = sReader.readLine();
                int index = line.indexOf(':');
                if (index != -1) {
                    String h = line.substring(0, index).trim();
                    switch (h) {
                        case "From":
                        case "Message-ID":
                        case "Subject":
                        case "MIME-Version":
                            break;
                        case "Content-Type":
                            stream.seek(0, SeekOrigin.Begin);
                            if (line.indexOf("multipart/") != -1) {
                                return 3;
                            }
                            flag = false;
                            break;
                        default:
                            break;
                    }
                }
            }
        } else if ((signature & 0xFFFFFFFFL) == 0x75716573L
                || (signature & 0xFFFFFFFFL) == 0x776F6C66L) { // mmd
            return 5;
        } else if ((signature & 0xFFFFFFFFL) == 0x46445025L) {
            return 8;
        }
        stream.seek(0, SeekOrigin.Begin);
        return -1;
    }

    static FileFormatInfo getFileType(String fileName, Stream stream, MemoryStorage root) {
        FileFormatInfo info = new FileFormatInfo();

        long beginPosition = 0; // stream.Position;

        BinaryReader reader = null;
        long signature = Header.SIGNATURE;
        if (fileName != null) {
            String extension = Path.getExtension(fileName);
            if (extension != null) {
                switch (extension.toLowerCase()) {
                    case ".csv":
                        info.m_FileFormatType = FileFormatType.CSV;
                        break;
                    case ".txt":
                        info.m_FileFormatType = FileFormatType.TAB_DELIMITED;
                        break;
                    case ".vss":
                        info.m_FileFormatType = FileFormatType.VSS;
                        break;
                    case ".vst":
                        info.m_FileFormatType = FileFormatType.VST;
                        break;
                    case ".vtx":
                        info.m_FileFormatType = FileFormatType.VTX;
                        break;
                    case ".vsx":
                        info.m_FileFormatType = FileFormatType.VSX;
                        break;
                }
            }
        }
        if (stream != null) {
            if (stream.getLength() <= 8) {
                info.m_FileFormatType = FileFormatType.UNKNOWN;
                return info;
            }
            beginPosition = stream.getPosition();
            reader = new BinaryReader(stream);
            signature = reader.readInt64();
            stream.seek(-8, SeekOrigin.Current);
        }
        int header = (int) (signature & 0xFFFF);

        if (signature == Header.SIGNATURE) {
            try {
                if (root == null)
                    root = new FileSystem(stream).getRoot();
            } catch (Exception e) {
                // ignored
            }
            info.m_Clsid = new Guid(root.getClsid());
            if (root.getStream("Workbook") != null) {
                info.m_FileFormatType = FileFormatType.EXCEL97_TO2003;
                MemoryStream ms = root.getStream("Workbook");
                ms.seek(0, SeekOrigin.Begin);
            } else if (root.getStream("VisioServerData") != null) {
                info.m_FileFormatType = FileFormatType.VDW;
            } else if (root.getStream("VisioDocument") != null) {
                MemoryStream ms = root.getStream("VisioDocument");
                byte[] btData = new byte[6];
                ms.read(btData, 0, btData.length);
                info.m_FileFormatType = FileFormatType.VSD;
            } else if (root.getStream("WordDocument") != null) {
                info.m_FileFormatType = FileFormatType.DOC;
            } else if (root.getStream("PowerPoint Document") != null) {
                info.m_FileFormatType = FileFormatType.PPT;
            } else if (root.getStream("EncryptedPackage") != null) {
                info.m_FileFormatType = FileFormatType.OOXML;
                info.m_IsEncrypted = true;
            } else if (root.getStream("Book") != null) {
                MemoryStream ms = root.getStream("Book");
                byte[] btData = new byte[6];
                ms.read(btData, 0, btData.length);
                if (btData[0] == 9 && btData[1] == 0x08 && btData[2] == 0x10 && btData[3] == 0 && btData[4] == 0 && btData[5] == 0x06) {
                    info.m_FileFormatType = FileFormatType.EXCEL97_TO2003;
                    ms.seek(0, SeekOrigin.Begin);
                }
            } else if (root.getStream("\u0001Ole10Native") != null) {
                info.m_FileFormatType = FileFormatType.OLE10_NATIVE;
            } else if (root.getStream("Equation Native") != null) {
                info.m_FileFormatType = FileFormatType.MS_EQUATION;
            } else if (root.getStorage("MAPIMessage") != null) {
                info.m_FileFormatType = FileFormatType.MAPI_MESSAGE;
            } else if (root.getClsid().compareTo(new Guid("00020D09-0000-0000-C000-000000000046").getUuid()) == 0) {
                info.m_FileFormatType = FileFormatType.MAPI_MESSAGE;
            } else {
                // iterate over keys to detect MAPI message
                for (String key : root.keySet()) {
                    if (key.startsWith("__substg1.0")) {
                        info.m_FileFormatType = FileFormatType.MAPI_MESSAGE;
                        break;
                    }
                }
            }
            if (stream != null)
                stream.seek(beginPosition, SeekOrigin.Begin);
        } else if ((signature & 0xFFFFFFFFL) == 0x04034b50L) { // zip
            MemoryStream zipStream = new MemoryStream();
            MiscUtils.copyStreamFromSrc(stream, zipStream);
            try (ZipArchive zipFile = new ZipArchive(zipStream, ZipArchiveMode.Read)) {
                if (!readContentTypes(zipFile, info)) {
                    if (zipFile.getEntry("content.xml") != null) {
                        info.m_FileFormatType = FileFormatType.ODS;
                    }
                }
            }
            zipStream.close();
        } else if ((signature & 0xFFFFFFFFL) == 0x46445025L) { // %PDF
            info.m_FileFormatType = FileFormatType.PDF;
        } else {
            int textType = FileFormatUtil.getTextFormat(stream, reader, signature);
            switch (textType) {
                case 1:
                    XmlTextReader rdr = new XmlTextReader(stream);
                    rdr.moveToContent();
                    if (rdr.getLocalName().equals("Workbook")) {
                        info.m_FileFormatType = FileFormatType.EXCEL2003_XML;
                    } else if (rdr.getLocalName().equals("VisioDocument")) {
                        info.m_FileFormatType = FileFormatType.VDX;
                    } else {
                        info.m_FileFormatType = FileFormatType.XML;
                    }
                    stream.seek(0, SeekOrigin.Begin);
                    break;
                case 2:
                    info.m_FileFormatType = FileFormatType.HTML;
                    break;
                default:
                    int imageType = ImageUtil.getImageType(stream);
                    info.m_FileFormatType = FileFormatUtil.imageTypeToFileFormatFormat(imageType);
                    break;
            }
            if (info.m_FileFormatType == FileFormatType.UNKNOWN && fileName != null) {
                String extension = Path.getExtension(fileName);
                if (extension != null) {
                    switch (extension.toLowerCase()) {
                        case ".csv":
                            info.m_FileFormatType = FileFormatType.CSV;
                            break;
                        case ".txt":
                            info.m_FileFormatType = FileFormatType.TAB_DELIMITED;
                            break;
                        case ".vss":
                            info.m_FileFormatType = FileFormatType.VSS;
                            break;
                        case ".vst":
                            info.m_FileFormatType = FileFormatType.VST;
                            break;
                        case ".vtx":
                            info.m_FileFormatType = FileFormatType.VTX;
                            break;
                        case ".vsx":
                            info.m_FileFormatType = FileFormatType.VSX;
                            break;
                    }
                }
            }
        }
        return info;
    }

    static int imageTypeToFileFormatFormat(int imageType) {
        switch (imageType) {
            case ImageTypeCore.BMP:
                return FileFormatType.BMP;
            case ImageTypeCore.PNG:
                return FileFormatType.PNG;
            case ImageTypeCore.JPEG:
                return FileFormatType.JPG;
            case ImageTypeCore.EMF:
                return FileFormatType.EMF;
            case ImageTypeCore.WMF:
                return FileFormatType.WMF;
            case ImageTypeCore.GIF:
                return FileFormatType.GIF;
            case ImageTypeCore.TIFF:
                return FileFormatType.TIFF;
        }
        return FileFormatType.UNKNOWN;
    }

    private static boolean readContentTypes(ZipArchive zipFile, FileFormatInfo info) {
        ZipArchiveEntry entry = zipFile.getEntry("[Content_Types].xml");
        info.m_FileFormatType = FileFormatType.UNKNOWN;
        if (entry == null) {
            return false;
        }
        try (Stream entryStream = entry.open(); XmlTextReader rdr = new XmlTextReader(entryStream)) {
            rdr.moveToContent();
            if (rdr.isEmptyElement()) {
                return true;
            }
            rdr.read();
            while (rdr.getNodeType() != XmlNodeType.END_ELEMENT) {
                rdr.moveToContent();
                if (rdr.getNodeType() != XmlNodeType.ELEMENT) {
                    rdr.skip();
                    continue;
                }
                String contentType = rdr.getAttribute("ContentType");
                switch (contentType == null ? "" : contentType) {
                    case "application/vnd.ms-visio.drawing.main+xml":
                        info.m_FileFormatType = FileFormatType.VSDX;
                        break;
                    case "application/vnd.ms-visio.template.main+xml":
                        info.m_FileFormatType = FileFormatType.VSTX;
                        break;
                    case "application/vnd.ms-visio.stencil.main+xml":
                        info.m_FileFormatType = FileFormatType.VSSX;
                        break;
                    case "application/vnd.ms-visio.drawing.macroEnabled.main+xml":
                        info.m_FileFormatType = FileFormatType.VSDM;
                        break;
                    case "application/vnd.ms-visio.stencil.macroEnabled.main+xml":
                        info.m_FileFormatType = FileFormatType.VSSM;
                        break;
                    case "application/vnd.ms-visio.template.macroEnabled.main+xml":
                        info.m_FileFormatType = FileFormatType.VSTM;
                        break;
                    default:
                        break;
                }
                if (info.m_FileFormatType != FileFormatType.UNKNOWN) {
                    break;
                }
                rdr.skip();
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
