package org.aspose.diagram;

/**
 * Contains data returned by {@link FileFormatUtil} file format detection methods.
 */
public class FileFormatInfo {
    int m_FileFormatType = FileFormatType.UNKNOWN;
    boolean m_IsEncrypted;
    boolean m_IsProtectedByRMS;
    Guid m_Clsid;

    /**
     * Gets whether the file is protected by Microsoft Rights Management Server.
     */
    boolean isProtectedByRMS() {
        return m_IsProtectedByRMS;
    }

    /**
     * Returns true if the document is encrypted and requires a password to open.
     */
    boolean isEncrypted() {
        return m_IsEncrypted;
    }

    /**
     * Gets the detected file format.
     *
     * @return the detected file format.
     */
    public int getFileFormatType() {
        return m_FileFormatType;
    }
}
