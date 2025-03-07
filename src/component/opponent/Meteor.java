package component.opponent;

import application.GameApp;
import component.base.Enemy;
import component.base.GiveScoreable;
import component.player.PlayerShip;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.GameLogic;
import logic.GameUtil;

public class Meteor extends Enemy implements GiveScoreable {

	private int score;
	private double speedX = 4 * GameApp.getXRatio();
	private double speedY = 4 * GameApp.getYRatio();
	private double drift = Math.random() * 2;
	private Image enemyImage;
	private PlayerShip tagPlayer;

	public Meteor(double x, double y) {
		super(x, y, 50, 90, 5); // Size of meteor
		this.enemyImage = new Image("/Image/Component/Meteor.png");
		this.setHp(5);
		this.tagPlayer = GameUtil.getRandomPlayerShip();
		this.score = 5;
	}

	@Override
	public boolean update() {

		move();

		// Remove meteor if it goes off-screen
		return this.getY() < GameApp.getHEIGHT();
	}

	@Override
	public void move() {
		double playerX = tagPlayer.getX() + 70 / 2;
		double direction = Math.signum(playerX - this.getX()) * 0.5; // Adjust towards player

		this.setX(getX() + drift + direction); // Semi-homing effect
		this.setY(getY() + speedY);

		return;
	}

	@Override
	public void render(GraphicsContext gc) {
		int angle = (int) Math
				.toDegrees(Math.atan2(speedY, Math.signum(tagPlayer.getX() + 70 / 2 - this.getX()) * 0.5));

		gc.save(); // Save the original transformation matrix
		gc.translate(getX(), getY()); // Move coordinate system to bullet position
		gc.rotate(angle - 90); // Rotate the coordinate system

		gc.drawImage(enemyImage, -getPicW() / 2.0, -getPicH() / 2.0, getPicW(), getPicH());

		gc.restore();

	}

	@Override
	public void giveScore() {
		GameLogic.setScore(GameLogic.getScore() + score);
	}

}
