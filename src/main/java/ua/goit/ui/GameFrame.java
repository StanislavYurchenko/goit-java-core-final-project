package ua.goit.ui;

import ua.goit.game.Game;
import ua.goit.game.MoveResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameFrame {
    public GameFrame(Game game) {

        JFrame frame = new JFrame("Міста");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 100);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel(new GridLayout(2, 2, 12, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JTextField textInput = new JTextField(12);
        JLabel inputLabel = new JLabel("Введіть назву міста");
        JButton moveButton = new JButton("Зробити хід");
        JLabel computerLabel = new JLabel("Комп'ютер: ");

        ActionListener makeMoveAction = e -> {
            String word = textInput.getText();
            MoveResult result = game.nextStep(word);
            textInput.setText("");

            switch (result.status()) {
                case CONTINUE -> {
                    computerLabel.setText("Комп'ютер: " + result.computerCity());
                    inputLabel.setText("Наступна літера: «" + Character.toUpperCase(result.expectedLetter()) + "»");
                }
                case NOT_ACCEPTABLE -> inputLabel.setText(
                        result.expectedLetter() == '\0'
                                ? "Введіть коректну назву міста!"
                                : "Потрібне місто на літеру «" + Character.toUpperCase(result.expectedLetter()) + "»!"
                );
                case USED -> inputLabel.setText("Це місто вже називали!");
                case NOT_EXIST -> inputLabel.setText("Такого міста немає в словнику!");
                case WIN -> {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Вітаємо! Ви перемогли!\nВаш рахунок: " + result.score(),
                            "Перемога",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    resetGame(game, inputLabel, computerLabel);
                }
                case LOSE -> {
                    String details = result.computerCity() != null
                            ? "Комп'ютер відповів: " + result.computerCity() + "\n"
                            : "";
                    JOptionPane.showMessageDialog(
                            frame,
                            details + "Гру завершено. Ваш рахунок: " + result.score(),
                            "Поразка",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    resetGame(game, inputLabel, computerLabel);
                }
            }
            textInput.requestFocusInWindow();
        };

        moveButton.addActionListener(makeMoveAction);
        textInput.addActionListener(makeMoveAction);

        panel.add(textInput);
        panel.add(inputLabel);
        panel.add(moveButton);
        panel.add(computerLabel);

        frame.add(panel);
        frame.setVisible(true);
    }

    private void resetGame(Game game, JLabel inputLabel, JLabel computerLabel) {
        game.start();
        inputLabel.setText("Введіть назву міста");
        computerLabel.setText("Комп'ютер: ");
    }
}
