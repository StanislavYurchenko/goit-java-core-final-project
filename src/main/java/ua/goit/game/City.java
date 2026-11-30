package ua.goit.game;

public record City(String displayName, String normalizedName) {

    public City {
        if (!CityNameNormalizer.isValidCityName(displayName)) {
            throw new IllegalArgumentException("Некоректна назва міста: " + displayName);
        }
        displayName = displayName.strip();
        String expectedNormalized = CityNameNormalizer.normalize(displayName);

        if (normalizedName != null && !normalizedName.equals(expectedNormalized)) {
            throw new IllegalArgumentException(
                    "normalizedName не відповідає displayName: " + normalizedName + " != " + expectedNormalized
            );
        }
        normalizedName = expectedNormalized;
    }

    public City(String displayName) {
        this(displayName, CityNameNormalizer.normalize(displayName));
    }

    public char firstLetter() {
        return normalizedName.charAt(0);
    }
}