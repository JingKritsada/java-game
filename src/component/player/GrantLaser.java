package component.player;

import application.GameApp;
import component.base.BasePowerup;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class GrantLaser extends BasePowerup {
	public GrantLaser(double x, double y) {
		super(x, y, 50, 50, new Image("/Image/Ship/MainShip.png"));
	}

	@Override
	public boolean update() {
		move();
		return this.getY() < GameApp.getHEIGHT();
	}

	public void move() {
		this.setY(getY() + 2 * GameApp.getYRatio());
	}

	@Override
	public void render(GraphicsContext gc) {
		gc.drawImage(this.getIconImage(), getX() - getPicW() / 2.0, getY() - getPicH() / 2.0, getPicW(), getPicH());
	}

	@Override
	public void giveBuff(PlayerShip p) {
		GameApp.gotLaserSound.playSingle();
		p.setLaser(p.getLaser() + 1);
	}

}
