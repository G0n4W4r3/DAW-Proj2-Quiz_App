package UI;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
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
        JButton b = new JButton(text);
        b.setFont(ThemeStyle.FONT_BUTTON);
        b.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
        b.setBackground(ThemeStyle.SIMPLE_WHITE);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setFocusPainted(false);
        b.setBorderPainted(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(200, 42));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.SPECIAL_DARK_BLUE, 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        return b;
    }

    private static JButton StyledButton(String text, Color bg, Color fg, Color border) {
        JButton b = new JButton(text);
        b.setFont(ThemeStyle.FONT_BUTTON);
        b.setForeground(fg);
        b.setBackground(bg);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setFocusPainted(false);
        b.setBorderPainted(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(200, 42));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(border, 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        return b;
    }

    public static JLabel Title(String text) {
        JLabel l = new JLabel(text);
        l.setFont(ThemeStyle.FONT_TITLE);
        l.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
        return l;
    }

    public static JLabel Subtitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(ThemeStyle.FONT_SUB);
        l.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        return l;
    }

    public static JLabel Body(String text) {
        JLabel l = new JLabel(text);
        l.setFont(ThemeStyle.FONT_BODY);
        l.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        return l;
    }

    public static JPanel TransparentPanel() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        return p;
    }

    public static JPanel CardPanel() {
        JPanel p = new JPanel();
        p.setBackground(ThemeStyle.VISIT_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeStyle.TABLE_BORDER, 1, true),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)));
        return p;
    }
}