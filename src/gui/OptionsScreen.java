package gui;

import application.GameApp;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class OptionsScreen {
	private Scene scene;
	private boolean isFullScreen;

	public OptionsScreen(GameApp gameApp) {
		this.isFullScreen = gameApp.isFullScreen(); // Get current fullscreen state
		ImageView animatedImageView;
		double labelWidth = 200;

		// Title Label
		Label titleLabel = new Label("Options");
		titleLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
		titleLabel.setFont(FontLoader.ExtraLargeFont);

		// BG Sound Volume Slider
		Label volumeLabel = new Label("BG Music : ");
		volumeLabel.setStyle("-fx-text-fill: white;");
		volumeLabel.setFont(FontLoader.NormalFont);
		volumeLabel.setMinWidth(labelWidth);

		Label volumeValueLabel = new Label(GameApp.currentBg + "%"); // Default value display
		volumeValueLabel.setFont(FontLoader.NormalFont);
		volumeValueLabel.setMinWidth(100);
		volumeValueLabel.setAlignment(Pos.CENTER_RIGHT);
		volumeValueLabel.setStyle("-fx-text-fill: white;");

		Slider volumeSlider = new Slider(0, 1, GameApp.currentBg / 100.0); // Min 0, Max 1, Default 0.5
		volumeSlider.setShowTickMarks(false);
		volumeSlider.setShowTickLabels(false);

		volumeSlider.setMajorTickUnit(0.1);
		volumeSlider.setBlockIncrement(0.1);
		volumeSlider.setStyle("-fx-control-inner-background: #FFD700;" + // Slider track color
				"-fx-background-insets: 0;" + "-fx-background-color: transparent;" + // Background color
				"-fx-tick-labels-visible: false;" + "-fx-border-radius: 10px;" + "-fx-border-color: white;");

		// Update volume when slider changes
		volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
			float volume = newValue.floatValue();

			int percentage = (int) (volume * 100);
			volumeValueLabel.setText(percentage + "%");

			GameApp.currentBg = percentage;

			GameApp.bg.setVolume(volume); // Adjust volume in Music class
		});

		HBox bgVolumeBox = new HBox(10, volumeLabel, volumeSlider, volumeValueLabel);
		bgVolumeBox.setAlignment(Pos.BASELINE_CENTER);

		// SFX Sound Volume Slider
		Label sfxLabel = new Label("SFX Music : ");
		sfxLabel.setStyle("-fx-text-fill: white;");
		sfxLabel.setFont(FontLoader.NormalFont);
		sfxLabel.setMinWidth(labelWidth);

		Label sfxValueLabel = new Label(GameApp.currentSfx + "%"); // Default value display
		sfxValueLabel.setFont(FontLoader.NormalFont);
		sfxValueLabel.setMinWidth(100);
		sfxValueLabel.setAlignment(Pos.CENTER_RIGHT);
		sfxValueLabel.setStyle("-fx-text-fill: white;");

		Slider sfxSlider = new Slider(0, 1, GameApp.currentSfx / 100.0); // Min 0, Max 1, Default 0.5
		sfxSlider.setShowTickMarks(false);
		sfxSlider.setShowTickLabels(false);

		sfxSlider.setMajorTickUnit(0.1);
		sfxSlider.setBlockIncrement(0.1);
		sfxSlider.setStyle("-fx-control-inner-background: #FFD700;" + // Slider track color
				"-fx-background-insets: 0;" + "-fx-background-color: transparent;" + // Background color
				"-fx-tick-labels-visible: false;" + "-fx-border-radius: 10px;" + "-fx-border-color: white;");

		// Update volume when slider changes
		sfxSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
			float volume = newValue.floatValue();

			int percentage = (int) (volume * 100);
			sfxValueLabel.setText(percentage + "%");

			GameApp.currentSfx = percentage;

			GameApp.clickSound.setVolume(volume - 0.2f);

			GameApp.bossDie.setVolume(volume + 0.1f);
			GameApp.bossRocket.setVolume(volume - 0.1f);
			GameApp.bossSpawn.setVolume(volume + 0.2f);
			GameApp.bossWarpSound.setVolume(volume - 0.1f);
			GameApp.enemyDie.setVolume(volume + 0.2f);
			GameApp.laughingSound.setVolume(volume + 0.5f);
			GameApp.meteor.setVolume(volume + 0.2f);

			GameApp.gotLaserSound.setVolume(volume - 0.2f);
			GameApp.healSound.setVolume(volume - 0.2f);
			GameApp.horseSound.setVolume(volume - 0.1f);
			GameApp.laserSound.setVolume(volume - 0.2f);

			GameApp.playerHurtSound.setVolume(volume - 0.1f);
			GameApp.playerSpawn.setVolume(volume - 0.2f);
			GameApp.shootingSound.setVolume(volume - 0.4f);

		});

		HBox sfxVolumeBox = new HBox(10, sfxLabel, sfxSlider, sfxValueLabel);
		sfxVolumeBox.setAlignment(Pos.BASELINE_CENTER);

		// Fullscreen Toggle
		CheckBox fullScreenCheckBox = new CheckBox("Enable Fullscreen");
		fullScreenCheckBox.setFont(FontLoader.NormalFont);
		fullScreenCheckBox.setSelected(isFullScreen);
		fullScreenCheckBox.setStyle("-fx-text-fill: white;");
		fullScreenCheckBox.setOnAction(e -> {
			isFullScreen = fullScreenCheckBox.isSelected();
		});

		// Save Button and Back Button
		Button saveButton = new Button("Apply");
		saveButton.setFont(FontLoader.LargeFont);
		saveButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			gameApp.setFullScreen(isFullScreen); // Apply full-screen setting
			gameApp.showOptionsScreen();
		});

		Button backButton = new Button("Back");
		backButton.setFont(FontLoader.LargeFont);
		backButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			gameApp.showStartScreen(); // Return to Start Screen
		});
		HBox hbox = new HBox(20, saveButton, backButton);
		hbox.setAlignment(Pos.CENTER);

		// Layout
		VBox layout = new VBox(20, titleLabel, bgVolumeBox, sfxVolumeBox, fullScreenCheckBox, hbox);
		layout.setAlignment(Pos.CENTER);
//		layout.setStyle("-fx-background-color: #333; -fx-padding: 50px; -fx-text-fill: white;");
		scene = new Scene(layout, GameApp.getWIDTH(), GameApp.getHEIGHT());

		Image backgroundImage = new Image(getClass().getResource("/Image/Background/Background1.png").toExternalForm());
		BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(1600 * GameApp.getXRatio(), 900 * GameApp.getYRatio(), true, true, true, false));

		layout.setBackground(new Background(background));

		Image gifImage = new Image("/Image/Background/menuStar.gif");
		// Create ImageView to show the GIF
		animatedImageView = new ImageView(gifImage);
		animatedImageView.setFitWidth(750 * GameApp.getXRatio());
		animatedImageView.setFitHeight(750 * GameApp.getYRatio());

		layout.getChildren().add(animatedImageView);

		layout.setPadding(new Insets(785, 0, 0, 0));

	}

	public Scene getScene() {
		return scene;
	}
}
