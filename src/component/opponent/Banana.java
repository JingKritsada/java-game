package component.opponent;

import application.GameApp;
import component.base.Enemy;
import component.base.GiveScoreable;
import enumerate.EnemyState;
import enumerate.HoldingMoveSet;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.GameLogic;

public class Banana extends Enemy implements GiveScoreable {

	private Image enemyImage;
	private double tagPointX;
	private double tagPointY;
	private double speedX;
	private double speedY;

	private EnemyState state;
	private HoldingMoveSet holding;
	private int score;
	private int duration;

	public Banana(double x, double y, double tagX, double tagY, int duration, HoldingMoveSet holding) {
		super(x, y, 50, 50, 5);
		this.tagPointX = tagX;
		this.tagPointY = tagY;
		this.speedX = 1 * GameApp.getXRatio();
		this.speedY = 1 * GameApp.getYRatio();
		this.enemyImage = new Image("/Image/Component/Banana.png");
		this.state = EnemyState.SPAWN;
		this.setHp(3);
		this.setDuration(duration * 1000);
		this.holding = holding;
		if (holding == HoldingMoveSet.JITTER) {
			this.setDuration(1000);
		}
		this.score = 2;
	}

	@Override
	public void move() {
		switch (this.getState()) {
		case SPAWN:
			moveTo();
			break;
		case HOLD:
			moveSet();
			break;
		case DESPAWN:
			moveSet();
			this.setTagPointY(getTagPointY() + speedY);
			moveDown();
			break;
		}
	}

	public void moveTo() {
		double dx = this.getTagPointX() - this.getX();
		double dy = this.getTagPointY() - this.getY();
		double distance = Math.sqrt(dx * dx + dy * dy);

		if (distance > speedX) { // Move only if not at the target
			this.setX(this.getX() + dx / distance * speedX);
			this.setY(this.getY() + dy / distance * speedY);
		}
	}

	public void moveSet() {

		switch (this.holding) {
		case CIRCLE:
			this.holdCircle();
			break;
		case HALF_CIRCLE:
			this.holdHalfCircle();
			break;
		case SINE_WAVE:
			this.holdSineWave();
			break;
		case JITTER:
			this.holdJitter();
			break;
		case ZIGZAG:
			this.holdZigzag();
			break;
		case WANDER:
			this.holdWander();
			break;

		default:
			this.holdSineWave();
			break;
		}
	}

	public void moveDown() {
		setY(getY() + speedY);
	}

	@Override
	public boolean update() {
		move();
		if (isNear() && state == EnemyState.SPAWN) {
			this.setState(EnemyState.HOLD);
		}
		if (state == EnemyState.HOLD) {
			this.setDuration(getDuration() - 1);
		}
		if (this.getDuration() <= 0) {
			this.setState(EnemyState.DESPAWN);
		}
		return getY() < GameApp.getHEIGHT();
	}

	@Override
	public void render(GraphicsContext gc) {
		gc.drawImage(enemyImage, getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(), getPicH());
	}

	public boolean isNear() {
		if (Math.abs(this.tagPointX - this.getX()) <= 5 && Math.abs(this.tagPointY - this.getY()) <= 5) {
			return true;
		}
		return false;
	}

	///////////////////////

	public void holdCircle() {
		double radius = 20; // Adjust for the size of movement
		double speed = 0.006; // Rotation speed
		double time = System.currentTimeMillis() * speed; // Using time to move

		this.setX(this.getTagPointX() + radius * Math.cos(time));
		this.setY(this.getTagPointY() + radius * Math.sin(time));
	}

	public void holdHalfCircle() {
		double radius = 20; // Adjust for the size of movement
		double speed = 0.006; // Rotation speed
		double time = System.currentTimeMillis() * speed; // Using time to move

		this.setX(this.getTagPointX() + radius * Math.cos(time));
		this.setY(this.getTagPointY() + radius * (0 - Math.abs(Math.sin(time))));
	}

	public void holdSineWave() {
		double amplitude = 40; // Max distance from center
		double speed = 0.005; // Movement speed
		double time = System.currentTimeMillis() * speed;

		this.setX(this.getTagPointX() + amplitude * Math.sin(time));
		this.setY(this.getTagPointY() + Math.abs(amplitude / 2 * Math.sin(time)));
	}

	public void holdJitter() {
		double jitterRange = 10; // How much it can move in each direction randomly
		this.setX(this.getTagPointX() + (Math.random() * jitterRange * 2 - jitterRange));
		this.setY(this.getTagPointY() + (Math.random() * jitterRange * 2 - jitterRange));
	}

	public void holdZigzag() {
		double amplitude = 20; // Zigzag width
		double speed = 0.005; // Movement speed
		double time = System.currentTimeMillis() * speed;

		this.setX(this.getTagPointX() + amplitude * Math.sin(time));
		this.setY(this.getTagPointY() + amplitude * Math.cos(time));
	}

	private double wanderAngle = 0; // Stores current wandering angle

	public void holdWander() {
		double speed = 0.2; // Movement speed
		double radius = 30; // Max wander distance

		wanderAngle += (Math.random() * 0.2 - 0.1); // Small random angle changes
		this.setX(this.getX() + speed * Math.cos(wanderAngle));
		this.setY(this.getY() + speed * Math.sin(wanderAngle));

		// Keep the chicken near tagX, tagY
		if (Math.hypot(this.getX() - this.getTagPointX(), this.getY() - this.getTagPointY()) > radius) {
			wanderAngle += Math.PI; // Reverse direction if too far
		}
	}

	public void holdWander(double speed, double radius) {

		wanderAngle += (Math.random() * 0.2 - 0.1); // Small random angle changes
		this.setX(this.getX() + speed * Math.cos(wanderAngle));
		this.setY(this.getY() + speed * Math.sin(wanderAngle));

		// Keep the chicken near tagX, tagY
		if (Math.hypot(this.getX() - this.getTagPointX(), this.getY() - this.getTagPointY()) > radius) {
			wanderAngle += Math.PI; // Reverse direction if too far
		}
	}

	private long lastJumpTime = 0;
	private double jumpInterval = 500; // Jumps every 500ms

	public void holdJumping() {
		long currentTime = System.currentTimeMillis();

		if (currentTime - lastJumpTime > jumpInterval) {
			double jumpDistance = 5; // How far it jumps
			this.setX(this.getTagPointX() + (Math.random() * jumpDistance * 2 - jumpDistance));
			this.setY(this.getTagPointY() + (Math.random() * jumpDistance * 2 - jumpDistance));
			lastJumpTime = currentTime;
		}
	}

	// getter setter

	public double getTagPointX() {
		return tagPointX;
	}

	public double getTagPointY() {
		return tagPointY;
	}

	public EnemyState getState() {
		return state;
	}

	public int getDuration() {
		return duration;
	}

	public void setTagPointX(double tagPointX) {
		this.tagPointX = tagPointX;
	}

	public void setTagPointY(double tagPointY) {
		this.tagPointY = tagPointY;
	}

	public void setState(EnemyState state) {
		this.state = state;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	@Override
	public void giveScore() {
		GameLogic.setScore(GameLogic.getScore() + score);

	}

}
