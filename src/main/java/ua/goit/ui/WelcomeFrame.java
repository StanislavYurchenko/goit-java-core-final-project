package ua.goit.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class WelcomeFrame {

    public WelcomeFrame(Runnable onStart) {
        JFrame frame = new JFrame("Вітаємо — Гра «Міста»");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        UiTheme.applyAppIcon(frame);

        JPanel root = new JPanel(new BorderLayout(12, 14));
        root.setBackground(UiTheme.BG_MAIN);
        root.setBorder(new EmptyBorder(20, 28, 20, 28));

        JLabel label = new JLabel("Вітаємо вас у грі дитинства всіх розумників!", SwingConstants.CENTER);
        label.setFont(UiTheme.FONT_TITLE);
        label.setForeground(UiTheme.TEXT_PRIMARY);

        JButton okBtn = new JButton("ОК");
        okBtn.setFont(UiTheme.FONT_BOLD);
        okBtn.setFocusPainted(false);
        okBtn.setPreferredSize(new Dimension(110, 34));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(okBtn);

        okBtn.addActionListener(e -> {
            frame.dispose();
            onStart.run();
        });

        root.add(label, BorderLayout.CENTER);
        root.add(buttonPanel, BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.getRootPane().setDefaultButton(okBtn);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}