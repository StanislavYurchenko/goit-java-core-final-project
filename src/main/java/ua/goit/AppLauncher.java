package ua.goit;

import ua.goit.game.City;
import ua.goit.game.Game;
import ua.goit.loader.CitiesLoadException;
import ua.goit.loader.CitiesLoader;
import ua.goit.ui.GameFrame;
import ua.goit.ui.UiTheme;
import ua.goit.ui.WelcomeFrame;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public class AppLauncher {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UiTheme.applyLookAndFeel();
            try {
                Map<Character, List<City>> citiesMap = CitiesLoader.load();
                Game game = new Game(citiesMap);
                new WelcomeFrame(() -> new GameFrame(game));
            } catch (CitiesLoadException e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Помилка запуску гри",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}