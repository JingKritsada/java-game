package gui;

import application.GameApp;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class GameOverScreen {

	private StackPane pane;

	public GameOverScreen(GameApp gameApp) {

		pane = new StackPane();

		Image backgroundImage = new Image("/Image/Background/Background1.png");
		BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(1600 * GameApp.getXRatio(), 900 * GameApp.getYRatio(), true, true, true, false));
		pane.setBackground(new Background(background));

		ImageView animatedImageView;
		Image gifImage = new Image("/Image/Background/redEarth.gif");
		// Create ImageView to show the GIF
		animatedImageView = new ImageView(gifImage);
		animatedImageView.setFitWidth(750 * GameApp.getXRatio());
		animatedImageView.setFitHeight(750 * GameApp.getYRatio());

		Button restartButton = new Button("Restart");
		Button exitButton = new Button("Exit");

		restartButton.setPrefWidth(300);
		exitButton.setPrefWidth(300);

		exitButton.setFont(FontLoader.LargeFont);
		restartButton.setFont(FontLoader.LargeFont);

		restartButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			gameApp.showStartScreen();
		});
		exitButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			System.exit(0);
		});

		Label label = new Label("Game Over!");
		label.setFont(FontLoader.ExtraLargeFont);
		label.setTextFill(Color.RED);

		VBox buttonBox = new VBox(20, label, restartButton, exitButton);
		buttonBox.setAlignment(Pos.CENTER);

		pane.getChildren().add(buttonBox);
		pane.getChildren().add(animatedImageView);

		StackPane.setAlignment(animatedImageView, Pos.BOTTOM_CENTER);
		StackPane.setMargin(animatedImageView, new Insets(0, 0, -500, 0));

	}

	public StackPane getPane() {
		return pane;
	}
}
