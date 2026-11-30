package ua.goit.loader;

import ua.goit.game.City;
import ua.goit.game.CityNameNormalizer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class CitiesLoader {

    private CitiesLoader() {}

    public static Map<Character, List<City>> load() throws CitiesLoadException {
        return load("cities.txt");
    }

    public static Map<Character, List<City>> load(String filename) throws CitiesLoadException {
        String resourcePath = filename.startsWith("/") ? filename : "/" + filename;

        try (InputStream is = CitiesLoader.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new CitiesLoadException("Файл словника не знайдено: " + filename);
            }

            Map<Character, List<City>> citiesMap = new HashMap<>();
            Set<String> seenNormalized = new HashSet<>();

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String trimmed = line.strip();
                    if (!CityNameNormalizer.isValidCityName(trimmed)) {
                        continue;
                    }

                    City city = new City(trimmed);
                    if (seenNormalized.add(city.normalizedName())) {
                        citiesMap.computeIfAbsent(city.firstLetter(), k -> new ArrayList<>()).add(city);
                    }
                }
            }

            if (citiesMap.isEmpty()) {
                throw new CitiesLoadException("Файл словника порожній або не містить коректних назв міст: " + filename);
            }

            Map<Character, List<City>> unmodifiableMap = new HashMap<>();
            citiesMap.forEach((key, list) -> unmodifiableMap.put(key, List.copyOf(list)));

            return Map.copyOf(unmodifiableMap);

        } catch (IOException e) {
            throw new CitiesLoadException("Помилка читання файлу словника: " + filename, e);
        }
    }
}