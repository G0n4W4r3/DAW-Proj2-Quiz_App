package UI;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

public final class UsrIntFactory {

    public static class RoundedBorder extends AbstractBorder {
        private final Color bgColor;
        private final Color borderColor;
        private final int radius;

        public RoundedBorder(Color bgColor, Color borderColor, int radius) {
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            if (bgColor != null) {
                g2.setColor(bgColor);
                g2.fillRoundRect(x, y, width - 1, height - 1, radius, radius);
            }
            
            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            }
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(2, 2, 2, 2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.top = insets.right = insets.bottom = 2;
            return insets;
        }
    }

    public static void StyleInput(JComponent comp) {
        comp.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(ThemeStyle.SIMPLE_WHITE, ThemeStyle.TABLE_BORDER, 10),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        comp.setBackground(ThemeStyle.SIMPLE_WHITE);
    }

    public static void StyleComboBox(JComboBox<?> box) {
        box.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = super.createArrowButton();
                button.setBackground(ThemeStyle.SIMPLE_WHITE);
                button.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
                return button;
            }
        });
        StyleInput(box);
        box.setOpaque(false);
    }

    public static JButton PrimaryButton(String text) {
        return StyledButton(text, ThemeStyle.SPECIAL_DARK_BLUE, ThemeStyle.SPECIAL_DARK_BLUE.darker());
    }

    public static JButton SecondaryButton(String text) {
        return StyledButton(text, ThemeStyle.BACK_DARKER_BROWN, ThemeStyle.BACK_DARKER_BROWN.darker());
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
            new RoundedBorder(ThemeStyle.SIMPLE_WHITE, ThemeStyle.SPECIAL_DARK_BLUE, 15),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        return newButton;
    }

    private static JButton StyledButton(String text, Color bg, Color borderColor) {
        JButton newButton = new JButton(text);
        newButton.setFont(ThemeStyle.FONT_BUTTON);
        
        // Forzamos el texto a blanco para fondos oscuros
        newButton.setForeground(ThemeStyle.SIMPLE_WHITE);
        
        // El botón debe ser opaco y pintar su área
        newButton.setOpaque(true);
        newButton.setContentAreaFilled(true);
        newButton.setFocusPainted(false);
        
        // El color de fondo real del botón (para que el texto se vea encima)
        newButton.setBackground(bg);
        
        // El borde redondeado
        newButton.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(bg, borderColor, 15),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        
        newButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newButton.setPreferredSize(new Dimension(200, 42));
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
        newPanel.setOpaque(false);
        newPanel.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(ThemeStyle.VISIT_BG, ThemeStyle.TABLE_BORDER, 15),
            BorderFactory.createEmptyBorder(24, 28, 24, 28)
        ));
        return newPanel;
    }
}