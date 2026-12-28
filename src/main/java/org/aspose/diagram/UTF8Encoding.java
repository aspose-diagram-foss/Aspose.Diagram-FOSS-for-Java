package org.aspose.diagram;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Compatibility class for System.Text.UTF8Encoding.
 * Delegates to the standard UTF-8 charset. The .NET constructor argument
 * (encoderShouldEmitUTF8Identifier) is accepted but has no effect in Java.
 */
class UTF8Encoding extends Charset {
    public UTF8Encoding() {
        this(true);
    }

    public UTF8Encoding(boolean encoderShouldEmitUTF8Identifier) {
        super("UTF-8", new String[0]);
    }

    @Override
    public boolean contains(Charset cs) {
        return cs.name().equals("UTF-8") || cs.name().equals("US-ASCII");
    }

    @Override
    public CharsetDecoder newDecoder() {
        return StandardCharsets.UTF_8.newDecoder();
    }

    @Override
    public CharsetEncoder newEncoder() {
        return StandardCharsets.UTF_8.newEncoder();
    }
}
