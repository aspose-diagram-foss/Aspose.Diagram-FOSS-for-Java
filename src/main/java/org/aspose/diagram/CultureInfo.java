package org.aspose.diagram;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Compatibility class for System.Globalization.CultureInfo.
 * Java's Locale has no Windows LCID, so a small mapping table of common
 * cultures backs the culture name &lt;-&gt; LCID conversions used by VsdxUtils.
 */
class CultureInfo {

    /** C# CultureInfo.InvariantCulture equivalent (empty name, LCID 0x7F). */
    public static final CultureInfo InvariantCulture = new CultureInfo("", 0x7F);

    /** Culture name, e.g. "en-US" (empty for the invariant culture). */
    public final String Name;

    /** Windows LCID, e.g. 1033 (0x0409) for en-US. */
    public final int LCID;

    public CultureInfo(String name) {
        if (name == null || name.length() == 0) {
            Name = "";
            LCID = 0x7F;
            return;
        }
        // Throws IllegalArgumentException for malformed tags, like C# throws ArgumentException.
        Locale locale = Locale.forLanguageTag(name);
        // .NET normalizes the name to canonical casing, e.g. "en-us" -> "en-US".
        Name = locale.toLanguageTag();
        Integer lcid = LCID_BY_TAG.get(locale.toLanguageTag().toLowerCase());
        if (lcid != null) {
            LCID = lcid;
            return;
        }
        lcid = LCID_BY_LANGUAGE.get(locale.getLanguage().toLowerCase());
        LCID = lcid != null ? lcid : 0x7F;
    }

    public CultureInfo(int lcid) {
        LCID = lcid;
        String name = TAG_BY_LCID.get(lcid);
        Name = name != null ? name : "";
    }

    private CultureInfo(String name, int lcid) {
        Name = name;
        LCID = lcid;
    }

    private static final Map<String, Integer> LCID_BY_TAG = new HashMap<String, Integer>();
    private static final Map<String, Integer> LCID_BY_LANGUAGE = new HashMap<String, Integer>();
    private static final Map<Integer, String> TAG_BY_LCID = new HashMap<Integer, String>();

    private static void add(String tag, int lcid) {
        // Keys are lowercased for lookup; values keep the canonical .NET casing ("en-US").
        LCID_BY_TAG.put(tag.toLowerCase(), lcid);
        TAG_BY_LCID.put(lcid, tag);
        // Language-only fallback; the last registered tag wins, which is fine for this approximation.
        LCID_BY_LANGUAGE.put(tag.split("-")[0].toLowerCase(), lcid);
    }

    static {
        add("en-US", 0x0409);
        add("en-GB", 0x0809);
        add("zh-CN", 0x0804);
        add("zh-TW", 0x0404);
        add("ja-JP", 0x0411);
        add("ko-KR", 0x0412);
        add("de-DE", 0x0407);
        add("fr-FR", 0x040C);
        add("it-IT", 0x0410);
        add("es-ES", 0x0C0A);
        add("ru-RU", 0x0419);
        add("pt-BR", 0x0416);
        add("pt-PT", 0x0816);
        add("nl-NL", 0x0413);
        add("pl-PL", 0x0415);
        add("tr-TR", 0x041F);
        add("ar-SA", 0x0401);
        add("he-IL", 0x040D);
        add("hi-IN", 0x0439);
        add("sv-SE", 0x041D);
        add("da-DK", 0x0406);
        add("fi-FI", 0x040B);
        add("nb-NO", 0x0414);
        add("cs-CZ", 0x0405);
        add("el-GR", 0x0408);
        add("hu-HU", 0x040E);
        add("uk-UA", 0x0422);
        add("vi-VN", 0x042A);
        add("th-TH", 0x041E);
        add("id-ID", 0x0421);
    }
}
