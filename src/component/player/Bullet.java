package component.player;

import java.util.ArrayList;

import application.GameApp;
import component.base.BaseBullet;
import component.base.Breakable;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Bullet extends BaseBullet implements Breakable {

	private ArrayList<Image> bulletImage;
	private int imageIndex = 0; // Track current animation frame
	private int frameCounter = 0; // Track when to switch frames
	private static final int FRAME_DELAY = 5; // Change image every 5 updates

	private double speedX;
	private double speedY;

	public Bullet(double x, double y, double speed, int damage) {
		super(x, y, 50, 50, damage);
		this.setSpeed(speed);
		bulletImage = new ArrayList<>();
		for (int i = 1; i <= 4; i++) {
			this.bulletImage.add(new Image("/Image/Bullet/MainWeapon" + i + ".png"));
		}
	}

	public boolean update() {
		this.setY(this.getY() - speedY); // Move up
		frameCounter++;
		if (frameCounter >= FRAME_DELAY) {
			frameCounter = 0;
			imageIndex = (imageIndex + 1) % bulletImage.size(); // Loop through images
		}
		return getY() > 0;
	}

	public void render(GraphicsContext gc) {
		gc.drawImage(bulletImage.get(imageIndex), getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(),
				getPicH());
	}

	public void setSpeed(double speed) {
		this.speedX = speed * GameApp.getXRatio();
		this.speedY = speed * GameApp.getYRatio();
	}

}
