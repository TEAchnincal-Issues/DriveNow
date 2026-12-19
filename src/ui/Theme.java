package ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;

public class Theme {

    public static final Color NAVY = new Color(0x0B1F3A);
    public static final Color SELECTED = new Color(0x1059B8);
    public static final Color BACKGROUND = new Color(0xF4F6FA);
    public static final Color SUBTITLE = new Color(0x6B7A90);
    public static final Color CARD_BORDER = new Color(0xE6EAF2);
    public static final Color MUTED = new Color(0xB8C4D6);
    public static final Color DARK_GRAY = new Color(0x3A4656);
    public static final String FAMILY = pickFamily();

    private static String pickFamily() {
        for (String name : GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()) {
            if ("Segoe UI".equals(name)) {
                return name;
            }
        }
        return Font.SANS_SERIF;
    }
}
