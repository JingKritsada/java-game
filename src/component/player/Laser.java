package component.player;

import java.util.ArrayList;

import application.GameApp;
import component.base.BaseBullet;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Laser extends BaseBullet {

	private ArrayList<Image> laserImage;
	private Image wingMan;
	private int imageIndex = 0; // Track current animation frame
	private int frameCounter = 0; // Track when to switch frame
	private static final int FRAME_DELAY = 5; // Change image every 5 update

	private double length; // Laser length
	private int lifetime; // How long the laser exists (in frames)
	private static final int MAX_LIFETIME = 300; // Laser stays for 60 frames (1 second at 60 FPS)

	private PlayerShip owner;

	public Laser(double x, double y, double damage, double length, PlayerShip owner) {
		super(x, y, 50, length, damage); // Start aligned with player
		this.setDamage(damage);
		this.setLength(length);
		this.lifetime = MAX_LIFETIME; // Initialize lifetime counter

		this.wingMan = new Image("/Image/Ship/MainShip.png");
		laserImage = new ArrayList<>();
		for (int i = 1; i <= 8; i++) {
			this.laserImage.add(new Image("/Image/Bullet/Zapper" + i + ".png"));
		}
		this.owner = owner;
	}

	public boolean update(PlayerShip p) {
		// Keep laser attached to player's X position
		this.setX(p.getX());
		this.setY(p.getY() - length);
		// Animate laser
		frameCounter++;
		if (frameCounter >= FRAME_DELAY) {
			frameCounter = 0;
			imageIndex = (imageIndex + 1) % laserImage.size(); // Loop through animation
		}
		// Reduce lifetime counter
		lifetime--;
		if (lifetime <= 0) {
			GameApp.laserSound.stop();
			Thread delay = new Thread(new Runnable() {

				@Override
				public void run() {
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					p.setCanShootLaser(true);
				}
			});
			delay.start();
		}
		// Remove the laser when its lifetime is over
		return lifetime > 0;
	}

	public void render(GraphicsContext gc) {
		if (lifetime > 0) {
			gc.drawImage(this.wingMan, this.getX() - 35, this.getY() + 1085, 70, 70);
			gc.drawImage(laserImage.get(imageIndex), this.getX() - this.getPicW() / 2.0, this.getY() - 100, getPicW(),
					length);
		}
	}

	public double getLength() {
		return length;
	}

	public void setLength(double length) {
		this.length = length;
	}

	public PlayerShip getOwner() {
		return owner;
	}

	public void setOwner(PlayerShip owner) {
		this.owner = owner;
	}
}
