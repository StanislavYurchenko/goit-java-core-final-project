package ua.goit;

import ua.goit.game.Game;
import ua.goit.loader.CitiesLoader;
import ua.goit.ui.WelcomeFrame;

import javax.swing.*;

public class AppLauncher {
    public static void main(String[] args) {
        Game game = new Game(CitiesLoader.load());
        SwingUtilities.invokeLater(() -> new WelcomeFrame(game));
    }
}
