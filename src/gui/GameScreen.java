package gui;

import java.util.ArrayList;
import java.util.List;
import application.GameApp;
import component.base.BaseBullet;
import component.base.BasePowerup;
import component.base.Effect;
import component.base.Enemy;
import component.opponent.Boss;
import component.player.Bullet;
import component.player.Laser;
import component.player.PlayerShip;
import javafx.animation.AnimationTimer;
import javafx.animation.PauseTransition;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Text;
import javafx.util.Duration;
import logic.GameLogic;

public class GameScreen {

	private Pane pane;
	private Canvas canvas;
	private GraphicsContext gc;
	private AnimationTimer gameLoop;

	private Image backgroundImage1;
	private Image backgroundImage2;
	private double bgPos1 = 0;
	private double bgPos2;
	private double scrollSpeed = 2;

	public static boolean isPaused = false;

	private Text textPaused;
	private Button resumeButton;
	private Button surrenderButton;

	public GameScreen(GameApp gameApp) {
		pane = new Pane();
		// Set up canvas for rendering
		canvas = new Canvas(GameApp.getWIDTH(), GameApp.getHEIGHT());
		gc = canvas.getGraphicsContext2D();
		pane.getChildren().add(canvas);

		// Background image
		backgroundImage1 = new Image("/Image/Background/Background1.png");
		backgroundImage2 = new Image("/Image/Background/Background2.png");
		bgPos2 = -GameApp.getHEIGHT();

		VBox menuBox = new VBox(20);

		textPaused = new Text("PAUSED");
		textPaused.setFont(FontLoader.ExtraLargeFont);
		textPaused.setFill(Color.WHITE);
		textPaused.setVisible(false);

		// Create Resume Button (Hidden Initially)
		resumeButton = new Button("Resume");
		resumeButton.setFont(FontLoader.NormalFont);
		resumeButton.setVisible(false);
		resumeButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			togglePause();
		});

		surrenderButton = new Button("Surrender");
		surrenderButton.setFont(FontLoader.NormalFont);
		surrenderButton.setVisible(false);
		surrenderButton.setOnAction(e -> {
			surrenderButton.setVisible(false);
			resumeButton.setVisible(false);
			textPaused.setText("You Are Loser !!");
			isPaused = !isPaused;
			GameLogic.setGameOver(true);
			GameApp.laughingSound.playSingleByPart();
			GameApp.bg.play();
			PauseTransition pause = new PauseTransition(Duration.seconds(8)); // Delay duration (8 seconds)
			pause.setOnFinished(event -> {
				GameApp.clickSound.playSingle();
				gameLoop.stop();
				GameLogic.setGameOver(false);
				gameApp.showStartScreen();
				GameLogic.setBoss(null);

			});
			pause.play();
		});

		menuBox.getChildren().addAll(textPaused, resumeButton, surrenderButton);
		menuBox.setAlignment(Pos.CENTER);

		StackPane stackPane = new StackPane();
		stackPane.getChildren().add(menuBox);

		stackPane.setPrefSize(GameApp.getWIDTH(), GameApp.getHEIGHT());

		pane.getChildren().add(stackPane);

		// Start Game Loop
		gameLoop = new AnimationTimer() {
			@Override
			public void handle(long now) {
				update();
				render();
				if ((GameLogic.getPlayers().getFirst() == null && GameLogic.getPlayers().getLast() == null)
						|| GameLogic.getScore() < 0) {

					// Draw semi-transparent overlay and game over text
					gc.setFill(Color.rgb(0, 0, 0, 0.4));
					gc.fillRect(0, 0, GameApp.getWIDTH(), GameApp.getHEIGHT());

					gc.setFill(Color.WHITE);
					gc.setFont(FontLoader.ExtraLargeFont);
					gc.fillText("YOU DIE !!!", GameApp.getWIDTH() / 2 - 150 * GameApp.getXRatio(),
							GameApp.getHEIGHT() / 2 + 50 * GameApp.getYRatio());

					// Schedule the transition only once
					if (!GameLogic.isGameOver()) {
						GameLogic.setGameOver(true);
						PauseTransition pause = new PauseTransition(Duration.seconds(8)); // Delay duration (8 seconds)
						pause.setOnFinished(event -> {
							gameLoop.stop();

							GameLogic.setGameOver(false);
							System.out.println("over");
							gameApp.showGameOverScreen();
							GameLogic.setBoss(null);
						});
						pause.play();
					}

				}
			}
		};
		gameLoop.start();
	}

	public Scene getScene() {
		Scene scene = new Scene(pane, GameApp.getWIDTH(), GameApp.getHEIGHT());

		// Handle Key Events
		scene.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ESCAPE && !GameLogic.isGameOver()) {
				GameApp.clickSound.playSingle();
				togglePause();
			} else if (!isPaused || GameLogic.isGameOver()) {
				List<PlayerShip> playersCopy = new ArrayList<>(GameLogic.getPlayers());
				for (PlayerShip p : playersCopy) {
					if (p == null) {
						continue;
					}
					p.handleKeyPress(event.getCode());
				}
			}
		});

		scene.setOnKeyReleased(event -> {
			if (!isPaused || GameLogic.isGameOver()) {
				List<PlayerShip> playersCopy = new ArrayList<>(GameLogic.getPlayers());
				for (PlayerShip p : playersCopy) {
					if (p == null) {
						continue;
					}
					p.handleKeyRelease(event.getCode());
				}
			}
		});

		return scene;
	}

	private void update() {
		if (isPaused) {
			return;
		}

		bgPos1 += scrollSpeed;
		bgPos2 += scrollSpeed;

		if (bgPos1 >= GameApp.getHEIGHT()) {
			bgPos1 = bgPos2 - GameApp.getHEIGHT();
		}
		if (bgPos2 >= GameApp.getHEIGHT()) {
			bgPos2 = bgPos1 - GameApp.getHEIGHT();
		}

		GameLogic.updatePlayers();

		GameLogic.updateBullets();
		GameLogic.updateEnemies();
		GameLogic.updatePowerups();

		if (!GameLogic.isGameOver()) {
			GameLogic.checkBulletCollisions();
			GameLogic.checkPlayerCollisions();
			GameLogic.checkPlayerCollectPowerup();
		}

		GameLogic.updateEndLevel();
		GameLogic.spawnPowerup();
		GameLogic.updateEffects();

	}

	private void render() {
		gc.clearRect(0, 0, GameApp.getWIDTH(), GameApp.getHEIGHT()); // Clear the screen

		gc.drawImage(backgroundImage1, 0, bgPos1, GameApp.getWIDTH(), GameApp.getHEIGHT());
		gc.drawImage(backgroundImage2, 0, bgPos2, GameApp.getWIDTH(), GameApp.getHEIGHT());

		// Render player
		for (PlayerShip p : GameLogic.getPlayers()) {
			if (p == null) {
				continue;
			}
			p.render(gc);
		}

		// Render all animated bullets
		for (BaseBullet bullet : GameLogic.getPlayerBullets()) {
			if (bullet instanceof Bullet) {
				Bullet b = (Bullet) bullet;
				b.render(gc);

			} else if (bullet instanceof Laser) {
				Laser l = (Laser) bullet;
				l.render(gc);
			}

		}

		// Render all enemies
		for (Enemy enemy : GameLogic.getEnemies()) {
			enemy.render(gc);
		}

		// Render all powerups
		for (BasePowerup powerup : GameLogic.getPowerups()) {
			powerup.render(gc);
		}
		// Render Effect
		for (Effect effect : GameLogic.getEffects()) {
			effect.render(gc);
		}

		// score
		gc.setFill(Color.WHITE);
		gc.setFont(FontLoader.NormalFont);
		gc.fillText("Score: " + GameLogic.getScore(), 20 * GameApp.getXRatio(), 40 * GameApp.getYRatio());

		// Boss hp bar
		if (!GameLogic.getEnemies().isEmpty() && GameLogic.getEnemies().getFirst() instanceof Boss) {
//		if (GameLogic.getBoss() != null) {
			Boss tmpBoss = (Boss) GameLogic.getEnemies().getFirst();
			double bossMaxHp = tmpBoss.getMaxHp(); // Get max HP
			double bossHp = tmpBoss.getHp(); // Get current HP
			double bossHealthPercentage = bossHp / bossMaxHp; // Calculate percentage
			double bossHealthWidth = GameApp.getWIDTH() * 0.6 * bossHealthPercentage; // 60% of screen width

			double barX = GameApp.getWIDTH() * 0.2;
			double barY = 40 * GameApp.getYRatio();
			double barHeight = 20 * GameApp.getYRatio();

			// Background of HP bar
			gc.setFill(Color.DARKGRAY);
			gc.fillRect(barX, barY, GameApp.getWIDTH() * 0.6, barHeight);

			boolean isFlashing = false;
			if (bossHealthPercentage < 0.3) {
				if ((System.currentTimeMillis() / 200) % 2 == 0) { // Toggle every 200ms
					isFlashing = true; // Make the HP bar disappear every alternate frame
				}
			}

			if (!isFlashing) {
				// Dynamic Color Gradient
				Color startColor;
				Color endColor;

				if (bossHealthPercentage > 0.5) {
					startColor = Color.YELLOW.interpolate(Color.ORANGE, 1 - (bossHealthPercentage - 0.5) * 2);
					endColor = Color.ORANGE;
				} else {
					startColor = Color.ORANGE.interpolate(Color.DARKRED, 1 - bossHealthPercentage * 2);
					endColor = Color.DARKRED;
				}

				LinearGradient bossHealthGradient = new LinearGradient(barX, barY, barX + bossHealthWidth, barY, false,
						CycleMethod.NO_CYCLE, new Stop(0, startColor), new Stop(1, endColor));

				// HP fill
				gc.setFill(bossHealthGradient);
				gc.fillRect(GameApp.getWIDTH() * 0.2, 40 * GameApp.getYRatio(), bossHealthWidth,
						20 * GameApp.getYRatio());
			}
			// Border
			gc.setStroke(Color.GRAY);
			gc.strokeRect(GameApp.getWIDTH() * 0.2, 40 * GameApp.getYRatio(), GameApp.getWIDTH() * 0.6,
					20 * GameApp.getYRatio());

			// Display Boss HP text
			gc.setFill(Color.WHITE);
			gc.setFont(FontLoader.SmallFont);
			gc.fillText("BOSS HP: " + (int) bossHp + " / " + (int) bossMaxHp,
					GameApp.getWIDTH() / 2 - 100 * GameApp.getXRatio(), 30 * GameApp.getYRatio());
		}

		// Draw Health Bars
		double healthBarWidth = 200 * GameApp.getXRatio(); // Full width of health bar

		if (GameLogic.getPlayers().getFirst() != null) {
			PlayerShip p1 = GameLogic.getPlayers().getFirst();
			double healthPercentage1 = p1.getHp() / 100.0; // max health is 100
			double currentHealthWidth1 = healthBarWidth * healthPercentage1;

			// Position for Player 1 (Bottom-Left)
			double p1X = 20 * GameApp.getXRatio();
			double p1Y = GameApp.getHEIGHT() - 40 * GameApp.getYRatio();

			gc.setFill(Color.GRAY); // Background bar
			gc.fillRect(p1X, p1Y, healthBarWidth, 20 * GameApp.getXRatio());

			Color startColor;
			Color endColor;

			if (healthPercentage1 > 0.5) {
				// 100% to 50%: Green to Yellow
				double t = (healthPercentage1 - 0.5) * 2; // Normalize 0.5 to 1 range
				startColor = Color.LIMEGREEN.interpolate(Color.YELLOW, 1 - t);
				endColor = Color.YELLOW;
			} else {
				// 50% to 0%: Yellow to Red
				double t = healthPercentage1 * 2; // Normalize 0 to 0.5 range
				startColor = Color.YELLOW.interpolate(Color.RED, 1 - t);
				endColor = Color.RED;
			}

			LinearGradient healthGradient = new LinearGradient(p1X, p1Y, p1X + currentHealthWidth1, p1Y, false,
					CycleMethod.NO_CYCLE, new Stop(0, startColor), new Stop(1, endColor));

			gc.setFill(healthGradient); // Health bar fill
			gc.fillRect(p1X, p1Y, currentHealthWidth1, 20 * GameApp.getXRatio());

			gc.setStroke(Color.WHITE); // Border
			gc.strokeRect(p1X, p1Y, healthBarWidth, 20 * GameApp.getXRatio());

			gc.setFill(Color.WHITE); // Text color
			gc.setFont(FontLoader.NormalFont);
			gc.fillText("P1: " + p1.getHp(), p1X + 5 * GameApp.getXRatio(), p1Y - 5 * GameApp.getYRatio()); // Label

			gc.setFill(Color.CYAN);
			gc.setFont(FontLoader.SmallFont);
			gc.fillText("Beams: " + p1.getLaser(), p1X + 5 * GameApp.getXRatio(), p1Y - 30 * GameApp.getYRatio());
		}

		if (GameLogic.getPlayers().getLast() != null) {
			PlayerShip p2 = GameLogic.getPlayers().getLast();
			double healthPercentage2 = p2.getHp() / 100.0; // max health is 100
			double currentHealthWidth2 = healthBarWidth * healthPercentage2;

			// Position for Player 2 (Bottom-Right)
			double p2X = GameApp.getWIDTH() - healthBarWidth - 20 * GameApp.getXRatio();
			double p2Y = GameApp.getHEIGHT() - 40 * GameApp.getYRatio();

			gc.setFill(Color.GRAY); // Background bar
			gc.fillRect(p2X, p2Y, healthBarWidth, 20 * GameApp.getXRatio());

			Color startColor;
			Color endColor;

			if (healthPercentage2 > 0.5) {
				// 100% to 50%: Green to Yellow
				double t = (healthPercentage2 - 0.5) * 2; // Normalize 0.5 to 1 range
				startColor = Color.LIMEGREEN.interpolate(Color.YELLOW, 1 - t);
				endColor = Color.YELLOW;
			} else {
				// 50% to 0%: Yellow to Red
				double t = healthPercentage2 * 2; // Normalize 0 to 0.5 range
				startColor = Color.YELLOW.interpolate(Color.RED, 1 - t);
				endColor = Color.RED;
			}

			LinearGradient healthGradient = new LinearGradient(p2X, p2Y, p2X + currentHealthWidth2, p2Y, false,
					CycleMethod.NO_CYCLE, new Stop(0, startColor), new Stop(1, endColor));

			gc.setFill(healthGradient); // Health bar fill
			gc.fillRect(p2X, p2Y, currentHealthWidth2, 20 * GameApp.getXRatio());

			gc.setStroke(Color.WHITE); // Border
			gc.strokeRect(p2X, p2Y, healthBarWidth, 20 * GameApp.getXRatio());

			gc.setFill(Color.WHITE); // Text color
			gc.setFont(FontLoader.NormalFont);
			gc.fillText("P2: " + p2.getHp(), p2X + 5, p2Y - 5); // Label

			gc.setFill(Color.CYAN);
			gc.setFont(FontLoader.SmallFont);
			gc.fillText("Beams: " + p2.getLaser(), p2X + 5 * GameApp.getXRatio(), p2Y - 30 * GameApp.getYRatio());
		}

		// Draw "Pause" screen overlay
		if (isPaused) {
			gc.setFill(Color.rgb(0, 0, 0, 0.4)); // Semi-transparent black overlay
			gc.fillRect(0, 0, GameApp.getWIDTH(), GameApp.getHEIGHT());
		}
	}

	private void togglePause() {
		isPaused = !isPaused;
		resumeButton.setVisible(isPaused);
		surrenderButton.setVisible(isPaused);
		textPaused.setVisible(isPaused);
		if (isPaused == true) {
			GameApp.bg.stop();
		} else {
			GameApp.bg.play();
		}
	}

	public Pane getPane() {
		return pane;
	}

}
