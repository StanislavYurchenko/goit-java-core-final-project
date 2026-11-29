package ua.goit.game;

import java.util.*;

public class Game {

    private static final String GIVE_UP = "здаюсь";
    private static final Set<Character> IGNORED_LETTERS = Set.of('ь', 'и', 'й');

    private final Map<Character, List<City>> citiesMap;
    private final Set<String> usedCities = new HashSet<>();
    private final Random random = new Random();

    private char expectedLetter;
    private int playerScore;
    private int computerScore;
    private boolean finished;

    public Game(Map<Character, List<City>> citiesMap) {
        Objects.requireNonNull(citiesMap, "citiesMap must not be null");
        Map<Character, List<City>> defensiveCopy = new HashMap<>();
        citiesMap.forEach((key, value) -> defensiveCopy.put(key, List.copyOf(value)));
        this.citiesMap = Map.copyOf(defensiveCopy);
    }

    public void start() {
        usedCities.clear();
        expectedLetter = '\0';
        playerScore = 0;
        computerScore = 0;
        finished = false;
    }

    public MoveResult nextStep(String rawWord) {
        if (finished) {
            return new MoveResult(Result.GAME_ALREADY_FINISHED, null, expectedLetter, playerScore, computerScore);
        }

        String normalizedWord = CityNameNormalizer.normalize(rawWord);
        Result validationResult = validate(normalizedWord);

        if (validationResult != Result.CONTINUE) {
            if (validationResult == Result.LOSE) {
                finished = true;
            }
            return new MoveResult(validationResult, null, expectedLetter, playerScore, computerScore);
        }

        usedCities.add(normalizedWord);
        playerScore++;
        updateNextExpectedLetter(normalizedWord);

        Optional<City> computerChoice = pickComputerCity(expectedLetter);
        if (computerChoice.isEmpty()) {
            finished = true;
            return new MoveResult(Result.WIN, null, expectedLetter, playerScore, computerScore);
        }

        City computerCity = computerChoice.get();
        usedCities.add(computerCity.normalizedName());
        computerScore++;
        updateNextExpectedLetter(computerCity.normalizedName());

        if (!hasAvailableCities(expectedLetter)) {
            finished = true;
            return new MoveResult(Result.LOSE, computerCity.displayName(), expectedLetter, playerScore, computerScore);
        }

        return new MoveResult(Result.CONTINUE, computerCity.displayName(), expectedLetter, playerScore, computerScore);
    }

    private Optional<City> pickComputerCity(char letter) {
        List<City> available = citiesMap.getOrDefault(letter, Collections.emptyList()).stream()
                .filter(city -> !usedCities.contains(city.normalizedName()))
                .toList();

        if (available.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(available.get(random.nextInt(available.size())));
    }

    private boolean hasAvailableCities(char letter) {
        return citiesMap.getOrDefault(letter, Collections.emptyList()).stream()
                .anyMatch(city -> !usedCities.contains(city.normalizedName()));
    }

    private void updateNextExpectedLetter(String normalizedWord) {
        for (int i = normalizedWord.length() - 1; i >= 0; i--) {
            char ch = normalizedWord.charAt(i);
            if (!IGNORED_LETTERS.contains(ch)) {
                expectedLetter = ch;
                return;
            }
        }
    }

    private Result validate(String normalizedWord) {
        if (Objects.equals(normalizedWord, GIVE_UP)) {
            return Result.LOSE;
        }
        if (normalizedWord.isEmpty() || (!usedCities.isEmpty() && normalizedWord.charAt(0) != expectedLetter)) {
            return Result.NOT_ACCEPTABLE;
        }
        if (usedCities.contains(normalizedWord)) {
            return Result.USED;
        }
        boolean exists = citiesMap.getOrDefault(normalizedWord.charAt(0), Collections.emptyList()).stream()
                .anyMatch(city -> city.normalizedName().equals(normalizedWord));
        if (!exists) {
            return Result.NOT_EXIST;
        }
        return Result.CONTINUE;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public boolean isFinished() {
        return finished;
    }
}