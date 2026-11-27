package UI;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.AbstractBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.plaf.basic.BasicTextFieldUI;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public final class UsrIntFactory {

    private static final int RADIUS_BUTTON = 15;
    private static final int RADIUS_PANEL = 20;
    private static final int RADIUS_FIELD = 10;

    public static JButton PrimaryButton(String text) {
        return StyledButton(text, ThemeStyle.SPECIAL_DARK_BLUE, ThemeStyle.SIMPLE_WHITE,
                ThemeStyle.SPECIAL_DARK_BLUE.darker());
    }

    public static JButton SecondaryButton(String text) {
        return StyledButton(text, ThemeStyle.BACK_DARKER_BROWN, ThemeStyle.SIMPLE_WHITE,
                ThemeStyle.BACK_DARKER_BROWN.darker());
    }

    public static JButton OutlineButton(String text) {
        RoundedButton newButton = new RoundedButton(text, ThemeStyle.SIMPLE_WHITE, ThemeStyle.SPECIAL_DARK_BLUE, RADIUS_BUTTON);
        newButton.setFont(ThemeStyle.FONT_BODY);
        newButton.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
        newButton.setPreferredSize(new Dimension(320, 80));
        newButton.setHorizontalAlignment(SwingConstants.CENTER);
        newButton.setVerticalAlignment(SwingConstants.CENTER);
        newButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        return newButton;
    }

    public static void ResetAnswerButton(JButton button) {
        if (button instanceof RoundedButton) {
            ((RoundedButton) button).setColors(ThemeStyle.SIMPLE_WHITE, ThemeStyle.SPECIAL_DARK_BLUE);
        }
        button.setForeground(ThemeStyle.SPECIAL_DARK_BLUE);
    }

    public static void MarkAnswerCorrect(JButton button) {
        if (button instanceof RoundedButton) {
            ((RoundedButton) button).setColors(ThemeStyle.BADGE_YES_BG, ThemeStyle.BADGE_YES_BORDER);
        }
        button.setForeground(ThemeStyle.BADGE_YES_TEXT);
    }

    public static void MarkAnswerIncorrect(JButton button) {
        if (button instanceof RoundedButton) {
            ((RoundedButton) button).setColors(ThemeStyle.BADGE_NO_BG, ThemeStyle.BADGE_NO_BORDER);
        }
        button.setForeground(ThemeStyle.BADGE_NO_TEXT);
    }

    public static void SetHoverEnabled(JButton button, boolean enabled) {
        if (button instanceof RoundedButton) {
            ((RoundedButton) button).setHoverEnabled(enabled);
        }
    }

    private static JButton StyledButton(String text, Color bg, Color fg, Color borderColor) {
        RoundedButton newButton = new RoundedButton(text, bg, borderColor, RADIUS_BUTTON);
        newButton.setFont(ThemeStyle.FONT_BUTTON);
        newButton.setForeground(fg);
        newButton.setPreferredSize(new Dimension(170, 42)); 
        newButton.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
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
        JPanel newPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, RADIUS_PANEL, RADIUS_PANEL);
                g2.dispose();
            }
        };
        newPanel.setOpaque(false);
        newPanel.setBackground(ThemeStyle.VISIT_BG);
        newPanel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(ThemeStyle.TABLE_BORDER, null, 1, RADIUS_PANEL),
                BorderFactory.createEmptyBorder(24, 28, 24, 28)));
        return newPanel;
    }

    public static void StyleScrollPane(JScrollPane scrollPane) {
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(16);
        StyleScrollBar(scrollPane.getVerticalScrollBar());
        StyleScrollBar(scrollPane.getHorizontalScrollBar());
    }

    private static void StyleScrollBar(JScrollBar scrollBar) {
        scrollBar.setOpaque(false);
        scrollBar.setPreferredSize(new Dimension(10, 10));
        scrollBar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        scrollBar.setUI(new BasicScrollBarUI() {
            @Override
            protected JButton createDecreaseButton(int orientation) {
                return CreateZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return CreateZeroButton();
            }

            private JButton CreateZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                button.setMinimumSize(new Dimension(0, 0));
                button.setMaximumSize(new Dimension(0, 0));
                return button;
            }

            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ThemeStyle.TABLE_BORDER);
                g2.fillRoundRect(trackBounds.x + 2, trackBounds.y, trackBounds.width - 4, trackBounds.height, 8, 8);
                g2.dispose();
            }

            @Override
            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                if (thumbBounds.isEmpty() || !scrollbar.isEnabled()) {
                    return;
                }
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color thumbColor = (isDragging || isThumbRollover())
                        ? ThemeStyle.BACK_DARKER_BROWN.darker()
                        : ThemeStyle.BACK_DARKER_BROWN;
                g2.setColor(thumbColor);
                g2.fillRoundRect(thumbBounds.x + 2, thumbBounds.y + 2, thumbBounds.width - 4, thumbBounds.height - 4, 8, 8);
                g2.dispose();
            }
        });
    }

    public static void StyleTextField(JTextField field) {
        field.setOpaque(false);
        field.setFont(ThemeStyle.FONT_BODY);
        field.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        field.setCaretColor(ThemeStyle.SIMPLE_DARK_GRAY);
        field.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(ThemeStyle.TABLE_BORDER, null, 1, RADIUS_FIELD),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        field.setUI(new BasicTextFieldUI() {
            @Override
            public void paintSafely(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(ThemeStyle.SIMPLE_WHITE);
                g2.fillRoundRect(0, 0, field.getWidth() - 1, field.getHeight() - 1, RADIUS_FIELD, RADIUS_FIELD);
                g2.dispose();
                super.paintSafely(g);
            }
        });
    }

    public static void StyleComboBox(JComboBox<?> comboBox) {
        comboBox.setOpaque(false);
        comboBox.setFont(ThemeStyle.FONT_BODY);
        comboBox.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(ThemeStyle.TABLE_BORDER, null, 1, RADIUS_FIELD),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setFont(ThemeStyle.FONT_BODY);
                if (!isSelected) {
                    label.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
                    label.setOpaque(false);
                }
                return label;
            }
        });

        comboBox.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton button = super.createArrowButton();
                button.setBorder(BorderFactory.createEmptyBorder());
                button.setOpaque(false);
                button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                button.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        comboBox.repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        comboBox.repaint();
                    }
                });
                return button;
            }
            
            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (comboBox.getMousePosition() != null) {
                    g2.setColor(ThemeStyle.SIMPLE_WHITE.darker());
                } else {
                    g2.setColor(ThemeStyle.SIMPLE_WHITE);
                }
                g2.fillRoundRect(0, 0, comboBox.getWidth() - 1, comboBox.getHeight() - 1, RADIUS_FIELD, RADIUS_FIELD);
                g2.dispose();
            }
        });
        
        comboBox.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                comboBox.repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                comboBox.repaint();
            }
        });
    }

    public static void StyleSpinner(JSpinner spinner) {
        spinner.setOpaque(false);
        spinner.setFont(ThemeStyle.FONT_BODY);
        spinner.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
        spinner.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(ThemeStyle.TABLE_BORDER, ThemeStyle.SIMPLE_WHITE, 1, RADIUS_FIELD),
                BorderFactory.createEmptyBorder(2, 5, 2, 5)));
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField tf = ((JSpinner.DefaultEditor) editor).getTextField();
            tf.setFont(ThemeStyle.FONT_BODY);
            tf.setForeground(ThemeStyle.SIMPLE_DARK_GRAY);
            tf.setCaretColor(ThemeStyle.SIMPLE_DARK_GRAY);
            tf.setOpaque(false);
            tf.setBackground(new Color(0, 0, 0, 0));
            tf.setBorder(BorderFactory.createEmptyBorder(2, 5, 2, 5));
        }
        for (Component c : spinner.getComponents()) {
            if (c instanceof JButton) {
                JButton btn = (JButton) c;
                btn.setOpaque(false);
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
                btn.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        spinner.repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        spinner.repaint();
                    }
                });
            }
        }
        spinner.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                spinner.repaint();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                spinner.repaint();
            }
        });
    }

    private static class RoundedButton extends JButton {
        private Color bgColor;
        private Color borderColor;
        private final int radius;
        private boolean isHovered;
        private boolean hoverEnabled = true;

        public RoundedButton(String text, Color bgColor, Color borderColor, int radius) {
            super(text);
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            this.radius = radius;
            setOpaque(false);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (hoverEnabled) {
                        isHovered = true;
                        repaint();
                    }
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    if (hoverEnabled) {
                        isHovered = false;
                        repaint();
                    }
                }
            });
        }

        public void setColors(Color bgColor, Color borderColor) {
            this.bgColor = bgColor;
            this.borderColor = borderColor;
            repaint();
        }

        public void setHoverEnabled(boolean hoverEnabled) {
            this.hoverEnabled = hoverEnabled;
            if (!hoverEnabled) {
                this.isHovered = false;
                repaint();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color currentBg = (isHovered && hoverEnabled && bgColor != null) ? bgColor.darker() : bgColor;
            Color currentBorder = (isHovered && hoverEnabled && borderColor != null) ? borderColor.darker() : borderColor;

            if (currentBg != null) {
                g2.setColor(currentBg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            }

            if (currentBorder != null) {
                g2.setColor(currentBorder);
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class RoundedBorder extends AbstractBorder {
        private final Color borderColor;
        private final Color fillColor;
        private final int thickness;
        private final int radius;

        RoundedBorder(Color borderColor, Color fillColor, int thickness, int radius) {
            this.borderColor = borderColor;
            this.fillColor = fillColor;
            this.thickness = thickness;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (fillColor != null) {
                g2.setColor(fillColor);
                g2.fillRoundRect(x, y, width - 1, height - 1, radius, radius);
            }

            if (borderColor != null) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(thickness));
                g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
            }
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(thickness, thickness, thickness, thickness);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.right = insets.top = insets.bottom = thickness;
            return insets;
        }
    }
}