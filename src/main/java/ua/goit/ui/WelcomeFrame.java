package ua.goit.ui;

import ua.goit.game.Game;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame {
    public WelcomeFrame(Game game) {
        JFrame frame = new JFrame("Вітаємо");
        frame.setSize(400, 80);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Вітаємо вас у грі дитинства всіх розумників");


        JButton okBtn = new JButton("ОК");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okBtn);

        okBtn.addActionListener(e -> {
            frame.dispose();
            new GameFrame(game);
        });


        frame.add(label, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}