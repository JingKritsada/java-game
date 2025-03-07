package component.player;

import application.GameApp;
import component.base.BasePowerup;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class InstantHeal extends BasePowerup {

	private double restore;

	public InstantHeal(double x, double y, double restore) {
		super(x, y, 50, 50, new Image("/Image/Component/RoastChicken.png"));
		this.setRestore(restore);
	}

	@Override
	public boolean update() {
		move();
		return this.getY() < GameApp.getHEIGHT();
	}

	public void move() {
		this.setY(getY() + 2 * GameApp.getYRatio());
	}

	public double getRestore() {
		return restore;
	}

	public void setRestore(double restore) {
		this.restore = restore;
	}

	@Override
	public void render(GraphicsContext gc) {
		gc.drawImage(this.getIconImage(), getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(), getPicH());
	}

	@Override
	public void giveBuff(PlayerShip p) {
		GameApp.healSound.playSingle();
		p.takeDamage(0 - getRestore());
	}

}
