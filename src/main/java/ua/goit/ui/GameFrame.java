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
        frame.setResizable(false);
        UiTheme.applyAppIcon(frame);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(UiTheme.BG_MAIN);
        root.setBorder(new EmptyBorder(16, 18, 16, 18));

        JLabel scoreLabel = new JLabel("Рахунок — Ви: 0  |  Комп'ютер: 0", SwingConstants.CENTER);
        scoreLabel.setFont(UiTheme.FONT_BOLD);
        scoreLabel.setForeground(UiTheme.PRIMARY);

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 14, 10));
        gridPanel.setOpaque(false);

        JTextField textInput = new JTextField(16);
        textInput.setFont(UiTheme.FONT_REGULAR);

        JLabel inputLabel = new JLabel("Введіть назву міста");
        inputLabel.setFont(UiTheme.FONT_BOLD);
        inputLabel.setForeground(UiTheme.TEXT_PRIMARY);
        inputLabel.setPreferredSize(new Dimension(250, 28));

        JButton moveButton = new JButton("Зробити хід");
        moveButton.setFont(UiTheme.FONT_BOLD);
        moveButton.setFocusPainted(false);

        JLabel computerLabel = new JLabel("Комп'ютер: —");
        computerLabel.setFont(UiTheme.FONT_BOLD);
        computerLabel.setForeground(UiTheme.TEXT_MUTED);

        ActionListener makeMoveAction = e -> {
            String word = textInput.getText();
            MoveResult result = game.nextStep(word);
            textInput.setText("");

            scoreLabel.setText(String.format(
                    "Рахунок — Ви: %d  |  Комп'ютер: %d",
                    result.playerScore(),
                    result.computerScore()
            ));

            switch (result.status()) {
                case CONTINUE -> {
                    computerLabel.setText("Комп'ютер: " + result.computerCity());
                    computerLabel.setForeground(UiTheme.TEXT_PRIMARY);
                    inputLabel.setForeground(UiTheme.TEXT_PRIMARY);
                    inputLabel.setText("Наступна літера: «" + Character.toUpperCase(result.expectedLetter()) + "»");
                }
                case NOT_ACCEPTABLE -> {
                    inputLabel.setForeground(UiTheme.ERROR_COLOR);
                    inputLabel.setText(
                            result.expectedLetter() == '\0'
                                    ? "Введіть коректну назву міста!"
                                    : "Потрібна літера «" + Character.toUpperCase(result.expectedLetter()) + "»!"
                    );
                }
                case USED -> {
                    inputLabel.setForeground(UiTheme.ERROR_COLOR);
                    inputLabel.setText("Це місто вже називали!");
                }
                case NOT_EXIST -> {
                    inputLabel.setForeground(UiTheme.ERROR_COLOR);
                    inputLabel.setText("Такого міста немає в словнику!");
                }
                case WIN -> {
                    String winDetails = result.expectedLetter() != '\0'
                            ? String.format("У словнику більше немає міст на літеру «%s»!\n",
                            Character.toUpperCase(result.expectedLetter()))
                            : "";
                    showEndDialog(
                            frame,
                            "Перемога",
                            String.format(
                                    "Вітаємо! Ви перемогли!\n%sФінальний рахунок — Ви: %d | Комп'ютер: %d",
                                    winDetails,
                                    result.playerScore(),
                                    result.computerScore()
                            )
                    );
                    resetGame(game, inputLabel, computerLabel, scoreLabel);
                }
                case LOSE -> {
                    if (result.computerCity() != null) {
                        computerLabel.setText("Комп'ютер: " + result.computerCity());
                        computerLabel.setForeground(UiTheme.TEXT_PRIMARY);
                    }
                    String loseDetails = result.computerCity() != null
                            ? String.format(
                            "Комп'ютер відповів: %s.\nУ словнику більше не залишилося міст на літеру «%s»!\n",
                            result.computerCity(),
                            Character.toUpperCase(result.expectedLetter())
                    )
                            : "";
                    showEndDialog(
                            frame,
                            "Поразка",
                            String.format(
                                    "%sГру завершено.\nФінальний рахунок — Ви: %d | Комп'ютер: %d",
                                    loseDetails,
                                    result.playerScore(),
                                    result.computerScore()
                            )
                    );
                    resetGame(game, inputLabel, computerLabel, scoreLabel);
                }
                case GAME_ALREADY_FINISHED -> resetGame(game, inputLabel, computerLabel, scoreLabel);
            }
            textInput.requestFocusInWindow();
        };

        moveButton.addActionListener(makeMoveAction);
        textInput.addActionListener(makeMoveAction);

        gridPanel.add(textInput);
        gridPanel.add(inputLabel);
        gridPanel.add(moveButton);
        gridPanel.add(computerLabel);

        root.add(scoreLabel, BorderLayout.NORTH);
        root.add(gridPanel, BorderLayout.CENTER);

        frame.setContentPane(root);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void showEndDialog(JFrame parent, String title, String message) {
        JOptionPane.showMessageDialog(
                parent,
                message,
                title,
                JOptionPane.PLAIN_MESSAGE,
                UiTheme.createDialogIcon()
        );
    }

    private void resetGame(Game game, JLabel inputLabel, JLabel computerLabel, JLabel scoreLabel) {
        game.start();
        inputLabel.setForeground(UiTheme.TEXT_PRIMARY);
        inputLabel.setText("Введіть назву міста");
        computerLabel.setForeground(UiTheme.TEXT_MUTED);
        computerLabel.setText("Комп'ютер: —");
        scoreLabel.setText("Рахунок — Ви: 0  |  Комп'ютер: 0");
    }
}