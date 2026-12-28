package org.aspose.diagram;

/**
 * Units of measure.
 */
public final class MeasureConst {
    // Prevent instantiation
    private MeasureConst() {}

    /** Acre. */
    public static final int AC = 36;
    /** Ciceros. */
    public static final int C = 54;
    /** Ciceros/didits. */
    public static final int C_D = 52;
    /** Centimetres. */
    public static final int CM = 69;
    /** Didots. */
    public static final int D = 53;
    /** Default length units. */
    public static final int DL = 64;
    /** Default page units. */
    public static final int DP = 63;
    /** Default type units. */
    public static final int DT = 48;
    /** Feet/inch. */
    public static final int F_I = 67;
    /** Feet. */
    public static final int FT = 66;
    /** Hectare. */
    public static final int HA = 37;
    /** Inches. */
    public static final int IN = 65;
    /** Inches fractional. */
    public static final int IN_F = 73;
    /** Kilometres. */
    public static final int KM = 72;
    /** Metres. */
    public static final int M = 71;
    /** Miles. */
    public static final int MI = 68;
    /** Miles fractional. */
    public static final int MI_F = 74;
    /** Millimetres. */
    public static final int MM = 70;
    /** Nautical miles. */
    public static final int NM = 76;
    /** Picas. */
    public static final int P = 51;
    /** Points. */
    public static final int PT = 50;
    /** Picas/points. */
    public static final int P_PT = 49;
    /** Yards. */
    public static final int YD = 75;
    /** Degrees. */
    public static final int AD = 81;
    /** Minutes. */
    public static final int AM = 84;
    /** Seconds. */
    public static final int AS = 85;
    /** Default angle units. */
    public static final int DA = 80;
    /** Fractional degree. */
    public static final int DEG = 82;
    /** Radians. */
    public static final int RAD = 83;
    /** Default duration units. */
    public static final int DE = 42;
    /** Elapsed days. */
    public static final int ED = 44;
    /** Elapsed hours. */
    public static final int EH = 45;
    /** Elapsed minutes. */
    public static final int EM = 46;
    /** Elapsed seconds. */
    public static final int ES = 47;
    /** Elapsed weeks. */
    public static final int EW = 43;
    /** Date and time. */
    public static final int DATE = 40;
    /** Boolean. */
    public static final int BOOL = 97;
    /** A color value. */
    public static final int COLOR = 251;
    /** Currency. */
    public static final int CY = 111;
    /** A global unique identifier. */
    public static final int GUID = 95;
    /** Multidimential value. */
    public static final int MULTIDIM = 233;
    /** Number. */
    public static final int NUM = 32;
    /** Nurbs curve data. */
    public static final int NURBS = 138;
    /** Percent. */
    public static final int PER = 33;
    /** 2-D coordinate. */
    public static final int PNT = 225;
    /** Polyline point data. */
    public static final int POLYLINE = 139;
    /** String. */
    public static final int STR = 231;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;


    static String getName(int unit) {
        switch (unit) {
            case AC: return "AC";
            case C: return "C";
            case C_D: return "C_D";
            case CM: return "CM";
            case D: return "D";
            case DL: return "DL";
            case DP: return "DP";
            case DT: return "DT";
            case F_I: return "F_I";
            case FT: return "FT";
            case HA: return "HA";
            case IN: return "IN";
            case IN_F: return "IN_F";
            case KM: return "KM";
            case M: return "M";
            case MI: return "MI";
            case MI_F: return "MI_F";
            case MM: return "MM";
            case NM: return "NM";
            case P: return "P";
            case PT: return "PT";
            case P_PT: return "P_PT";
            case YD: return "YD";
            case AD: return "AD";
            case AM: return "AM";
            case AS: return "AS";
            case DA: return "DA";
            case DEG: return "DEG";
            case RAD: return "RAD";
            case DE: return "DE";
            case ED: return "ED";
            case EH: return "EH";
            case EM: return "EM";
            case ES: return "ES";
            case EW: return "EW";
            case DATE: return "DATE";
            case BOOL: return "BOOL";
            case COLOR: return "COLOR";
            case CY: return "CY";
            case GUID: return "GUID";
            case MULTIDIM: return "MULTIDIM";
            case NUM: return "NUM";
            case NURBS: return "NURBS";
            case PER: return "PER";
            case PNT: return "PNT";
            case POLYLINE: return "POLYLINE";
            case STR: return "STR";
            case UNDEFINED: return "UNDEFINED";
            default: return Integer.toString(unit);
        }
    }
}
