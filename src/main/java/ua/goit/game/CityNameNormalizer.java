package ua.goit.game;

import java.util.Locale;
import java.util.regex.Pattern;

public final class CityNameNormalizer {
    private static final Pattern VALID_CITY_PATTERN = Pattern.compile("^[\\p{L} '’`ʼ-]+$");

    private CityNameNormalizer() {}

    public static String normalize(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.strip()
                .replace('’', '\'')
                .replace('`', '\'')
                .replace('ʼ', '\'')
                .toLowerCase(Locale.ROOT);
    }

    public static boolean isValidCityName(String raw) {
        if (raw == null) {
            return false;
        }

        String trimmed = raw.strip();
        if (trimmed.isEmpty()) {
            return false;
        }

        return Character.isLetter(trimmed.charAt(0))
                && Character.isLetter(trimmed.charAt(trimmed.length() - 1))
                && VALID_CITY_PATTERN.matcher(trimmed).matches();
    }
}