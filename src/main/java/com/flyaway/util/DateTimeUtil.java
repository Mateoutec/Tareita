package com.flyaway.util;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class DateTimeUtil {
    private DateTimeUtil() {
    }

    public static Instant parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        String value = raw.trim();
        try {
            return Instant.parse(value);
        } catch (DateTimeParseException ignored) {
        }
        try {
            return OffsetDateTime.parse(value).toInstant();
        } catch (DateTimeParseException ignored) {
        }
        try {
            return LocalDateTime.parse(value).toInstant(ZoneOffset.UTC);
        } catch (DateTimeParseException ignored) {
        }
        try {
            return LocalDate.parse(value).atStartOfDay().toInstant(ZoneOffset.UTC);
        } catch (DateTimeParseException ignored) {
        }
        throw new DateTimeParseException("Invalid ISO8601 date", value, 0);
    }

    public static Instant parseQuery(String raw, boolean endOfDayWhenDateOnly) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        String value = raw.trim();
        if (value.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
            LocalDate date = LocalDate.parse(value);
            LocalDateTime ldt = endOfDayWhenDateOnly
                    ? LocalDateTime.of(date, LocalTime.MAX)
                    : date.atStartOfDay();
            return ldt.toInstant(ZoneOffset.UTC);
        }
        return parse(value);
    }

    public static String iso(Instant instant) {
        return DateTimeFormatter.ISO_INSTANT.format(instant);
    }
}
