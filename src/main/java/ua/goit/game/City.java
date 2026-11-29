package ua.goit.game;

public record City(String displayName, String normalizedName) {
    public City(String displayName) {
        this(displayName.strip(), CityNameNormalizer.normalize(displayName));
    }

    public char firstLetter() {
        return normalizedName.charAt(0);
    }
}