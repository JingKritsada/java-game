package component.base;

import java.util.ArrayList;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Effect extends BaseComponent {
	private static final int FRAME_DELAY = 5; // Delay between frames
	private int frameCounter = 0;
	private int imageIndex = 0;
	private double x, y; // Position of the effect
	private ArrayList<Image> effectImages;
	private boolean isPlaying = false;

	public Effect(double x, double y, double picW, double picH) {
		super(x, y, picW, picH);
		effectImages = new ArrayList<>();
		// Load explosion images
		for (int i = 1; i <= 7; i++) {
			effectImages.add(new Image("/Image/Effect/Boom" + i + ".png"));
		}
		this.isPlaying = true;
	}

	public boolean update() {
		frameCounter++;
		if (frameCounter >= FRAME_DELAY) {
			frameCounter = 0;
			imageIndex++;
			if (imageIndex >= effectImages.size()) {
				isPlaying = false; // Stop when animation ends
			}
		}
		return isPlaying;
	}

	public void render(GraphicsContext gc) {
		gc.drawImage(effectImages.get(imageIndex), getX() - getPicW(), getY() - getPicH(), getPicW()+30, getPicH()+30);
	}

	public boolean isPlaying() {
		return this.isPlaying;
	}
}
