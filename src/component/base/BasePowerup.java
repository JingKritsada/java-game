package component.base;

import component.player.PlayerShip;
import enumerate.Buff;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class BasePowerup extends BaseComponent {

	private Image iconImage;

	public BasePowerup(double x, double y, double picW, double picH, Image img) {
		super(x, y, picW, picH);
		this.iconImage = img;
	}

	public abstract boolean update();

	public abstract void render(GraphicsContext gc);

	public abstract void giveBuff(PlayerShip p);

	public Image getIconImage() {
		return iconImage;
	}

}
