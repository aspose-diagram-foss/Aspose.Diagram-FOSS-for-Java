package org.aspose.diagram;

/**
 * Specifies (in an autoportable way) how text, ignorable and significant whitespace will be returned by AnyXmlReader.
 */
final class AnyXmlTextHandling {
    private AnyXmlTextHandling() {
        // Prevent instantiation.
    }

    // No text and whitespace is returned to the caller. Only elements are returned.
    static final int NONE = 0x0000;
    static final int TEXT = 0x0001;
    static final int SIGNIFICANT_WHITESPACE = 0x0002;
    static final int WHITESPACE = 0x0004;
    // Text and significant whitespace is returned. This is the mode to read most of the "normal" XML documents.
    static final int TEXT_AND_SIGNIFICANT = TEXT | SIGNIFICANT_WHITESPACE;
    // Text, significant and ignorable whitespace is returned to the caller. Returning ignorable whitespace to the caller is used when reading ODT because ODT rules for whitespace are different from .NET.
    static final int TEXT_AND_SIGNIFICANT_AND_IGNORABLE = TEXT | SIGNIFICANT_WHITESPACE | WHITESPACE;
}
