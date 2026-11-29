package ua.goit.game;

public record MoveResult(Result status, String computerCity, char expectedLetter, int playerScore, int computerScore) {}