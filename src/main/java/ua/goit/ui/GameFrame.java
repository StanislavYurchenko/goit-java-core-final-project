package ua.goit.ui;

import ua.goit.game.Game;
import ua.goit.game.MoveResult;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameFrame {

    private final Game game;
    private final JFrame frame = new JFrame("Міста");
    private final JLabel scoreLabel = new JLabel("Рахунок — Ви: 0  |  Комп'ютер: 0", SwingConstants.CENTER);
    private final JTextField textInput = new JTextField(16);
    private final JLabel inputLabel = new JLabel("Введіть назву міста");
    private final JButton moveButton = new JButton("Зробити хід");
    private final JLabel computerLabel = new JLabel("Комп'ютер: —");

    public GameFrame(Game game) {
        this.game = game;
        configureFrame();
        configureComponents();
        configureLayout();
        bindEvents();
        showFrame();
    }

    private void configureFrame() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        UiTheme.applyAppIcon(frame);
    }

    private void configureComponents() {
        scoreLabel.setFont(UiTheme.FONT_BOLD);
        scoreLabel.setForeground(UiTheme.PRIMARY);

        textInput.setFont(UiTheme.FONT_REGULAR);

        inputLabel.setFont(UiTheme.FONT_BOLD);
        inputLabel.setForeground(UiTheme.TEXT_PRIMARY);
        inputLabel.setPreferredSize(new Dimension(250, 28));

        moveButton.setFont(UiTheme.FONT_BOLD);
        moveButton.setFocusPainted(false);

        computerLabel.setFont(UiTheme.FONT_BOLD);
        computerLabel.setForeground(UiTheme.TEXT_MUTED);
    }

    private void configureLayout() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(UiTheme.BG_MAIN);
        root.setBorder(new EmptyBorder(16, 18, 16, 18));

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 14, 10));
        gridPanel.setOpaque(false);
        gridPanel.add(textInput);
        gridPanel.add(inputLabel);
        gridPanel.add(moveButton);
        gridPanel.add(computerLabel);

        root.add(scoreLabel, BorderLayout.NORTH);
        root.add(gridPanel, BorderLayout.CENTER);

        frame.setContentPane(root);
    }

    private void bindEvents() {
        ActionListener makeMoveAction = e -> handleMove();
        moveButton.addActionListener(makeMoveAction);
        textInput.addActionListener(makeMoveAction);
    }

    private void showFrame() {
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleMove() {
        String word = textInput.getText();
        MoveResult result = game.nextStep(word);
        textInput.setText("");

        updateScoreLabel(result);
        handleGameResult(result);
        textInput.requestFocusInWindow();
    }

    private void handleGameResult(MoveResult result) {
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
            case WIN -> handleWin(result);
            case LOSE -> handleLose(result);
            case GAME_ALREADY_FINISHED -> resetGame();
        }
    }

    private void handleWin(MoveResult result) {
        String winDetails = result.expectedLetter() != '\0'
                ? String.format("У словнику більше немає міст на літеру «%s»!\n",
                Character.toUpperCase(result.expectedLetter()))
                : "";
        showEndDialog(
                "Перемога",
                String.format(
                        "Вітаємо! Ви перемогли!\n%sФінальний рахунок — Ви: %d | Комп'ютер: %d",
                        winDetails,
                        result.playerScore(),
                        result.computerScore()
                )
        );
        resetGame();
    }

    private void handleLose(MoveResult result) {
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
                "Поразка",
                String.format(
                        "%sГру завершено.\nФінальний рахунок — Ви: %d | Комп'ютер: %d",
                        loseDetails,
                        result.playerScore(),
                        result.computerScore()
                )
        );
        resetGame();
    }

    private void updateScoreLabel(MoveResult result) {
        scoreLabel.setText(String.format(
                "Рахунок — Ви: %d  |  Комп'ютер: %d",
                result.playerScore(),
                result.computerScore()
        ));
    }

    private void showEndDialog(String title, String message) {
        JOptionPane.showMessageDialog(
                frame,
                message,
                title,
                JOptionPane.PLAIN_MESSAGE,
                UiTheme.createDialogIcon()
        );
    }

    private void resetGame() {
        game.start();
        inputLabel.setForeground(UiTheme.TEXT_PRIMARY);
        inputLabel.setText("Введіть назву міста");
        computerLabel.setForeground(UiTheme.TEXT_MUTED);
        computerLabel.setText("Комп'ютер: —");
        scoreLabel.setText("Рахунок — Ви: 0  |  Комп'ютер: 0");
    }
}