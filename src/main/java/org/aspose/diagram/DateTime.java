package org.aspose.diagram;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Date;

/**
 * Compatibility class for System.DateTime.
 * Extends java.util.Date so that all code taking java.util.Date accepts it.
 * The constructor with a long argument follows java.util.Date semantics (epoch millis).
 */
public class DateTime extends Date {

    // .NET ticks (100 ns) per millisecond and ticks from 0001-01-01 to 1970-01-01.
    private static final long TICKS_PER_MILLIS = 10000L;
    private static final long TICKS_AT_EPOCH = 621355968000000000L;

    public static final DateTime MIN_VALUE = minValue();

    public static final DateTime MAX_VALUE = new DateTime(Long.MAX_VALUE);

    public DateTime() {
        super();
    }

    public DateTime(long millis) {
        super(millis);
    }

    public DateTime(Date date) {
        super(date.getTime());
    }

    public DateTime(int year, int month, int day) {
        this(year, month, day, 0, 0, 0);
    }

    public DateTime(int year, int month, int day, int hour, int minute, int second) {
        this(LocalDateTime.of(year, month, day, hour, minute, second)
                .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public static DateTime now() {
        return new DateTime();
    }

    public static DateTime minValue() {
        return new DateTime(Long.MIN_VALUE);
    }

    /**
     * Parses an ISO-8601 date or date-time string (e.g. "2020-05-10T14:30:00Z",
     * "2020-05-10T14:30:00", "2020-05-10"). Replaces LocalDateTime.parse call sites.
     *
     * Note: the method is named parseIso because java.util.Date already declares
     * a static (deprecated) parse(String) returning long, which cannot be hidden
     * by a method with a different return type in a subclass.
     *
     * @param s the string to parse
     * @return the parsed date and time.
     */
    public static DateTime parseIso(String s) {
        if (s == null) {
            throw new IllegalArgumentException("Cannot parse null date");
        }
        try {
            return new DateTime(Instant.parse(s).toEpochMilli());
        } catch (DateTimeParseException e) {
            // try without zone
        }
        try {
            return new DateTime(LocalDateTime.parse(s)
                    .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
        } catch (DateTimeParseException e2) {
            // try date only
        }
        try {
            return new DateTime(LocalDate.parse(s)
                    .atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli());
        } catch (DateTimeParseException e3) {
            throw new IllegalArgumentException("Cannot parse date '" + s + "'", e3);
        }
    }

    /**
     * The number of .NET ticks (100 ns intervals since 0001-01-01).
     *
     * @return the number of .NET ticks (100 ns intervals since 0001-01-01).
     */
    public long ticks() {
        return getTime() * TICKS_PER_MILLIS + TICKS_AT_EPOCH;
    }

    public static DateTime fromTicks(long ticks) {
        return new DateTime((ticks - TICKS_AT_EPOCH) / TICKS_PER_MILLIS);
    }
}
