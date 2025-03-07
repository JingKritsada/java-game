package component.base;

public class BaseBullet extends BaseComponent {

	private double damage;

	public BaseBullet(double x, double y, double picW, double picH, double damage) {
		super(x, y, picW, picH);
		this.setDamage(damage);
	}

	public double getDamage() {
		return damage;
	}

	public void setDamage(double damage) {
		this.damage = damage;
	}
}
