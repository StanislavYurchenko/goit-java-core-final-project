package ua.goit.game;

import java.util.*;

public class Game {

    private static final String GIVE_UP = "здаюсь";
    private static final Set<Character> IGNORED_LETTERS = Set.of('ь', 'и', 'й');

    private final Map<Character, List<String>> citiesMap;
    private final Set<String> usedCities = new HashSet<>();
    private final Random random = new Random();

    private char expectedLetter;
    private int score;

    public Game(Map<Character, List<String>> citiesMap) {
        this.citiesMap = citiesMap;
    }

    public void start() {
        usedCities.clear();
        expectedLetter = '\0';
        score = 0;
    }

    public MoveResult nextStep(String rawWord) {
        if (rawWord == null) {
            return new MoveResult(Result.NOT_ACCEPTABLE, null, expectedLetter, score);
        }

        String word = rawWord.toLowerCase().strip();
        Result validationResult = validate(word);

        if (validationResult != Result.CONTINUE) {
            return new MoveResult(validationResult, null, expectedLetter, score);
        }

        usedCities.add(word);
        score++;
        updateNextExpectedLetter(word);

        Optional<String> computerChoice = pickComputerCity(expectedLetter);
        if (computerChoice.isEmpty()) {
            return new MoveResult(Result.WIN, null, expectedLetter, score);
        }

        String computerCity = computerChoice.get();
        usedCities.add(computerCity);
        updateNextExpectedLetter(computerCity);

        if (!hasAvailableCities(expectedLetter)) {
            return new MoveResult(Result.LOSE, formatCityName(computerCity), expectedLetter, score);
        }

        return new MoveResult(Result.CONTINUE, formatCityName(computerCity), expectedLetter, score);
    }

    private Optional<String> pickComputerCity(char letter) {
        List<String> available = citiesMap.getOrDefault(letter, Collections.emptyList()).stream()
                .filter(city -> !usedCities.contains(city))
                .toList();

        if (available.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(available.get(random.nextInt(available.size())));
    }

    private boolean hasAvailableCities(char letter) {
        return citiesMap.getOrDefault(letter, Collections.emptyList()).stream()
                .anyMatch(city -> !usedCities.contains(city));
    }

    private void updateNextExpectedLetter(String word) {
        for (int i = word.length() - 1; i >= 0; i--) {
            char ch = word.charAt(i);
            if (!IGNORED_LETTERS.contains(ch)) {
                expectedLetter = ch;
                return;
            }
        }
    }

    private Result validate(String word) {
        if (Objects.equals(word, GIVE_UP)) {
            return Result.LOSE;
        }
        if (word.isEmpty() || (!usedCities.isEmpty() && word.charAt(0) != expectedLetter)) {
            return Result.NOT_ACCEPTABLE;
        }
        if (usedCities.contains(word)) {
            return Result.USED;
        }
        if (!citiesMap.getOrDefault(word.charAt(0), Collections.emptyList()).contains(word)) {
            return Result.NOT_EXIST;
        }
        return Result.CONTINUE;
    }

    private String formatCityName(String city) {
        if (city == null || city.isEmpty()) {
            return city;
        }
        return Character.toUpperCase(city.charAt(0)) + city.substring(1);
    }

    public int getScore() {
        return score;
    }

    public char getExpectedLetter() {
        return expectedLetter;
    }
}