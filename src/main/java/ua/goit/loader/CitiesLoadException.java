package ua.goit.loader;

public class CitiesLoadException extends Exception {
    public CitiesLoadException(String message) {
        super(message);
    }

    public CitiesLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}