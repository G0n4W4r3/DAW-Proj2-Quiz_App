package UI;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;

public final class UiFactory {
    private UiFactory() {}

    public static JButton primaryButton(String text) {
        return styledButton(text, Theme.SPECIAL_DARK_BLUE, Theme.SIMPLE_WHITE,
                Theme.SPECIAL_DARK_BLUE.darker());
    }

    public static JButton secondaryButton(String text) {
        return styledButton(text, Theme.BACK_DARKER_BROWN, Theme.SIMPLE_WHITE,
                Theme.BACK_DARKER_BROWN.darker());
    }

    public static JButton outlineButton(String text) {
        JButton b = new JButton(text);
        b.setFont(Theme.FONT_BUTTON);
        b.setForeground(Theme.SPECIAL_DARK_BLUE);
        b.setBackground(Theme.SIMPLE_WHITE);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setFocusPainted(false);
        b.setBorderPainted(true);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(200, 42));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.SPECIAL_DARK_BLUE, 1, true),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        return b;
    }

    private static JButton styledButton(String text, Color bg, Color fg, Color border) {
        JButton b = new JButton(text);
        b.setFont(Theme.FONT_BUTTON);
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

    public static JLabel title(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_TITLE);
        l.setForeground(Theme.SPECIAL_DARK_BLUE);
        return l;
    }

    public static JLabel subtitle(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_SUB);
        l.setForeground(Theme.SIMPLE_DARK_GRAY);
        return l;
    }

    public static JLabel body(String text) {
        JLabel l = new JLabel(text);
        l.setFont(Theme.FONT_BODY);
        l.setForeground(Theme.SIMPLE_DARK_GRAY);
        return l;
    }

    public static JPanel transparentPanel() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        return p;
    }

    public static JPanel cardPanel() {
        JPanel p = new JPanel();
        p.setBackground(Theme.VISIT_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.TABLE_BORDER, 1, true),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)));
        return p;
    }
}