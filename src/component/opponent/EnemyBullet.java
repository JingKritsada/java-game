package component.opponent;

import java.util.ArrayList;

import application.GameApp;
import component.base.Breakable;
import component.base.Enemy;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class EnemyBullet extends Enemy implements Breakable {

	private ArrayList<Image> bulletImage;
	private int imageIndex = 0; // Track current animation frame
	private int frameCounter = 0; // Track when to switch frames
	private static final int FRAME_DELAY = 5; // Change image every 5 updates
	private double speedX;
	private double speedY;

	public EnemyBullet(double x, double y, double height, double speedX, double speedY, double damage, double hp,
			ArrayList<Image> bulletImage) {
		super(x, y, 50, height, damage);
		this.speedX = speedX * GameApp.getYRatio();
		this.speedY = speedY * GameApp.getYRatio();
		this.setHp(hp);
		this.bulletImage = bulletImage;
	}

	@Override
	public boolean update() {
		move();

		frameCounter++;
		if (frameCounter >= FRAME_DELAY) {
			frameCounter = 0;
			imageIndex = (imageIndex + 1) % bulletImage.size(); // Loop through images
		}
		return getY() < GameApp.getHEIGHT();
	}

	@Override
	public void render(GraphicsContext gc) {

		int angle = (int) Math.toDegrees(Math.atan2(speedY, speedX));

		gc.save(); // Save the original transformation matrix
		gc.translate(getX(), getY()); // Move coordinate system to bullet position
		gc.rotate(angle - 90); // Rotate the coordinate system

		gc.drawImage(bulletImage.get(imageIndex), -getPicW() / 2.0, -getPicH() / 2.0, getPicW(), getPicH());

		gc.restore();
	}

	@Override
	public void move() {
		this.setX(this.getX() + speedX);
		this.setY(this.getY() + speedY);
	}

}
