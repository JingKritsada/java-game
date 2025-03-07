package component.player;

import application.GameApp;
import component.base.BaseComponent;
import enumerate.PlayerState;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import logic.GameLogic;

public class PlayerShip extends BaseComponent {

	private int id;
	private boolean left, right, up, down;

	private Image shipImage;
	private double hp;
	private boolean canTakeDmg;
	private PlayerState playerState;
	private int rapidFireLevel;
	private boolean canShootLaser;
	private int laser;

	private long lastShotTime;
	private int shootInterval;
	private double speedX;
	private double speedY;

	public PlayerShip(double x, double y, int id) {
		super(x, y, 100, 100);

		this.id = id;
		this.shipImage = new Image("/Image/Ship/MonkeyShipP" + (id + 1) + ".png");
		this.setHp(100);

		this.canTakeDmg = true;
		this.playerState = PlayerState.ONE;
		this.rapidFireLevel = 1;
		this.canShootLaser = true;
		this.laser = 0;

		this.lastShotTime = 0;
		this.shootInterval = 200;
		this.speedX = 5 * GameApp.getXRatio();
		this.speedY = 5 * GameApp.getYRatio();
	}

	public void update() {
		if (left && getX() - speedX >= 0) {
			setX(getX() - speedX);
		}
		if (right && getX() + speedX <= GameApp.getWIDTH()) {
			setX(getX() + speedX);
		}
		if (up && getY() - speedY >= 0) {
			setY(getY() - speedY);
		}
		if (down && getY() + speedY <= GameApp.getHEIGHT()) {
			setY(getY() + speedY);
		}
		long currentTime = System.currentTimeMillis();

		if (currentTime - lastShotTime > shootInterval / rapidFireLevel) {
			shoot();
			lastShotTime = currentTime;
			GameApp.shootingSound.playSingle();
		}
		checkLevelup();
	}

	public void checkLevelup() {
		int currentScore = GameLogic.getScore();
		if (currentScore > 100) {
			setPlayerState(PlayerState.TWO);
		}
		if (currentScore > 500) {
			setPlayerState(PlayerState.THREE);
		}
	}

	public void render(GraphicsContext gc) {

		gc.drawImage(shipImage, getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(), getPicH());
	}

	private void shoot() {
		if (getPlayerState() == PlayerState.ONE) {
			GameLogic.addBullet(new Bullet(getX() - 25 * GameApp.getXRatio(), getY(), 5, 1));
		}
		if (getPlayerState() == PlayerState.TWO) {
			GameLogic.addBullet(new Bullet(getX() - 55 * GameApp.getXRatio(), getY(), 5, 1));
			GameLogic.addBullet(new Bullet(getX() + 5 * GameApp.getXRatio(), getY(), 5, 1));
		}
		if (getPlayerState() == PlayerState.THREE) {
			GameLogic.addBullet(new Bullet(getX() - 55 * GameApp.getXRatio(), getY(), 5, 1));
			GameLogic.addBullet(new Bullet(getX() + 5 * GameApp.getXRatio(), getY(), 5, 1));
			GameLogic.addBullet(new Bullet(getX() - 25 * GameApp.getXRatio(), getY() - 10 * GameApp.getYRatio(), 5, 3));
		}
	}

	public void shootLaser() {
		GameApp.laserSound.play();
		double laserLength = 1200; // Adjust based on effect
		double laserY = getY() - laserLength;
		double laserDamage = 0.25;
		GameLogic.addLaser(new Laser(getX() - 25, laserY, laserDamage, laserLength, this));
	}

	public void handleKeyPress(KeyCode key) {

		if (key.isLetterKey()) {
			detectSpawn(key);
			detectCheat(key);
		}

		// player 1
		if (id == 0) {

			if (key == KeyCode.A) {
				left = true;
			}
			if (key == KeyCode.D) {
				right = true;
			}
			if (key == KeyCode.W) {
				up = true;
			}
			if (key == KeyCode.S) {
				down = true;
			}
			if (key == KeyCode.SPACE && this.laser > 0 && this.canShootLaser == true) {
				this.laser--;
				this.setCanShootLaser(false);
//				System.out.println("laser shoot");
				shootLaser();
			}
		}

		// player 2
		if (id == 1) {

			if (key == KeyCode.LEFT) {
				left = true;
			}
			if (key == KeyCode.DOWN) {
				down = true;
			}
			if (key == KeyCode.RIGHT) {
				right = true;
			}
			if (key == KeyCode.UP) {
				up = true;
			}
			if (key == KeyCode.L && this.laser > 0) {
				this.laser--;
				shootLaser();
			}

		}

	}

