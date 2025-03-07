package logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import application.GameApp;
import component.base.Enemy;
import component.opponent.Banana;
import component.opponent.Meteor;
import enumerate.HoldingMoveSet;
import enumerate.SpawnPos;

public class Spawner {

	// spawn base on 1600 * 900 screen
	private static final Random random = new Random();

	public static List<Enemy> spawnSquare(int delay, SpawnPos pos, int duration, HoldingMoveSet holding) {

		double paddingSide = 0;
		double paddingUp = 0;
		double spacingX = 140;
		double spacingY = 80;
		double signx = 0;
		double signy = 0;
		if (pos == SpawnPos.LEFT) {
			paddingSide = 0 - 1600;
			paddingUp = 0;
			signx = -1;
			signy = 0;
		} else if (pos == SpawnPos.RIGHT) {
			paddingSide = 0 + 1600;
			paddingUp = 0;
			signx = 1;
			signy = 0;
		} else if (pos == SpawnPos.UP) {
			paddingSide = 0;
			paddingUp = 900;
			signy = -1;
		}

		paddingSide *= GameApp.getXRatio();
		paddingUp *= GameApp.getYRatio();
		spacingX *= GameApp.getXRatio();
		spacingY *= GameApp.getYRatio();

		int delayByLine = 0;
		List<Enemy> squareChickens = new ArrayList<>();
		for (int i = 1; i <= 6; i++) {
			for (int j = 1; j <= 10; j++) {
				squareChickens.add(new Banana((j * spacingX) + paddingSide + (signx * delayByLine * spacingX), // spawn
																												// point
						(i * spacingY) - paddingUp + (signy * delayByLine * spacingX), // spawn point
						(j * spacingX), // holding point
						(i * spacingY), // holding point
						duration, holding));
			}
			delayByLine += delay;
		}
		return squareChickens;
	}

	public static List<Enemy> spawnTriangle(SpawnPos pos, int duration, HoldingMoveSet holding) {

		double spacingX = 70;
		double spacingY = 50;
		double paddingSide = 0;
		double paddingUp = 0;
		double signx = 0;
		double signy = 0;
		if (pos == SpawnPos.LEFT) {
			paddingSide = 0 - GameApp.getWIDTH();
			paddingUp = 0;
			signx = -1;
			signy = 0;
		} else if (pos == SpawnPos.RIGHT) {
			paddingSide = 0 + GameApp.getWIDTH();
			paddingUp = 0;
			signx = 1;
			signy = 0;
		} else if (pos == SpawnPos.UP) {
			paddingSide = 0;
			paddingUp = GameApp.getHEIGHT();
			signy = -1;
		}

		spacingX *= GameApp.getXRatio();
		spacingY *= GameApp.getYRatio();

		List<Enemy> squareChickens = new ArrayList<>();

		int delayByLine = 0;
		int paddingTriangle = 0;
		for (int i = 1; i <= 6; i++) {
			for (int j = 1; j <= 7 - i; j++) {
				squareChickens.add(new Banana(
						(j * spacingX) + 30.0 * GameApp.getXRatio() + paddingTriangle * spacingX / 2.0 + paddingSide
								+ (signx * delayByLine * spacingX), // spawn point
						(i * spacingY) - paddingUp + (signy * delayByLine * spacingX), // spawn point
						(j * spacingX) + paddingTriangle * spacingX / 2.0 + 30.0 * GameApp.getXRatio(), // holding point
						(i * spacingY), // holding point
						duration, holding));

			}
			paddingTriangle++;
			delayByLine += 1;
		}

		delayByLine = 0;
		paddingTriangle = 0;
		for (int i = 1; i <= 9; i++) {
			for (int j = 1; j <= 10 - i; j++) {
				squareChickens.add(new Banana(
						(j * spacingX) + 450.0 * GameApp.getXRatio() + paddingTriangle * spacingX / 2.0 + paddingSide
								+ (signx * delayByLine * spacingX), // spawn point
						(i * spacingY) - paddingUp + (signy * delayByLine * spacingX), // spawn point
						(j * spacingX) + paddingTriangle * spacingX / 2.0 + 450.0 * GameApp.getXRatio(), // holding
																											// point
						(i * spacingY), // holding point
						duration, holding));
			}
			paddingTriangle++;
			delayByLine += 1;
		}

		System.out.println(GameApp.getXRatio());

		delayByLine = 0;
		paddingTriangle = 0;
		for (int i = 1; i <= 6; i++) {
			for (int j = 1; j <= 7 - i; j++) {
				squareChickens.add(new Banana(
						(j * spacingX) + 1080.0 * GameApp.getXRatio() + paddingTriangle * spacingX / 2.0 + paddingSide
								+ (signx * delayByLine * spacingX), // spawn
						// point
						(i * spacingY) - paddingUp + (signy * delayByLine * spacingX), // spawn point
						(j * spacingX) + paddingTriangle * spacingX / 2.0 + 1080.0 * GameApp.getXRatio(), // holding
																											// point
						(i * spacingY), // holding point
						duration, holding));
			}
			paddingTriangle++;
			delayByLine += 1;
		}
		return squareChickens;
	}

	public static List<Meteor> spawnRainMeteor() {
		List<Meteor> meteors = new ArrayList<>();
		for (int i = 1; i <= 10; i++) {
			int x = random.nextInt(16) + 1;
			meteors.add(new Meteor(100 * x * GameApp.getXRatio(), 0 - 200 * i));
		}
		return meteors;
	}
}
