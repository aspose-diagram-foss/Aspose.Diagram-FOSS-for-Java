package org.aspose.diagram;

/**
 * Determines when a connector reroutes.
 */
public final class ConFixedCodeValue {
    // Prevent instantiation
    private ConFixedCodeValue() {
    }

    // Reroute freely.
    public static final int REROUTE_FREELY = 0;
    // Reroute as needed.
    public static final int REROUTE_NEEDED = 1;
    // Never reroute.
    public static final int NEVER_REROUTE = 2;
    // Reroute on crossover.
    public static final int REROUTE_ON_CROSSOVER = 3;
    // Reserved for internal use only.
    public static final int RESERVED1 = 4;
    // Reserved for internal use only.
    public static final int RESERVED2 = 5;
    // Reserved for internal use only.
    public static final int RESERVED3 = 6;
    // Undefined.
    public static final int UNDEFINED = ShareConst.IntDefault;
}