	public void handleKeyRelease(KeyCode key) {
		// player 1
		if (id == 0) {

			if (key == KeyCode.A) {
				left = false;
			}
			if (key == KeyCode.D) {
				right = false;
			}
			if (key == KeyCode.W) {
				up = false;
			}
			if (key == KeyCode.S) {
				down = false;
			}
		}

		// player 2
		if (id == 1) {

			if (key == KeyCode.LEFT) {
				left = false;
			}
			if (key == KeyCode.DOWN) {
				down = false;
			}
			if (key == KeyCode.RIGHT) {
				right = false;
			}
			if (key == KeyCode.UP) {
			}
			up = false;
		}
	}

	public void takeDamage(double d) {
		this.setHp(this.getHp() - d);
		Thread waitTime = new Thread(new Runnable() {

			@Override
			public void run() {
				try {
					Thread.sleep(200);

				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				setCanTakeDmg(true);
			}
		});
		waitTime.start();
	}

	public boolean isCanTakeDmg() {
		return canTakeDmg;
	}

	public void setCanTakeDmg(boolean canTakeDmg) {
		this.canTakeDmg = canTakeDmg;
	}

	public PlayerState getPlayerState() {
		return this.playerState;
	}

	public void setPlayerState(PlayerState playerState) {
		this.playerState = playerState;
	}

	public double getHp() {
		return hp;
	}

	public void setHp(double hp) {
		if (hp > 100)
			hp = 100;
		this.hp = hp;
	}

	public int getLaser() {
		return laser;
	}

	public void setLaser(int laser) {
		this.laser = laser;
	}

	public boolean isCanShootLaser() {
		return canShootLaser;
	}

	public void setCanShootLaser(boolean canShootLaser) {
		this.canShootLaser = canShootLaser;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getRapidFireLevel() {
		return rapidFireLevel;
	}

	public void setRapidFireLevel(int rapidFireLevel) {
		this.rapidFireLevel = rapidFireLevel;
	}

	// easter egg
	private StringBuilder typedKeys1 = new StringBuilder();

	public void detectSpawn(KeyCode key) {
		final String CHEAT_CODE = "SPAWN";
		typedKeys1.append(key.getName().toUpperCase()); // Convert to uppercase for consistency

		// Keep only the last 5 characters (length of "SPAWN")
		if (typedKeys1.length() > CHEAT_CODE.length()) {
			typedKeys1.delete(0, typedKeys1.length() - CHEAT_CODE.length());
		}

		// Check if the cheat code is typed
		if (typedKeys1.toString().equals(CHEAT_CODE)) {
			if (GameLogic.getScore() < 100) {
				return;
			}
			if (GameLogic.getPlayers().get(0) == null && null == GameLogic.getPlayers().get(1)) {
				return;
			}
			GameLogic.setScore(GameLogic.getScore() - 100);
			GameApp.playerSpawn.playSingle();
			GameLogic.spawnPlayer(new PlayerShip(GameApp.getWIDTH() / 2,
					GameApp.getHEIGHT() - 100 * GameApp.getYRatio(), (this.getId() + 1) % 2));
			System.out.println("Player " + (this.getId() + 1) % 2 + " spawned!");
			typedKeys1.setLength(0); // Reset after activation
		}
	}

	private StringBuilder typedKeys2 = new StringBuilder();

	public void detectCheat(KeyCode key) {
		final String CHEAT_CODE = "INEEDSOMECOFFEE";
		typedKeys2.append(key.getName().toUpperCase());

		if (typedKeys2.length() > CHEAT_CODE.length()) {
			typedKeys2.delete(0, typedKeys2.length() - CHEAT_CODE.length());
		}

		// Check if the cheat code is typed
		if (typedKeys2.toString().equals(CHEAT_CODE)) {
			for (PlayerShip p : GameLogic.getPlayers()) {
				if (p == null) {
					continue;
				}
				p.setCanTakeDmg(false);
				p.setLaser(999);
			}
			System.out.println("Cheat activated: God on");
			typedKeys2.setLength(0);
		}
	}

	public String toString() {
		return "Player " + (id + 1) + " Ship ";
	}

}
