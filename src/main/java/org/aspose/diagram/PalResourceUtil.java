package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/**
 */
class PalResourceUtil {

    /**
     * Retrieves the XML character type data from an embedded resource.
     *
     * @return a byte array containing the XML character type information
     */
    static byte[] getXmlCharType() {
        InputStream resourceStream = getResourceStream(
                "Aspose.Diagram.Aspose.Foundation.Pal.AsposeXmlCharType.bin");
        return PalStreamUtil.copyStreamToByteArray(new Stream(resourceStream), true);
    }

    /**
     * Loads an embedded resource as a stream.
     *
     * @param fileName the name of the embedded resource
     * @return an InputStream for the requested resource, or null if not found
     */
    static InputStream getResourceStream(String fileName) {
        return PalResourceUtil.class.getClassLoader().getResourceAsStream(fileName);
    }

}
