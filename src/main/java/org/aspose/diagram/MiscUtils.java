package org.aspose.diagram;

import java.io.File;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Base64;
import java.util.Date;
import java.util.Locale;

/**
 */
abstract class MiscUtils {

    MiscUtils() {
    }

    static DateTime strToDate(String date, Date default_) {
        if (emptyOrNull(date))
            return new DateTime(default_);
        try {
            Instant instant = Instant.parse(date);
            return new DateTime(instant.toEpochMilli());
        } catch (Exception e) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
                sdf.setLenient(true);
                return new DateTime(sdf.parse(date).getTime());
            } catch (Exception ex) {
                return new DateTime(default_);
            }
        }
    }

    static DateTime parseUTC(String value) {
        try {
            if (value.charAt(value.length() - 1) == 'Z') {
                value = value.substring(0, value.length() - 1);
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")
                    .withZone(ZoneOffset.UTC);
            Instant instant = Instant.from(formatter.parse(value));
            return new DateTime(instant.toEpochMilli());
        } catch (Exception e) {
            return new DateTime(0);
        }
    }

    static String toUTCString(Date time) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        sdf.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return sdf.format(time);
    }

    static String dateToIsoString(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        return sdf.format(date);
    }

    static boolean emptyOrNull(String str) {
        return str == null || str.isEmpty();
    }

    static String version(long num) {
        long ver = num;
        long build = ver & 0xFFFFL;
        long revision = (ver >> 16) & 0x1FL;
        long minor = (ver >> 21) & 0x1FL;
        long major = (ver >> 26) & 0x1FL;
        return major + "." + minor + "." + revision + "." + build;
    }

    static long version(String str) {
        long ret = 0;
        try {
            String[] arr = str.split("\\.");
            long build = Long.parseLong(arr[3]);
            long revision = Long.parseLong(arr[2]) << 16;
            long minor = Long.parseLong(arr[1]) << 21;
            long major = Long.parseLong(arr[0]) << 26;
            ret = build | revision | minor | major;
        } catch (Exception e) {

        }
        return ret;
    }

    static byte[] base64ToByteArray(String str) {
        if (str == null) return null;
        return Base64.getDecoder().decode(str.replaceAll("\\s", ""));
    }

    static String byteArrayToBase64(byte[] arr) {
        if (arr == null) return "";
        return Base64.getEncoder().encodeToString(arr);
    }

    static Color colorFromString(String str) {
        return ColorTranslator.fromHtml(str);
    }

    static String colorToString(java.awt.Color color) {
        if (color == null) {
            color = Color.EMPTY;
        }
        String ret = "#" + String.format("%02X", (byte) color.getRed())
                + String.format("%02X", (byte) color.getGreen())
                + String.format("%02X", (byte) color.getBlue());
        return ret;
    }

    static String guidToString(Guid guid) {
        return "{" + guid.toString().toUpperCase() + "}";
    }

    static int measureFromString(String str) {
        int ret = MeasureConst.UNDEFINED;
        switch (str) {
            case MeasureConstS.UNDEFINED:
                ret = MeasureConst.UNDEFINED;
                break;
            case MeasureConstS.AC:
                ret = MeasureConst.AC;
                break;
            case MeasureConstS.C:
                ret = MeasureConst.C;
                break;
            case MeasureConstS.C_D:
                ret = MeasureConst.C_D;
                break;
            case MeasureConstS.CM:
                ret = MeasureConst.CM;
                break;
            case MeasureConstS.D:
                ret = MeasureConst.D;
                break;
            case MeasureConstS.DL:
                ret = MeasureConst.DL;
                break;
            case MeasureConstS.DP:
                ret = MeasureConst.DP;
                break;
            case MeasureConstS.DT:
                ret = MeasureConst.DT;
                break;
            case MeasureConstS.F_I:
                ret = MeasureConst.F_I;
                break;
            case MeasureConstS.FT:
                ret = MeasureConst.FT;
                break;
            case MeasureConstS.HA:
                ret = MeasureConst.HA;
                break;
            case MeasureConstS.IN:
                ret = MeasureConst.IN;
                break;
            case MeasureConstS.IN_F:
                ret = MeasureConst.IN_F;
                break;
            case MeasureConstS.KM:
                ret = MeasureConst.KM;
                break;
            case MeasureConstS.M:
                ret = MeasureConst.M;
                break;
            case MeasureConstS.MI:
                ret = MeasureConst.MI;
                break;
            case MeasureConstS.MI_F:
                ret = MeasureConst.MI_F;
                break;
            case MeasureConstS.MM:
                ret = MeasureConst.MM;
                break;
            case MeasureConstS.NM:
                ret = MeasureConst.NM;
                break;
            case MeasureConstS.P:
                ret = MeasureConst.P;
                break;
            case MeasureConstS.PT:
                ret = MeasureConst.PT;
                break;
            case MeasureConstS.P_PT:
                ret = MeasureConst.P_PT;
                break;
            case MeasureConstS.YD:
                ret = MeasureConst.YD;
                break;
            case MeasureConstS.AD:
                ret = MeasureConst.AD;
                break;
            case MeasureConstS.AM:
                ret = MeasureConst.AM;
                break;
            case MeasureConstS.AS:
                ret = MeasureConst.AS;
                break;
            case MeasureConstS.DA:
                ret = MeasureConst.DA;
                break;
            case MeasureConstS.DEG:
                ret = MeasureConst.DEG;
                break;
            case MeasureConstS.RAD:
                ret = MeasureConst.RAD;
                break;
            case MeasureConstS.DE:
                ret = MeasureConst.DE;
                break;
            case MeasureConstS.ED:
                ret = MeasureConst.ED;
                break;
            case MeasureConstS.EH:
                ret = MeasureConst.EH;
                break;
            case MeasureConstS.EM:
                ret = MeasureConst.EM;
                break;
            case MeasureConstS.ES:
                ret = MeasureConst.ES;
                break;
            case MeasureConstS.EW:
                ret = MeasureConst.EW;
                break;
            case MeasureConstS.DATE:
                ret = MeasureConst.DATE;
                break;
            case MeasureConstS.BOOL:
                ret = MeasureConst.BOOL;
                break;
            case MeasureConstS.COLOR:
                ret = MeasureConst.COLOR;
                break;
            case MeasureConstS.CY:
                ret = MeasureConst.CY;
                break;
            case MeasureConstS.GUID:
                ret = MeasureConst.GUID;
                break;
            case MeasureConstS.MULTIDIM:
                ret = MeasureConst.MULTIDIM;
                break;
            case MeasureConstS.NUM:
                ret = MeasureConst.NUM;
                break;
            case MeasureConstS.NURBS:
                ret = MeasureConst.NURBS;
                break;
            case MeasureConstS.PER:
                ret = MeasureConst.PER;
                break;
            case MeasureConstS.PNT:
                ret = MeasureConst.PNT;
                break;
            case MeasureConstS.POLYLINE:
                ret = MeasureConst.POLYLINE;
                break;
            case MeasureConstS.STR:
                ret = MeasureConst.STR;
                break;
            default:
                break;
        }
        return ret;
    }

    static String stringFromMeasure(int ms) {
        String ret = ShareConst.EMPTY;
        switch (ms) {
            case MeasureConst.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case MeasureConst.AC:
                ret = MeasureConstS.AC;
                break;
            case MeasureConst.C:
                ret = MeasureConstS.C;
                break;
            case MeasureConst.C_D:
                ret = MeasureConstS.C_D;
                break;
            case MeasureConst.CM:
                ret = MeasureConstS.CM;
                break;
            case MeasureConst.D:
                ret = MeasureConstS.D;
                break;
            case MeasureConst.DL:
                ret = MeasureConstS.DL;
                break;
            case MeasureConst.DP:
                ret = MeasureConstS.DP;
                break;
            case MeasureConst.DT:
                ret = MeasureConstS.DT;
                break;
            case MeasureConst.F_I:
                ret = MeasureConstS.F_I;
                break;
            case MeasureConst.FT:
                ret = MeasureConstS.FT;
                break;
            case MeasureConst.HA:
                ret = MeasureConstS.HA;
                break;
            case MeasureConst.IN:
                ret = MeasureConstS.IN;
                break;
            case MeasureConst.IN_F:
                ret = MeasureConstS.IN_F;
                break;
            case MeasureConst.KM:
                ret = MeasureConstS.KM;
                break;
            case MeasureConst.M:
                ret = MeasureConstS.M;
                break;
            case MeasureConst.MI:
                ret = MeasureConstS.MI;
                break;
            case MeasureConst.MI_F:
                ret = MeasureConstS.MI_F;
                break;
            case MeasureConst.MM:
                ret = MeasureConstS.MM;
                break;
            case MeasureConst.NM:
                ret = MeasureConstS.NM;
                break;
            case MeasureConst.P:
                ret = MeasureConstS.P;
                break;
            case MeasureConst.PT:
                ret = MeasureConstS.PT;
                break;
            case MeasureConst.P_PT:
                ret = MeasureConstS.P_PT;
                break;
            case MeasureConst.YD:
                ret = MeasureConstS.YD;
                break;
            case MeasureConst.AD:
                ret = MeasureConstS.AD;
                break;
            case MeasureConst.AM:
                ret = MeasureConstS.AM;
                break;
            case MeasureConst.AS:
                ret = MeasureConstS.AS;
                break;
            case MeasureConst.DA:
                ret = MeasureConstS.DA;
                break;
            case MeasureConst.DEG:
                ret = MeasureConstS.DEG;
                break;
            case MeasureConst.RAD:
                ret = MeasureConstS.RAD;
                break;
            case MeasureConst.DE:
                ret = MeasureConstS.DE;
                break;
            case MeasureConst.ED:
                ret = MeasureConstS.ED;
                break;
            case MeasureConst.EH:
                ret = MeasureConstS.EH;
                break;
            case MeasureConst.EM:
                ret = MeasureConstS.EM;
                break;
            case MeasureConst.ES:
                ret = MeasureConstS.ES;
                break;
            case MeasureConst.EW:
                ret = MeasureConstS.EW;
                break;
            case MeasureConst.DATE:
                ret = MeasureConstS.DATE;
                break;
            case MeasureConst.BOOL:
                ret = MeasureConstS.BOOL;
                break;
            case MeasureConst.COLOR:
                ret = MeasureConstS.COLOR;
                break;
            case MeasureConst.CY:
                ret = MeasureConstS.CY;
                break;
            case MeasureConst.GUID:
                ret = MeasureConstS.GUID;
                break;
            case MeasureConst.MULTIDIM:
                ret = MeasureConstS.MULTIDIM;
                break;
            case MeasureConst.NUM:
                ret = MeasureConstS.NUM;
                break;
            case MeasureConst.NURBS:
                ret = MeasureConstS.NURBS;
                break;
            case MeasureConst.PER:
                ret = MeasureConstS.PER;
                break;
            case MeasureConst.PNT:
                ret = MeasureConstS.PNT;
                break;
            case MeasureConst.POLYLINE:
                ret = MeasureConstS.POLYLINE;
                break;
            case MeasureConst.STR:
                ret = MeasureConstS.STR;
                break;
            default:
                break;
        }
        return ret;
    }

    static String typeValueToString(int typeValue) {
        String ret = ShapeConst.ShapeType.SHAPE;
        switch (typeValue) {
            case TypeValue.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case TypeValue.GROUP:
                ret = ShapeConst.ShapeType.GROUP;
                break;
            case TypeValue.SHAPE:
                ret = ShapeConst.ShapeType.SHAPE;
                break;
            case TypeValue.GUIDE:
                ret = ShapeConst.ShapeType.GUIDE;
                break;
            case TypeValue.FOREIGN:
                ret = ShapeConst.ShapeType.FOREIGN;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr", Integer.toString(typeValue)));
                break;
        }
        return ret;
    }

    static int typeValueFromString(String str) {
        int ret = TypeValue.GROUP;
        switch (str) {
            case ShareConst.EMPTY:
                ret = TypeValue.UNDEFINED;
                break;
            case ShapeConst.ShapeType.GROUP:
                ret = TypeValue.GROUP;
                break;
            case ShapeConst.ShapeType.SHAPE:
                ret = TypeValue.SHAPE;
                break;
            case ShapeConst.ShapeType.GUIDE:
                ret = TypeValue.GUIDE;
                break;
            case ShapeConst.ShapeType.FOREIGN:
                ret = TypeValue.FOREIGN;
                break;
            default:
                break;
        }
        return ret;
    }

    static int windowTypeValueFromString(String str) {
        int ret = WindowTypeValue.DRAWING;
        switch (str) {
            case ShareConst.EMPTY:
                ret = WindowTypeValue.UNDEFINED;
                break;
            case WindowConst.WindowTypeConst.DRAWING:
                ret = WindowTypeValue.DRAWING;
                break;
            case WindowConst.WindowTypeConst.SHEET:
                ret = WindowTypeValue.SHEET;
                break;
            case WindowConst.WindowTypeConst.STENCIL:
                ret = WindowTypeValue.STENCIL;
                break;
            case WindowConst.WindowTypeConst.ICON:
                ret = WindowTypeValue.ICON;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr2", str));
                break;
        }
        return ret;
    }

    static String windowTypeValueToString(int windowTypeValue) {
        String ret = WindowConst.WindowTypeConst.DRAWING;
        switch (windowTypeValue) {
            case WindowTypeValue.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case WindowTypeValue.DRAWING:
                ret = WindowConst.WindowTypeConst.DRAWING;
                break;
            case WindowTypeValue.SHEET:
                ret = WindowConst.WindowTypeConst.SHEET;
                break;
            case WindowTypeValue.STENCIL:
                ret = WindowConst.WindowTypeConst.STENCIL;
                break;
            case WindowTypeValue.ICON:
                ret = WindowConst.WindowTypeConst.ICON;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr2", Integer.toString(windowTypeValue)));
                break;
        }
        return ret;
    }

    static int containerTypeValueFromString(String str) {
        int ret = ContainerTypeValue.DOCUMENT;
        switch (str) {
            case ShareConst.EMPTY:
                ret = ContainerTypeValue.UNDEFINED;
                break;
            case WindowConst.ContainerTypeConst.DOCUMENT:
                ret = ContainerTypeValue.DOCUMENT;
                break;
            case WindowConst.ContainerTypeConst.PAGE:
                ret = ContainerTypeValue.PAGE;
                break;
            case WindowConst.ContainerTypeConst.MASTER:
                ret = ContainerTypeValue.MASTER;
                break;
            case WindowConst.ContainerTypeConst.STYLE:
                ret = ContainerTypeValue.STYLE;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr3", str));
                break;
        }
        return ret;
    }

    static String containerTypeValueToString(int containerTypeValue) {
        String ret = WindowConst.ContainerTypeConst.DOCUMENT;
        switch (containerTypeValue) {
            case ContainerTypeValue.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case ContainerTypeValue.DOCUMENT:
                ret = WindowConst.ContainerTypeConst.DOCUMENT;
                break;
            case ContainerTypeValue.PAGE:
                ret = WindowConst.ContainerTypeConst.PAGE;
                break;
            case ContainerTypeValue.MASTER:
                ret = WindowConst.ContainerTypeConst.MASTER;
                break;
            case ContainerTypeValue.STYLE:
                ret = WindowConst.ContainerTypeConst.STYLE;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr3", Integer.toString(containerTypeValue)));
                break;
        }
        return ret;
    }

    static int foreignTypeFromString(String str) {
        int ret = ForeignType.UNDEFINED;
        switch (str) {
            case ShareConst.EMPTY:
                ret = ForeignType.UNDEFINED;
                break;
            case DGConst.ForeignDataConst.OBJECT:
                ret = ForeignType.OBJECT;
                break;
            case DGConst.ForeignDataConst.ENH_METAFILE:
                ret = ForeignType.ENH_METAFILE;
                break;
            case DGConst.ForeignDataConst.METAFILE:
                ret = ForeignType.METAFILE;
                break;
            case DGConst.ForeignDataConst.BITMAP:
                ret = ForeignType.BITMAP;
                break;
            case DGConst.ForeignDataConst.INK:
                ret = ForeignType.INK;
                break;
        }
        return ret;
    }

    static String foreignTypeToString(int foreignType) {
        String ret = ShareConst.EMPTY;
        switch (foreignType) {
            case ForeignType.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case ForeignType.OBJECT:
                ret = DGConst.ForeignDataConst.OBJECT;
                break;
            case ForeignType.ENH_METAFILE:
                ret = DGConst.ForeignDataConst.ENH_METAFILE;
                break;
            case ForeignType.METAFILE:
                ret = DGConst.ForeignDataConst.METAFILE;
                break;
            case ForeignType.BITMAP:
                ret = DGConst.ForeignDataConst.BITMAP;
                break;
            case ForeignType.INK:
                ret = DGConst.ForeignDataConst.INK;
                break;
        }
        return ret;
    }

    static int compressionTypeFromString(String str) {
        int ret = CompressionType.UNDEFINED;
        switch (str) {
            case ShareConst.EMPTY:
                ret = CompressionType.UNDEFINED;
                break;
            case DGConst.ForeignDataConst.GIF:
                ret = CompressionType.GIF;
                break;
            case DGConst.ForeignDataConst.JPEG:
            case DGConst.ForeignDataConst.JPG:
                ret = CompressionType.JPEG;
                break;
            case DGConst.ForeignDataConst.NO:
            case DGConst.ForeignDataConst.NONE:
                ret = CompressionType.NO;
                break;
            case DGConst.ForeignDataConst.PNG:
                ret = CompressionType.PNG;
                break;
            case DGConst.ForeignDataConst.TIFF:
                ret = CompressionType.TIFF;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr3", str));
                break;
        }
        return ret;
    }

    static String compressionTypeToString(int compressionType) {
        String ret = ShareConst.EMPTY;
        switch (compressionType) {
            case CompressionType.UNDEFINED:
                ret = ShareConst.EMPTY;
                break;
            case CompressionType.GIF:
                ret = DGConst.ForeignDataConst.GIF;
                break;
            case CompressionType.JPEG:
                ret = DGConst.ForeignDataConst.JPEG;
                break;
            case CompressionType.NO:
                ret = DGConst.ForeignDataConst.NO;
                break;
            case CompressionType.PNG:
                ret = DGConst.ForeignDataConst.PNG;
                break;
            case CompressionType.TIFF:
                ret = DGConst.ForeignDataConst.TIFF;
                break;
            default:
                Except.diagramException(Resource.getString("unknowtypeerr3", Integer.toString(compressionType)));
                break;
        }
        return ret;
    }

    /**
     * Returns true if the value is odd (not even).
     */
    static boolean isOdd(long value) {
        return ((value & 0x01) != 0);
    }

    /**
     * Integer divide and round up if necessary so the remainder will be zero.
     */
    static int divUp(long value, int divider) {
        long result = value / divider;
        if ((value % divider) != 0)
            result++;
        return (int) result;
    }

    /**
     * Rounds up the value to be divisible by divider with zero remainder.
     */
    static int roundUp(long value, int divider) {
        return divUp(value, divider) * divider;
    }

    /**
     * Moves position in the stream to the next boundary of the page of the specified size.
     * Grows the stream if necessary.
     */
    static void seekToNextPage(Stream stream, int pageSize) {
        int newPos = roundUp(stream.getPosition(), pageSize);

        if (stream.getLength() < newPos)
            stream.setLength(newPos);

        stream.setPosition(newPos);
    }

    /**
     * Copies from the current position in src stream till the end.
     * Copies into the current position in dst stream.
     */
    static void copyStream(Stream srcStream, Stream dstStream) {
        if (srcStream == null)
            throw new ArgumentNullException("srcStream");
        if (dstStream == null)
            throw new ArgumentNullException("dstStream");

        byte[] buf = new byte[4096];
        while (true) {
            int bytesRead = srcStream.read(buf, 0, buf.length);
            // Read returns 0 when reached end of stream. Checking for negative too to make it conceptually close to Java.
            if (bytesRead <= 0)
                break;
            else
                dstStream.write(buf, 0, bytesRead);
        }
    }

    /**
     */
    static void copyStreamFromSrc(Stream source, Stream dest) {
        long position = source.getPosition();
        byte[] data = new byte[4096];
        while (true) {
            int size = source.read(data, 0, data.length);
            if (size > 0) {
                dest.write(data, 0, size);
            } else {
                break;
            }
        }
        dest.seek(0, SeekOrigin.Begin);
        source.seek(position, SeekOrigin.Begin);
    }

    /**
     * If the source stream is a memory stream, then returns it.
     * Otherwise copies the source into a new memory stream and returns it.
     */
    static MemoryStream copyStreamIfNotMemory(Stream srcStream) {
        if (srcStream instanceof MemoryStream) {
            return (MemoryStream) srcStream;
        } else {
            MemoryStream result = new MemoryStream((int) srcStream.getLength());
            copyStream(srcStream, result);
            return result;
        }
    }

    /**
     * Copies a complete stream into a new byte array.
     */
    static byte[] copyStreamToByteArray(Stream srcStream) {
        if (srcStream == null)
            throw new ArgumentNullException("srcStream");

        byte[] result = new byte[(int) srcStream.getLength()];
        try (MemoryStream dstStream = new MemoryStream(result)) {
            srcStream.setPosition(0);
            copyStream(srcStream, dstStream);
            return result;
        }
    }

    /**
     * Returns true if the string is not null and not empty.
     */
    static boolean hasChars(String value) {
        return (value != null) && (value.length() > 0);
    }

    static void checkHasChars(String value, String paramName) {
        if (!hasChars(value))
            throw new ArgumentException("The argument cannot be null or empty string.", paramName);
    }


    /**
     * Casts a double to int32 in a way that uint32 are "correctly" casted too (they become negative numbers).
     */
    static int castDoubleToInt(double value) {
        long temp = (long) value;
        return (int) temp;
    }

    /**
     * Check if the text contains the specified string.
     */
    static boolean contains(String text, String searchStr, boolean ignoreCase) {
        if (ignoreCase) {
            text = text.toUpperCase();
            searchStr = searchStr.toUpperCase();
        }
        return (text.indexOf(searchStr) >= 0);
    }

    /**
     * Converts hex digit chars 0-9, A-F, a-f to a correspondent digit 0-15.
     */
    static int hexCharToDigit(char digit) {
        if (digit > '9')
            return (((digit <= 'F') ? (digit - 'A') : (digit - 'a')) + 10);
        return (digit - '0');
    }

    /**
     * Checks if a character is a valid hex digit character: 0-9, A-F, or a-f.
     */
    static boolean isHexDigit(char ch) {
        return ((ch >= '0') && (ch <= '9')) ||
               ((ch >= 'A') && (ch <= 'F')) ||
               ((ch >= 'a') && (ch <= 'f'));
    }

    

    /**
     * Compares strings using case insensitive compare and returns true if they are same.
     */
    static boolean equalsIgnoreCase(String a, String b) {
        return PalString.equalsIgnoreCase(a, b);
    }

    static double parseDouble(String s) {
        return Double.parseDouble(s);
    }

    /**
     * Tries to parse a double from a string.
     * The out parameter is represented as a one‑element double array.
     */
    static boolean tryParse(String value, double[] result) {
        // result must have length >= 1
        try {
            if (isNumber(value)) {
                result[0] = Double.parseDouble(value.trim().replace(",", "."));
                return true;
            } else {
                result[0] = Double.NaN;
                return false;
            }
        } catch (Exception e) {
            result[0] = Double.NaN;
            return false;
        }
    }

    static boolean isNumber(String text) {
        if (text == null || text.isEmpty())
            return false;
        text = text.trim();
        if (text.length() == 0)
            return false;
        int point = 0;
        int sci = 0;
        boolean numeric = false;
        char decimalPoint = DecimalFormatSymbols.getInstance().getDecimalSeparator();

        char groupingSeparator = DecimalFormatSymbols.getInstance().getGroupingSeparator();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < '0' || ch > '9') {
                if (ch == decimalPoint || ch == '.') {
                    point++;
                    if (point > 1 || text.length() == 1)
                        return false;
                } else {
                    switch (ch) {
                        case '-':
                        case '+':
                            if (i != 0 || text.length() == 1)
                                return false;
                            break;
                        case 'E':
                        case 'e':
                            if (text.length() == 1 || i == 0 || i + 1 >= text.length())
                                return false;
                            char next = text.charAt(i + 1);
                            if (next == '+' || next == '-') {
                                if (i + 2 >= text.length())
                                    return false;
                                if (!Character.isDigit(text.charAt(i + 2)))
                                    return false;
                            } else if (!Character.isDigit(next)) {
                                return false;
                            }
                            sci++;
                            if (sci > 1)
                                return false;
                            i++; // skip the sign/digit we just examined
                            break;
                        default:
                            if (point != 0) {
                                return false;
                            }
                            if (ch == groupingSeparator) {
                                if (i + 3 >= text.length())
                                    return false;
                                for (int j = 0; j < 3; j++) {
                                    if (!Character.isDigit(text.charAt(i + 1 + j))) {
                                        return false;
                                    }
                                }
                                i += 3;
                            } else {
                                return false;
                            }
                            break;
                    }
                }
            } else {
                numeric = true;
            }
        }
        return numeric;
    }

    static String longToString(long val) {
        return Long.toString(val);
    }

    static String intToString(int val) {
        return Integer.toString(val);
    }

    /**
     * Replacement for C# double.ToString(CultureInfo.InvariantCulture) "G" format.
     * Java's Double.toString produces the same shortest round-trip digits but differs
     * in: integral values ("0.0" vs "0"), the fixed/scientific threshold (1e7 vs 1e15),
     * the ".0" mantissa and two-digit exponent in scientific notation.
     */
    static String doubleToString(double value) {
        if (value == 0) {
            return "0";
        }
        String s = Double.toString(value);
        int e = s.indexOf('E');
        if (e == -1) {
            return s.endsWith(".0") ? s.substring(0, s.length() - 2) : s;
        }
        int exp = Integer.parseInt(s.substring(e + 1));
        String mant = s.substring(0, e);
        String digits = mant.replace(".", "");
        int k = mant.indexOf('.') != -1 ? mant.length() - mant.indexOf('.') - 1 : 0;
        if (exp >= -4 && exp < 15) {
            int shift = exp - k;
            StringBuilder sb = new StringBuilder();
            if (shift >= 0) {
                sb.append(digits);
                for (int i = 0; i < shift; i++) {
                    sb.append('0');
                }
            } else {
                int point = digits.length() + shift;
                if (point <= 0) {
                    sb.append("0.");
                    for (int i = 0; i < -point; i++) {
                        sb.append('0');
                    }
                    sb.append(digits);
                } else {
                    sb.append(digits, 0, point).append('.').append(digits.substring(point));
                }
            }
            return sb.toString();
        }
        // Scientific: .NET writes "1E+15" / "1E-05" – no ".0" mantissa, two-digit exponent.
        if (mant.endsWith(".0")) {
            mant = mant.substring(0, mant.length() - 2);
        }
        return mant + "E" + (exp >= 0 ? "+" : "-") + String.format("%02d", Math.abs(exp));
    }

    /**
     * Java replacement for C# String.Trim(params char[]):
     * removes any of the given characters from both ends of the string.
     */
    static String trim(String s, char... chars) {
        if (s == null || chars == null || chars.length == 0) {
            return s == null ? null : s.trim();
        }
        java.util.Set<Character> set = new java.util.HashSet<Character>();
        for (char c : chars) {
            set.add(c);
        }
        int start = 0;
        int end = s.length() - 1;
        while (start <= end && set.contains(s.charAt(start))) {
            start++;
        }
        while (end >= start && set.contains(s.charAt(end))) {
            end--;
        }
        return s.substring(start, end + 1);
    }
}
