package ua.goit.loader;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CitiesLoader {
    public static Map<Character, List<String>> load(String filename) {
        Map<Character, List<String>> citiesMap = new HashMap<>();
        String resourcePath = filename.startsWith("/") ? filename : "/" + filename;

        try (InputStream is = CitiesLoader.class.getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new FileNotFoundException("Resource not found: " + filename);
            }
            String city;

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
                while((city = reader.readLine()) != null) {
                    city = city.toLowerCase().trim();

                    if (!city.isEmpty()) {
                        char firstCh = city.charAt(0);
                        if (citiesMap.containsKey(firstCh)) {
                            citiesMap.get(firstCh).add(city);
                        } else {
                            citiesMap.put(firstCh, new ArrayList<>(List.of(city)));
                        }
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return citiesMap;

    }

    public static Map<Character, List<String>> load() {
        return load("cities.txt");
    }

    private CitiesLoader() {}
}
