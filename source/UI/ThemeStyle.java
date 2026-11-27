package UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

public final class ThemeStyle {

    public static final Color SPECIAL_DARK_BLUE = Color.decode("#447f87");
    public static final Color BACK_DARKER_BROWN = Color.decode("#b5915b");
    public static final Color BACK_BRIGHTER_BROWN = Color.decode("#d9b072");
    public static final Color SIMPLE_WHITE = Color.decode("#ffffff");
    public static final Color SIMPLE_DARK_GRAY = Color.decode("#434343");

    public static final Color BADGE_YES_BG = Color.decode("#D5EDE0");
    public static final Color BADGE_YES_TEXT = Color.decode("#448762");
    public static final Color BADGE_YES_BORDER = Color.decode("#5BB583");
    public static final Color BADGE_NO_BG = Color.decode("#EDD5E1");
    public static final Color BADGE_NO_TEXT = Color.decode("#874466");
    public static final Color BADGE_NO_BORDER = Color.decode("#DE6FA6");

    public static final Color TABLE_BORDER = Color.decode("#eeeeee");
    public static final Color VISIT_BG = Color.decode("#fdfaf6");
    public static final Color VISIT_ID_TEXT = Color.decode("#888888");

    private static final Font ABEL_BASE = LoadFont("/assets/font-Abel.ttf");
    private static final Font IOSEVKA_BASE = LoadFont("/assets/font-Iosevka_Charon_Mono.ttf");
    private static final Font INDIE_FLOWER_BASE = LoadFont("/assets/font-Indie_Flower.ttf");
    private static final Font PATRICK_HAND_BASE = LoadFont("/assets/font-Patrick_Hand.ttf");

    public static final Font FONT_TITLE = PATRICK_HAND_BASE.deriveFont(Font.BOLD, 28f);
    public static final Font FONT_SUB = INDIE_FLOWER_BASE.deriveFont(Font.PLAIN, 24f);
    public static final Font FONT_BODY = IOSEVKA_BASE.deriveFont(Font.PLAIN, 14f);
    public static final Font FONT_BUTTON = ABEL_BASE.deriveFont(Font.BOLD, 15f);

    private static Font LoadFont(String path) {
        try (InputStream is = ThemeStyle.class.getResourceAsStream(path)) {
            if (is == null) {
                System.err.println("[Theme] Font not found in classpath: " + path);
                return new Font("SansSerif", Font.PLAIN, 12);
            }
            Font newFont = Font.createFont(Font.TRUETYPE_FONT, is);
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(newFont);
            return newFont;
        } catch (Exception exception) {
            System.err.println("[Theme] Error loading font " + path + ": " + exception.getMessage());
            return new Font("SansSerif", Font.PLAIN, 12);
        }
    }
}