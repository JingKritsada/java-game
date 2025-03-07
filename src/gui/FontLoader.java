package gui;

import javafx.scene.text.Font;
import java.io.InputStream;

public class FontLoader {
	public static Font ExtraLargeFont;
	public static Font LargeFont;
	public static Font NormalFont;
	public static Font SmallFont;
	public static Font ExtraSmallFont;

	public static void loadCustomFont() {
		try {
			InputStream is = FontLoader.class.getResourceAsStream("/Font/font1.ttf");
			if (is != null) {
				ExtraLargeFont = Font.loadFont(is, 64);
				LargeFont = Font.loadFont(FontLoader.class.getResourceAsStream("/Font/font1.ttf"), 48);
				NormalFont = Font.loadFont(FontLoader.class.getResourceAsStream("/Font/font1.ttf"), 36);
				SmallFont = Font.loadFont(FontLoader.class.getResourceAsStream("/Font/font1.ttf"), 24);
				ExtraSmallFont = Font.loadFont(FontLoader.class.getResourceAsStream("/Font/font1.ttf"), 12);
			} else {
				System.err.println("Font file not found! Using default fonts.");
				loadDefaultFonts();
			}
		} catch (Exception e) {
			System.err.println("Error loading font: " + e.getMessage());
			loadDefaultFonts();
		}
	}

	private static void loadDefaultFonts() {
		ExtraLargeFont = Font.font("Arial", 64);
		LargeFont = Font.font("Arial", 48);
		NormalFont = Font.font("Arial", 36);
		SmallFont = Font.font("Arial", 24);
		ExtraSmallFont = Font.font("Arial", 12);
	}
}
