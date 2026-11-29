package ua.goit.game;

import java.util.Locale;

public final class CityNameNormalizer {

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
}