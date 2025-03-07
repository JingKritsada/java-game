package gui;

import application.GameApp;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public class StartScreen {

	private StackPane pane;

	public StartScreen(GameApp gameApp) {
		ImageView animatedImageView;
		pane = new StackPane();

		// Load background image
		Image backgroundImage = new Image("/Image/Background/Background1.png");
		BackgroundImage background = new BackgroundImage(backgroundImage, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(1600 * GameApp.getXRatio(), 900 * GameApp.getYRatio(), true, true, true, false));
		pane.setBackground(new Background(background));

		// Load the GIF file (this is a GIF animation)
		Image gifImage = new Image("/Image/Background/newEarth.gif");

		// Create ImageView to show the GIF
		animatedImageView = new ImageView(gifImage);
		animatedImageView.setFitWidth(750 * GameApp.getXRatio());
		animatedImageView.setFitHeight(750 * GameApp.getYRatio());

		// Create the title text
		Text text = new Text("Game Kai");
		text.setFont(FontLoader.ExtraLargeFont);
		text.setStyle("-fx-fill: white; -fx-stroke: black; -fx-stroke-width: 1;"); // Optional: Text styling

		// Position the text at the top center
		StackPane.setAlignment(text, Pos.TOP_CENTER);
		StackPane.setMargin(text, new Insets(200, 0, 0, 0)); // Add margin at the top to adjust position

		// Create buttons
		Button startButton = new Button("Start Game");
		startButton.setFont(FontLoader.LargeFont);
		startButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			gameApp.showGameScreen();
		});

		Button optionsButton = new Button("Options");
		optionsButton.setFont(FontLoader.LargeFont);
		optionsButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			gameApp.showOptionsScreen();
		});

		Button exitButton = new Button("Exit");
		exitButton.setFont(FontLoader.LargeFont);
		exitButton.setOnAction(e -> {
			GameApp.clickSound.playSingle();
			System.exit(0);
		});

		startButton.setPrefSize(350, 50);
		exitButton.setPrefSize(350, 50);
		optionsButton.setPrefSize(350, 50);

		// Layout the buttons in a VBox
		VBox buttonBox = new VBox(20, startButton, optionsButton, exitButton);
		buttonBox.setAlignment(Pos.CENTER);

		// Add everything to the pane
		pane.getChildren().add(text);
		pane.getChildren().add(animatedImageView);
		pane.getChildren().add(buttonBox);

		// Position the ImageView at the bottom center
		StackPane.setAlignment(animatedImageView, Pos.BOTTOM_CENTER);
		StackPane.setMargin(animatedImageView, new Insets(0, 0, -500, 0)); // Adjust bottom position

		// Position the button box in the center
		StackPane.setAlignment(buttonBox, Pos.CENTER);
	}

	public StackPane getPane() {
		return pane;
	}
}
