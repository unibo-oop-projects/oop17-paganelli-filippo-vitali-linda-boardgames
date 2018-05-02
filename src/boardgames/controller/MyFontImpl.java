package boardgames.controller;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;

import boardgames.view.MenuViewImpl;

/**
 * Class that get WildBasic_free font from classpath
 *
 */
public final class MyFontImpl implements MyFont {

    private static final int DIM_FONT = 40;

    @Override
    public Font getFont() throws FontFormatException, IOException {
        final InputStream in = MenuViewImpl.class.getResourceAsStream("/font/WildBasic_free.ttf");
        final Font font = Font.createFont(Font.TRUETYPE_FONT, in);
        return font.deriveFont(Font.PLAIN, DIM_FONT);
    }

}
