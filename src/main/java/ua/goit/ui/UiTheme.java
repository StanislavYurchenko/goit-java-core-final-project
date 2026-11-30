package ua.goit.ui;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public final class UiTheme {

    public static final Color BG_MAIN = new Color(245, 247, 250);
    public static final Color BG_CARD = Color.WHITE;
    public static final Color PRIMARY = new Color(37, 99, 235);
    public static final Color TEXT_PRIMARY = new Color(30, 41, 59);
    public static final Color TEXT_MUTED = new Color(100, 116, 139);
    public static final Color ERROR_COLOR = new Color(220, 38, 38);

    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 15);
    public static final Font FONT_REGULAR = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font FONT_BOLD = new Font("SansSerif", Font.BOLD, 14);

    private UiTheme() {}

    public static void applyLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
    }

    public static void applyAppIcon(JFrame frame) {
        Image icon = getAppIcon();
        if (icon == null) return;

        frame.setIconImage(icon);

        if (Taskbar.isTaskbarSupported()) {
            Taskbar taskbar = Taskbar.getTaskbar();
            if (taskbar.isSupported(Taskbar.Feature.ICON_IMAGE)) {
                taskbar.setIconImage(icon);
            }
        }
    }

    public static Icon createDialogIcon() {
        Image icon = getAppIcon();
        return icon != null ? new ImageIcon(icon) : UIManager.getIcon("OptionPane.informationIcon");
    }

    public static Image getAppIcon() {
        URL iconUrl = UiTheme.class.getResource("/city.png");
        if (iconUrl == null) return null;

        Image image = new ImageIcon(iconUrl).getImage();
        return image.getWidth(null) > 0 ? image : null;
    }
}
