package application;

import gui.FontLoader;
import gui.GameOverScreen;
import gui.GameScreen;
import gui.OptionsScreen;
import gui.StartScreen;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.ImageCursor;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.stage.Screen;
import javafx.stage.Stage;
import logic.GameLogic;

public class GameApp extends Application {

	public static final double WIDTH = Screen.getPrimary().getBounds().getWidth();
	public static final double HEIGHT = Screen.getPrimary().getBounds().getHeight();
	public static final double XRATIO = WIDTH / 1600.0;
	public static final double YRATIO = HEIGHT / 900.0;

	private Stage primaryStage;

	public static int currentBg = 50;
	public static int currentSfx = 50;

	public static Sound bg = new Sound("/Sound/ProjectBGM.wav");

	public static Sound playerHurtSound = new Sound("/Sound/playerHurt.wav");
	public static Sound playerSpawn = new Sound("/Sound/monkeySpawn.wav");
	public static Sound laserSound = new Sound("/Sound/laser_sound.wav");

	public static Sound shootingSound = new Sound("/Sound/shooting.wav");

	public static Sound gotLaserSound = new Sound("/Sound/power_up.wav");
	public static Sound healSound = new Sound("/Sound/heal.wav");
	public static Sound horseSound = new Sound("/Sound/horseSound.wav");

	public static Sound bossRocket = new Sound("/Sound/BossRocket.wav");
	public static Sound bossSpawn = new Sound("/Sound/BossSpawn.wav");
	public static Sound bossDie = new Sound("/Sound/BossDie.wav");
	public static Sound laughingSound = new Sound("/Sound/laugh.wav");
	public static Sound bossWarpSound = new Sound("/Sound/BossWarp.wav");
	public static Sound enemyDie = new Sound("/Sound/EnemyDie.wav");

	public static Sound meteor = new Sound("/Sound/meteor.wav");

	public static Sound launchGame = new Sound("/Sound/startgame.wav");

	public static Sound clickSound = new Sound("/Sound/click.wav");

	// change cursor
	ImageCursor cursor = new ImageCursor(new Image("/Image/Component/Cursor1.png"));

	// game setting
	private static boolean fullScreen;

	@Override
	public void start(Stage primaryStage) {
		// fullscreen
		this.fullScreen = false;

		// sound setting default
		launchGame.setVolume(0.1f);

		bg.setVolume(0.5f);

		clickSound.setVolume(0.5f - 0.2f);

		bossDie.setVolume(0.5f + 0.1f);
		bossRocket.setVolume(0.5f - 0.1f);
		bossSpawn.setVolume(0.5f + 0.2f);
		bossWarpSound.setVolume(0.5f - 0.1f);
		enemyDie.setVolume(0.5f + 0.2f);
		laughingSound.setVolume(0.5f + 0.5f);
		meteor.setVolume(0.5f + 0.2f);

		gotLaserSound.setVolume(0.5f - 0.2f);
		healSound.setVolume(0.5f - 0.2f);
		horseSound.setVolume(0.5f - 0.1f);
		laserSound.setVolume(0.5f - 0.2f);

		playerHurtSound.setVolume(0.5f - 0.1f);
		playerSpawn.setVolume(0.5f - 0.2f);
		shootingSound.setVolume(0.5f - 0.4f);

		// Load the font globally
		FontLoader.loadCustomFont();

		this.primaryStage = primaryStage;
		showStartScreen(); // Start with the main menu
		primaryStage.setTitle("Invader Game");
		primaryStage.show();

		bg.play();

		if (fullScreen) {
			primaryStage.setFullScreenExitHint("");
			primaryStage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("111"));
			primaryStage.setFullScreen(true);
		}
		launchGame.playSingle();
	}

	public void showStartScreen() {
		StartScreen startScreen = new StartScreen(this);
		primaryStage.setScene(new Scene(startScreen.getPane(), GameApp.getWIDTH(), GameApp.getHEIGHT()));
		primaryStage.getScene().setCursor(cursor);

		if (fullScreen) {
			primaryStage.setFullScreenExitHint("");
			primaryStage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("111"));
			primaryStage.setFullScreen(true);
		}

	}

	public void showGameScreen() {
		GameLogic.init();
		GameScreen gameScreen = new GameScreen(this);

		primaryStage.setScene(gameScreen.getScene());
		primaryStage.getScene().setCursor(cursor);

		if (fullScreen) {
			primaryStage.setFullScreenExitHint("");
			primaryStage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("111"));
			primaryStage.setFullScreen(true);
		}
	}

	public void showGameOverScreen() {

		Platform.runLater(() -> {
			GameOverScreen gameOverScreen = new GameOverScreen(this);
			primaryStage.setScene(new Scene(gameOverScreen.getPane(), GameApp.getWIDTH(), GameApp.getHEIGHT()));
			primaryStage.getScene().setCursor(cursor);

			if (fullScreen) {
				primaryStage.setFullScreenExitHint("");
				primaryStage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("111"));
				primaryStage.setFullScreen(true);
			}
		});

	}

	public void showOptionsScreen() {
		OptionsScreen optionsScreen = new OptionsScreen(this);
		primaryStage.setScene(optionsScreen.getScene());
		primaryStage.getScene().setCursor(cursor);

		if (fullScreen) {
			primaryStage.setFullScreenExitHint("");
			primaryStage.setFullScreenExitKeyCombination(KeyCombination.keyCombination("111"));
			primaryStage.setFullScreen(true);
		}
	}

	public static void main(String[] args) {
		launch(args);
	}

	public boolean isFullScreen() {
		return fullScreen;
	}

	public void setFullScreen(boolean isFullScreen) {
		this.fullScreen = isFullScreen;

	}

	public static double getWIDTH() {
		return (fullScreen) ? WIDTH : 1600;
	}

	public static double getHEIGHT() {
		return (fullScreen) ? HEIGHT : 900;
	}

	public static double getXRatio() {
		return (fullScreen) ? XRATIO : 1.0;
	}

	public static double getYRatio() {
		return (fullScreen) ? YRATIO : 1.0;
	}

	public static double getAvgRatio() {
		return (getXRatio() + getYRatio()) / 2;
	}

}