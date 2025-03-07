package component.opponent;

import java.util.ArrayList;
import java.util.List;

import application.GameApp;
import component.base.Effect;
import component.base.Enemy;
import component.base.GiveScoreable;
import component.player.PlayerShip;
import enumerate.BossMoveSet;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import logic.GameLogic;
import logic.GameUtil;

public class Boss extends Enemy implements GiveScoreable {

	private int attackCooldown = 100; // Delay between attacks
	private int score;

	private double maxHp;
	private int moveTimer = 0;
	private int moveDirection = 1; // 1 for right, -1 for left
	private BossMoveSet moveSet;
	private double speedX;
	private double speedY;

	private Image enemyImage;

	public Boss(int hp, double x, double y, Image enemyImage) {
		// give is for score and health
		super(x, y, 200, 200, 20);
		this.enemyImage = new Image("/Image/Component/Boss.png");
		this.setHp(hp);
		this.maxHp = hp;
		this.moveSet = BossMoveSet.SIDE_TO_SIDE;
		this.speedX = 4 * GameApp.getXRatio();
		this.speedY = 4 * GameApp.getYRatio();
		this.score = 500;
	}

	private void shoot() {
		ArrayList<Image> meteorImage = new ArrayList<>();
		meteorImage.add(new Image("/Image/Component/MeteorBoss.png"));

		// Boss fires a meteor downward
		Enemy bossBullet = new EnemyBullet(this.getX(), this.getY() + 50, 90, 0, 3, 10.0, 100, meteorImage);
		GameLogic.addEnemy(bossBullet);
	}

	private void shootSpread() {
		GameApp.bossRocket.playSingle();
		List<Enemy> bullets = new ArrayList<>();

		ArrayList<Image> rocketImages = new ArrayList<>();
		for (int i = 1; i <= 3; i++) {
			rocketImages.add(new Image("/Image/Bullet/Rocket" + i + ".png"));
		}

		int numBullets = 5; // Number of bullets in the spread
		double baseAngle = Math.toRadians(45); // Start angle
		double angleStep = Math.toRadians(22.5); // Angle between bullets

		for (int i = 0; i < numBullets; i++) {
			double angle = baseAngle + (i * angleStep);
			double speedX = Math.cos(angle) * 4;
			double speedY = Math.sin(angle) * 4;
			bullets.add(
					new EnemyBullet(this.getX() + 40, this.getY() + 80, 50, speedX, speedY, 2.0, 1.0, rocketImages));
		}

		GameLogic.addAllEnemy(bullets);
	}

	@Override
	public boolean update() {
		moveTimer += 2;

		if (moveTimer % 1000 == 0) {
			this.moveSet = GameUtil.getRandomBossMoveSet();
			if (this.getHp() <= maxHp / 2 && (this.moveSet == BossMoveSet.SIDE_TO_SIDE) && !GameLogic.isGameOver()) {
				this.moveSet = BossMoveSet.RANDOM_JUMP;
			}
			if (this.getHp() <= maxHp / 2 && (this.moveSet == BossMoveSet.RANDOM_JUMP) && !GameLogic.isGameOver()) {
				this.moveSet = BossMoveSet.KILL_PLAYER;
			}
			if (this.getHp() > maxHp / 2 && (this.moveSet == BossMoveSet.KILL_PLAYER) && !GameLogic.isGameOver()) {
				this.moveSet = BossMoveSet.WAVE;
			}

			switch (moveSet) {
			case SIDE_TO_SIDE:
				this.setY(100 + GameUtil.RANDOM.nextDouble(300));
				break;
			case CHASE_PLAYER:
				this.setY(100 + GameUtil.RANDOM.nextDouble(300));
				break;
			case WAVE:
				this.setY(100 + GameUtil.RANDOM.nextDouble(300));
				break;

			default:
				break;
			}
		}
		if (GameLogic.isGameOver()) {
			this.moveSet = BossMoveSet.RANDOM_JUMP;
			moveTimer += 2;
		}
		move();

		if (attackCooldown <= 0) {
			shoot();
			attackCooldown = 100; // Reset cooldown
		} else {
			attackCooldown--;
		}

		return this.getHp() > 0;
	}

	@Override
	public void render(GraphicsContext gc) {

		gc.drawImage(this.enemyImage, getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(), getPicH());
	}

	@Override
	public void move() {
		switch (moveSet) {
		case SIDE_TO_SIDE:
			this.setX(this.getX() + moveDirection * speedX);
			if (this.getX() <= 50 || this.getX() >= 1550) {
				moveDirection *= -1;
			}
			break;

		case WAVE:
			this.setX(this.getX() + moveDirection * speedX);
			this.setY(this.getY() + Math.sin(moveTimer * 0.1) * 5);
			if (this.getX() <= 50 || this.getX() >= 1550) {
				moveDirection *= -1;
			}
			break;

		case CHASE_PLAYER:
			PlayerShip player = GameUtil.getRandomPlayerShip();
			if (player == null)
				break;
			if (this.getX() < player.getX()) {
				this.setX(this.getX() + speedX);
			} else {
				this.setX(this.getX() - speedX);
			}
			attackCooldown -= 2;
			break;

		case RANDOM_JUMP:
			if (moveTimer % 120 == 0) {
				GameApp.bossWarpSound.playSingle();
				this.setX(100 + GameUtil.RANDOM.nextInt(1400));
				this.setY(100 + GameUtil.RANDOM.nextInt(300));
				this.shootSpread();
			}
			moveTimer += 2;
			break;
		case KILL_PLAYER:
			if (moveTimer % 60 == 0) {
				PlayerShip tmpPlayer = GameUtil.getRandomPlayerShip();
				this.setX(tmpPlayer.getX() - 300 + GameUtil.RANDOM.nextDouble(600));
				this.setY(tmpPlayer.getY() - 700 + GameUtil.RANDOM.nextDouble(200));
				this.shoot();
				this.shootSpread();
				for(int i=1;i<=20;i++) {
					GameLogic.addEffects(new Effect(GameUtil.RANDOM.nextInt(1400), GameUtil.RANDOM.nextInt(300), 40, 40));
				}
				
			}
			moveTimer += 2;
			break;
		}

	}

	public double getMaxHp() {
		return maxHp;
	}

	@Override
	public void giveScore() {
		GameLogic.setScore(GameLogic.getScore() + score);

	}

}
