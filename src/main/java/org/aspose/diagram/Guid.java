package org.aspose.diagram;

import java.util.UUID;

/**
 * Compatibility class for System.Guid. Wraps java.util.UUID.
 * toString() returns the uppercase .NET "D" format.
 */
public class Guid implements Comparable<Guid> {

    public static final Guid EMPTY = new Guid(0L, 0L);
    /** PascalCase alias of EMPTY. */
    public static final Guid Empty = EMPTY;

    private final UUID uuid;

    public Guid() {
        this(0L, 0L);
    }

    private Guid(long mostSigBits, long leastSigBits) {
        this.uuid = new UUID(mostSigBits, leastSigBits);
    }

    public Guid(String value) {
        // .NET accepts the braced "{...}" format; java.util.UUID does not.
        String v = value.trim();
        if (v.startsWith("{") && v.endsWith("}")) {
            v = v.substring(1, v.length() - 1);
        }
        this.uuid = UUID.fromString(v);
    }

    public Guid(UUID value) {
        this.uuid = value;
    }

    /**
     * Creates a Guid from 16 bytes in the .NET Guid byte order
     * (first 4 bytes little-endian int, next 2+2 little-endian shorts, rest verbatim).
     *
     * @param b the 16 bytes in .NET Guid byte order
     */
    public Guid(byte[] b) {
        if (b == null || b.length != 16) {
            throw new IllegalArgumentException("Guid requires exactly 16 bytes");
        }
        int a = (b[3] & 0xFF) << 24 | (b[2] & 0xFF) << 16 | (b[1] & 0xFF) << 8 | (b[0] & 0xFF);
        int c = (b[5] & 0xFF) << 8 | (b[4] & 0xFF);
        int d = (b[7] & 0xFF) << 8 | (b[6] & 0xFF);
        long msb = ((long) a << 32) | ((long) c << 16) | d;
        long lsb = 0;
        for (int i = 8; i < 16; i++) {
            lsb = (lsb << 8) | (b[i] & 0xFF);
        }
        this.uuid = new UUID(msb, lsb);
    }

    public static Guid parse(String s) {
        return new Guid(s);
    }

    public static Guid newGuid() {
        return new Guid(UUID.randomUUID());
    }

    /**
     * The underlying UUID value.
     *
     * @return the underlying UUID value.
     */
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Returns 16 bytes in the .NET Guid byte order.
     *
     * @return the 16 bytes in the .NET Guid byte order.
     */
    public byte[] toByteArray() {
        long msb = uuid.getMostSignificantBits();
        long lsb = uuid.getLeastSignificantBits();
        int a = (int) (msb >>> 32);
        int c = (int) ((msb >>> 16) & 0xFFFF);
        int d = (int) (msb & 0xFFFF);
        return new byte[] {
            (byte) a, (byte) (a >>> 8), (byte) (a >>> 16), (byte) (a >>> 24),
            (byte) c, (byte) (c >>> 8),
            (byte) d, (byte) (d >>> 8),
            (byte) (lsb >>> 56), (byte) (lsb >>> 48), (byte) (lsb >>> 40), (byte) (lsb >>> 32),
            (byte) (lsb >>> 24), (byte) (lsb >>> 16), (byte) (lsb >>> 8), (byte) lsb
        };
    }

    @Override
    public String toString() {
        return uuid.toString().toUpperCase();
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Guid && ((Guid) obj).uuid.equals(uuid);
    }

    @Override
    public int hashCode() {
        return uuid.hashCode();
    }

    @Override
    public int compareTo(Guid o) {
        int c = Long.compare(uuid.getMostSignificantBits(), o.uuid.getMostSignificantBits());
        return c != 0 ? c : Long.compare(uuid.getLeastSignificantBits(), o.uuid.getLeastSignificantBits());
    }
}
