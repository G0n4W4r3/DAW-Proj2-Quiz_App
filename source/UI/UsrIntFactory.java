package UI;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;

public final class UsrIntFactory {
    public static JButton PrimaryButton(String text) {
        return StyledButton(text, ThemeStyle.SPECIAL_DARK_BLUE, ThemeStyle.SIMPLE_WHITE,
                ThemeStyle.SPECIAL_DARK_BLUE.darker());
    }

    public static JButton SecondaryButton(String text) {
        return StyledButton(text, ThemeStyle.BACK_DARKER_BROWN, ThemeStyle.SIMPLE_WHITE,
                ThemeStyle.BACK_DARKER_BROWN.darker());
    }

    public static JButton OutlineButton(String text) {
        JButton newButton = new JButton(text);
        newButton.setFont(ThemeStyle.FONT_BUTTON);
        newButton.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
        newButton.setBackground(ThemeStyle.SIMPLE_WHITE);
        newButton.setOpaque(true);
        newButton.setContentAreaFilled(true);
        newButton.setFocusPainted(false);
        newButton.setBorderPainted(true);
        newButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newButton.setPreferredSize(new Dimension(320, 80));
        newButton.setHorizontalAlignment(SwingConstants.CENTER);
        newButton.setVerticalAlignment(SwingConstants.CENTER);
        newButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.SPECIAL_DARK_BLUE, 1, true),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        return newButton;
    }

    private static JButton StyledButton(String text, Color bg, Color fg, Color border) {
        JButton newButton = new JButton(text);
        newButton.setFont(ThemeStyle.FONT_BUTTON);
        newButton.setForeground(fg);
        newButton.setBackground(bg);
        newButton.setOpaque(true);
        newButton.setContentAreaFilled(true);
        newButton.setFocusPainted(false);
        newButton.setBorderPainted(true);
        newButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newButton.setPreferredSize(new Dimension(200, 42));
        newButton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        return newButton;
    }

    public static JLabel Title(String text) {
        JLabel newLabel = new JLabel(text);
        newLabel.setFont(ThemeStyle.FONT_TITLE);
        newLabel.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
        return newLabel;
    }

    public static JLabel Subtitle(String text) {
        JLabel newLabel = new JLabel(text);
        newLabel.setFont(ThemeStyle.FONT_SUB);
        newLabel.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        return newLabel;
    }

    public static JLabel Body(String text) {
        JLabel newLabel = new JLabel(text);
        newLabel.setFont(ThemeStyle.FONT_BODY);
        newLabel.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        return newLabel;
    }

    public static JPanel TransparentPanel() {
        JPanel newPanel = new JPanel();
        newPanel.setOpaque(false);
        return newPanel;
    }

    public static JPanel CardPanel() {
        JPanel newPanel = new JPanel();
        newPanel.setBackground(ThemeStyle.VISIT_BG);
        newPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.TABLE_BORDER, 1, true),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)));
        return newPanel;
    }
}