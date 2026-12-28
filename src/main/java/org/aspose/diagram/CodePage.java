package org.aspose.diagram;

import java.util.Hashtable;

/**
 * Constants and utility methods for code pages and font character sets.
 */
class CodePage {
    /**
     * No ctor.
     */
    private CodePage() {
    }

    static final int SYMBOL_CHAR_SET = 2;
    static final int DOS_LATIN_US_CODE_PAGE = 437;
    static final int DOS_LATIN1_CODE_PAGE = 850;
    static final int CODE_PAGE_UTF16 = 1200;
    static final int CODE_PAGE_UTF16_BE = 1201;
    static final int WINDOWS_LATIN1_CODE_PAGE = 1252;
    static final int MACINTOSH_ROMAN_CODE_PAGE = 10000;
    static final int CODE_PAGE_UTF32 = 12000;
    static final int CODE_PAGE_UTF32_BE = 12001;
    static final int CODE_PAGE_UTF7 = 65000;
    static final int CODE_PAGE_UTF8 = 65001;


    static {
        
    }

    /**
     * Returns BOM for UTF-7. .NET doesn't know it. See gUtf7Bom.
     */
    static byte[] getUtf7Bom() {
        return gUtf7Bom;
    }

    private static final byte[] gUtf7Bom = new byte[] { 0x2B, 0x2F, 0x76, 0x38, 0x2D };
    
}
