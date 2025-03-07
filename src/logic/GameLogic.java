package logic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import application.GameApp;
import component.base.BaseBullet;
import component.base.BaseComponent;
import component.base.BasePowerup;
import component.base.Breakable;
import component.base.Effect;
import component.base.Enemy;
import component.base.GiveScoreable;
import component.opponent.Boss;
import component.opponent.EnemyBullet;
import component.opponent.Meteor;
import component.player.Bullet;
import component.player.GrantLaser;
import component.player.InstantHeal;
import component.player.Laser;
import component.player.PlayerShip;
import component.player.RapidFire;
import enumerate.EventSpawn;
import enumerate.HoldingMoveSet;
import enumerate.SpawnPos;
import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class GameLogic {

	private static int score = 0;
	private static int level = 1;
	private static List<PlayerShip> players = new ArrayList<>();
	private static List<BaseBullet> playerBullets = new ArrayList<>();
	private static List<Enemy> enemies = new ArrayList<>();
	private static List<BasePowerup> powerups = new ArrayList<BasePowerup>();
	private static List<Effect> effects = new ArrayList<>();
	private static Boss boss;

	private static boolean gameOver = false;

	public static void init() {
		GameLogic.setScore(0);
		GameLogic.level = 1;
		GameLogic.players.clear();
		GameLogic.playerBullets.clear();
		GameLogic.enemies.clear();
		GameLogic.powerups.clear();
		GameLogic.effects.clear();
		GameLogic.setGameOver(false);
		GameLogic.isSpawning = false;
		GameLogic.canPowerupSpawn = true;

		players.add(new PlayerShip(GameApp.getWIDTH() / 2 - 50 * GameApp.getXRatio(),
				GameApp.getHEIGHT() - 100 * GameApp.getYRatio(), 0));
		players.add(null);
	}

	public static void addLaser(Laser laser) {
		playerBullets.add(laser);
	}

	public static void addBullet(Bullet bullet) {
		playerBullets.add(bullet);
	}

	public static void addBasePowerup(BasePowerup buff) {
		powerups.add(buff);
	}

	// for testing
	public static void addEnemy(Enemy enemy) {
		enemies.add(enemy);
	}

	public static void addEffects(Effect effect) {
		effects.add(effect);
	}

	public static List<Effect> getEffects() {
		return effects;
	}

	public static List<BaseBullet> getPlayerBullets() {
		return playerBullets;
	}

	public static void setPlayerBullets(List<BaseBullet> playerBullets) {
		GameLogic.playerBullets = playerBullets;
	}

	public static List<Enemy> getEnemies() {
		return enemies;
	}

	public static boolean canPowerupSpawn;

	public static void spawnPowerup() {
		if (canPowerupSpawn) {
			canPowerupSpawn = false;
			// Only allow spawning after a delay of 3 seconds
			Timer timer = new Timer();
			timer.schedule(new TimerTask() {
				@Override
				public void run() {
					// Randomly spawn a power-up
					switch (GameUtil.getRandomBuff()) {
					case INSTANT_HEALTH:
						GameLogic.addBasePowerup(new InstantHeal(50 + GameUtil.RANDOM.nextInt(1500), 0, 10));
						break;
					case RAPID_FIRE:
						GameLogic.addBasePowerup(new RapidFire(50 + GameUtil.RANDOM.nextInt(1500), 0));
						break;
					case LASER:
						GameLogic.addBasePowerup(new GrantLaser(50 + GameUtil.RANDOM.nextInt(1500), 0));
						break;
					default:
						break;
					}

					// Re-enable power-up spawn after a delay (4 seconds)
					PauseTransition pause = new PauseTransition(Duration.seconds(4));
					pause.setOnFinished(event -> canPowerupSpawn = true);
					pause.play();

					timer.cancel(); // Stop the timer after execution
				}
			}, 3000); // Initial delay of 3 seconds before spawning the power-up
		}
	}

	// Rain : enemies.addAll(Spawner.spawnRainMeteor());
	// Square : addAllEnemyByLine(Spawner.spawnTriangle(randomSpawnPos,
	// randomDuration, randomHolding));
	// Triangle : addAllEnemyByLine(Spawner.spawnSquare(randomDelay, randomSpawnPos,
	// randomDuration, randomHolding));

	public static boolean inLevel = false;
	public static boolean isSpawning = false;

	public static void spawnLevel() {

		if (!inLevel && !isSpawning && GameLogic.getLevel() % 5 == 0) {
			inLevel = true;
			isSpawning = true;

			GameApp.bossSpawn.playSingle();

			System.out.println("progress Level");
			System.out.println("=======  BOSS LEVEL " + level + "  =======");
			System.out.println("Boss health : " + GameLogic.getLevel() * 100);
			System.out.println("Score : " + GameLogic.getLevel() * 100);
			System.out.println("==============================");

			boss = new Boss(level * 100, 800, 200, new Image("/Image/Component/Banana.png"));
			enemies.add(boss);
			GameApp.laughingSound.playSingle();
			level++;
			//////////////////////////////////////////////////////////
			Thread delayTime = new Thread(new Runnable() {

				@Override
				public void run() {
					try {
						Thread.sleep(3000);
						isSpawning = false;
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			});
			delayTime.run();
		} else if (!inLevel && !isSpawning) {
			inLevel = true;
			isSpawning = true;

			System.out.println("progress Level");

			// RANDOM EVENT
			EventSpawn event = GameUtil.getRandomEventSpawn();

			///////////////////// level control////////////////////////
			int randomDelay = GameUtil.RANDOM.nextInt(3);
			int randomDuration = GameUtil.RANDOM.nextInt(4) + 2;
			SpawnPos randomSpawnPos = GameUtil.getRandomSpawnPos();
			HoldingMoveSet randomHolding = GameUtil.getRandomHoldingMoveSet();

			System.out.println("=======  LEVEL " + level + "  =======");

			switch (event) {
			case TRIANGLE:
				addAllEnemy(Spawner.spawnTriangle(randomSpawnPos, randomDuration, randomHolding));
				System.out.println("Event : " + event);
				System.out.println("Deley : " + randomDelay);
				System.out.println("Duration : " + randomDuration);
				System.out.println("Spawn from : " + randomSpawnPos);
				System.out.println("Holding set : " + randomHolding);
				System.out.println("number of chicken : " + enemies.size());
				System.out.println("=========================");
				System.out.println("");

				break;
			case SQUARE:
				addAllEnemy(Spawner.spawnSquare(randomDelay, randomSpawnPos, randomDuration, randomHolding));
				System.out.println("Event : " + event);
				System.out.println("Deley : " + randomDelay);
				System.out.println("Duration : " + randomDuration);
				System.out.println("Spawn from : " + randomSpawnPos);
				System.out.println("Holding set : " + randomHolding);
				System.out.println("number of chicken : " + enemies.size());
				System.out.println("=========================");
				System.out.println("");

				break;
			case RAIN:
				enemies.addAll(Spawner.spawnRainMeteor());
				System.out.println("Event : " + event);
				System.out.println("Deley : " + randomDelay);
				System.out.println("Duration : " + randomDuration);
				System.out.println("Spawn from : " + randomSpawnPos);
				System.out.println("Holding set : " + randomHolding);
				System.out.println("number of chicken : " + enemies.size());
				System.out.println("=========================");
				System.out.println("");

				break;

			default:
				System.out.println("Event : " + event);
				System.out.println("number of meteor : " + enemies.size());
				System.out.println("=========================");
				break;
			}
			level++;
			//////////////////////////////////////////////////////////
			Thread delayTime = new Thread(new Runnable() {

				@Override
				public void run() {
					try {
						Thread.sleep(3000);
						isSpawning = false;
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			});
			delayTime.run();
		}

	}

	public static void updateEffects() {
		for (int i = 0; i < effects.size(); i++) {
			Effect effect = effects.get(i);
			effect.update(); // Update each effect
			if (!effect.isPlaying()) {
				effects.remove(i); // Remove the effect if it has finished
				i--; // Adjust index after removal to prevent skipping elements
			}
		}
	}

	public static void addAllEnemy(List<Enemy> toAddEnemies) {
		enemies.addAll(toAddEnemies);
	}

	public static void updatePlayers() {
		for (PlayerShip p : players) {
			if (p == null) {
				continue;
			}
			p.update();
		}
	}

	public static void updateBullets() {
		playerBullets.removeIf(bullet -> {
			if (bullet instanceof Bullet) {
				Bullet b = (Bullet) bullet;
				return !b.update();
			} else if (bullet instanceof Laser) {
				Laser laser = (Laser) bullet;
				return !laser.update(laser.getOwner());
			}
			return true;
		});
	}

	public static void updateEnemies() {
		for (int i = enemies.size() - 1; i >= 0; i--) {
			Enemy enemy = enemies.get(i);
			boolean tmp = !enemy.update();
			if (tmp) {
				if (!(enemy instanceof Meteor) && !(enemy instanceof EnemyBullet)) {
					GameLogic.setScore(GameLogic.getScore() - 1);
				}
				enemies.remove(i);
			}
		}
	}

	public static void updatePowerups() {
		powerups.removeIf(powerup -> {
			return !powerup.update();
		});
	}

	public static void checkBulletCollisions() {
		List<BaseBullet> bulletsToRemove = new ArrayList<>();
		List<Enemy> enemiesToRemove = new ArrayList<>();

		for (BaseBullet bullet : new ArrayList<>(playerBullets)) {
			for (Enemy enemy : new ArrayList<>(enemies)) {
				if (isColliding(bullet, enemy)) {
					if (bullet instanceof Breakable) {
						bulletsToRemove.add(bullet);
						GameLogic.addEffects(new Effect(bullet.getX(), bullet.getY(), 50, 50));
					}
					enemy.takeDamage(bullet.getDamage());

					if (enemy.getHp() <= 0.5) {
						if (enemy instanceof Boss) {
							boss = null;
							GameApp.bossDie.playSingle();
							GameLogic.addEffects(new Effect(bullet.getX(), bullet.getY(), 400, 400));
						} else {
							GameApp.enemyDie.playSingle();
							GameLogic.addEffects(new Effect(enemy.getX(), enemy.getY(), 50, 50));
						}
						enemiesToRemove.add(enemy);
						if (enemy instanceof GiveScoreable) {
							((GiveScoreable) enemy).giveScore();
						}
						GameLogic.setBoss(null);
					}
				}
			}
		}

		playerBullets.removeAll(bulletsToRemove);
		enemies.removeAll(enemiesToRemove);
	}

	public static void checkPlayerCollisions() {
		List<Enemy> enemiesToRemove = new ArrayList<>();
		List<PlayerShip> playersToRemove = new ArrayList<>();

		for (Enemy enemy : new ArrayList<>(enemies)) {
			for (PlayerShip player : new ArrayList<>(players)) {
				if (player == null) {
					continue;
				}
				if (isColliding(player, enemy) && player.isCanTakeDmg()) {
					player.setCanTakeDmg(false);
					GameApp.playerHurtSound.playSingle();
					if (enemy instanceof Breakable) {
						enemy.setHp(-1);
					} else {
						enemy.setHp(enemy.getHp() - 5);
					}

					player.takeDamage(enemy.getImpactDmg());

					if (player.getHp() <= 0.5) {
						GameApp.laughingSound.playSingleByPart();
						playersToRemove.add(player);
					}
				}

				if (enemy.getHp() <= 0) {
					if (enemy instanceof Boss) {
						GameApp.bossDie.playSingle();
						boss = null;
					} else {
						GameApp.enemyDie.playSingle();
					}
					enemiesToRemove.add(enemy);

					if (enemy instanceof GiveScoreable) {
						((GiveScoreable) enemy).giveScore();
					}

				}
			}
		}

		for (PlayerShip player : playersToRemove) {
			players.set(player.getId(), null);
		}

		players.removeAll(playersToRemove);
		enemies.removeAll(enemiesToRemove);
	}

	public static void checkPlayerCollectPowerup() {
		Iterator<BasePowerup> powerupIterator = powerups.iterator();
		while (powerupIterator.hasNext()) {
			BasePowerup powerup = powerupIterator.next();
			Iterator<PlayerShip> playerIterator = players.iterator();
			while (playerIterator.hasNext()) {
				PlayerShip player = playerIterator.next();

				if (isColliding(player, powerup)) {
					powerup.giveBuff(player);
					powerupIterator.remove();
				}
			}

		}
	}

	private static boolean isColliding(BaseComponent a, BaseComponent b) {
		// handle laser
		if (a == null || b == null) {
			return false;
		}
		if (a instanceof Laser) {
			Laser l = (Laser) a;
			double laserWidth = 50;
			double enemyWidth = 50;// assume

			return l.getX() < b.getX() + enemyWidth && l.getX() + laserWidth > b.getX()
					&& b.getY() < l.getOwner().getY();

		}

		double dx = a.getX() - b.getX();
		double dy = a.getY() - b.getY();
		double distance = Math.sqrt(dx * dx + dy * dy);
		double radius = Math.max(a.getRadius(), b.getRadius());
		if (distance <= radius) {
			return true;
		}
		return false;
	}

	public static void updateEndLevel() {

		if (enemies.size() == 0) {
			inLevel = false;
			Timer timer = new Timer();
			timer.schedule(new TimerTask() {
				@Override
				public void run() {

					GameLogic.spawnLevel();

					timer.cancel(); // Stop the timer after execution
				}
			}, 3000); // Delay of 3 seconds

		}
	}

	public static void spawnPlayer(PlayerShip p) {
		for (int i = 0; i < players.size(); i++) {
			if (players.get(i) == null) {
				players.set(i, p);
				return;
			}
		}
	}

	public static int getScore() {
		return score;
	}

	public static void setScore(int score) {
		GameLogic.score = score;
	}

	public static int getLevel() {
		return level;
	}

	public static void setLevel(int level) {
		GameLogic.level = level;
	}

	public static List<BasePowerup> getPowerups() {
		return powerups;
	}

	public static boolean isGameOver() {
		return gameOver;
	}

	public static void setGameOver(boolean gameOver) {
		GameLogic.gameOver = gameOver;
	}

	public static Boss getBoss() {
		if (boss == null) {
			return null;
		}
		return boss;
	}

	public static void setBoss(Boss boss) {
		GameLogic.boss = boss;
	}

	public static List<PlayerShip> getPlayers() {
		return players;
	}

	public static void setPlayers(List<PlayerShip> players) {
		GameLogic.players = players;
	}

}
