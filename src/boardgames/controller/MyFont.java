package boardgames.controller;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;

/**
 * Class that get font file from classpath.
 *
 */
public interface MyFont {
    
    /**
     * @return new font
     * @throws FontFormatException
     * @throws IOException
     */
    Font getFont() throws FontFormatException, IOException;
}