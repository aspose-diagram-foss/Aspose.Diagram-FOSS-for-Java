package org.aspose.diagram;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Compatibility class for System.Text.Encoding.
 * Extends Charset so instances can be passed wherever a Charset is expected.
 */
class Encoding extends Charset {

    public static final Encoding UTF8 =
            new Encoding("UTF-8", StandardCharsets.UTF_8, new byte[]{(byte) 0xEF, (byte) 0xBB, (byte) 0xBF}, 65001);
    public static final Encoding UNICODE =
            new Encoding("UTF-16LE", StandardCharsets.UTF_16LE, new byte[]{(byte) 0xFF, (byte) 0xFE}, 1200);
    public static final Encoding BIG_ENDIAN_UNICODE =
            new Encoding("UTF-16BE", StandardCharsets.UTF_16BE, new byte[]{(byte) 0xFE, (byte) 0xFF}, 1201);
    public static final Encoding ASCII =
            new Encoding("US-ASCII", StandardCharsets.US_ASCII, new byte[0], 20127);
    public static final Encoding UTF7 =
            new Encoding("UTF-7", StandardCharsets.UTF_8, new byte[0], 65000);
    public static final Encoding UTF32 =
            new Encoding("UTF-32BE", Charset.forName("UTF-32"), new byte[0], 12001);

    private final Charset charset;
    private final byte[] preamble;
    private final int codePage;

    private Encoding(String name, Charset charset, byte[] preamble, int codePage) {
        super(name, new String[0]);
        this.charset = charset;
        this.preamble = preamble;
        this.codePage = codePage;
    }

    // PascalCase aliases for code that kept the C# property names.
    public static final Encoding Unicode = UNICODE;
    public static final Encoding Utf8 = UTF8;
    public static final Encoding Ascii = ASCII;
    public static final Encoding BigEndianUnicode = BIG_ENDIAN_UNICODE;

    /** Maps the lowercase .NET Encoding.Unicode property. */
    public static Encoding unicode() {
        return UNICODE;
    }

    public static Encoding getEncoding(int codePage) {
        switch (codePage) {
            case 1200: return UNICODE;
            case 1201: return BIG_ENDIAN_UNICODE;
            case 12001: return UTF32;
            case 20127: return ASCII;
            case 65000:
            case 65001:
            default: return UTF8;
        }
    }

    public static Encoding getEncoding(String name) {
        if (name == null) {
            return UTF8;
        }
        String n = name.toLowerCase();
        if (n.contains("utf-32") || n.contains("utf32")) return UTF32;
        if (n.contains("utf-16be") || n.contains("bigendianunicode")) return BIG_ENDIAN_UNICODE;
        if (n.contains("utf-16") || n.contains("unicode")) return UNICODE;
        if (n.contains("ascii") || n.contains("us-ascii")) return ASCII;
        return UTF8;
    }

    public int getCodePage() {
        return codePage;
    }

    public byte[] getPreamble() {
        return preamble;
    }

    public Charset getCharset() {
        return charset;
    }

    public String getString(byte[] data) {
        return new String(data, charset);
    }

    public byte[] getBytes(String s) {
        return s.getBytes(charset);
    }

    @Override
    public boolean contains(Charset cs) {
        return charset.contains(cs);
    }

    @Override
    public CharsetDecoder newDecoder() {
        return charset.newDecoder();
    }

    @Override
    public CharsetEncoder newEncoder() {
        return charset.newEncoder();
    }
}
