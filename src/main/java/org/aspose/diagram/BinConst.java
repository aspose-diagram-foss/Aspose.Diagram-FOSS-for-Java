package org.aspose.diagram;

class BinConst {
	private BinConst() {
        // Utility class - prevent instantiation.
    }

    static final int IS_STR = 0xE8;           // sign that it's string
    static final int IS_COMPLEX_DATA = 0xE9;  // sign that it's complex object(PNT,GUID)
    static final int IS_CURRENCY = 0x6E;
    static final int IS_IN_CHUNK = -3;        // sign that string is in chunk
    static final int IS_INH = -2;             // sign that value is inherited. We should check it. It's not clear
    static final int IS_NO_FORMULA = -4;      // sign that F='NoFormula'

    static final String INH = "Inh";
    static final String NO_FORMULA = "No Formula";
    static final String NULL = "null";

}
