package org.aspose.diagram;

/**
 * Class is used to read data from TIFF image file directory (IFD).
 * It helps to read TIFF resolution and check TIFF conformance.
 * 
 */
class TiffDataReader {

    /**
     * Returns true if this image is a Tiff
     *
     * @param data byte array containing the TIFF file data
     * @return true if the data appears to be a TIFF file, false otherwise
     */
    static boolean isTiff(byte[] data) {
        try (MemoryStream stream = new MemoryStream(data)) {
            BinaryReader reader = new BinaryReader(stream);
            // The byte order used within the file. We can use it to detect if this is TIFF or not.
            int byteOrder = reader.readInt16(); 
            return (byteOrder == 0x4949) || (byteOrder == 0x4d4d);
        }
    }
}
