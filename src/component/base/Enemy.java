package component.base;

import javafx.scene.canvas.GraphicsContext;

public abstract class Enemy extends BaseComponent {

	private double impactDmg;
	private double hp;

	public Enemy(double x, double y, double picW, double picH, double impact) {
		super(x, y, picW, picH);
		this.setImpactDmg(impact);
	}

	public abstract void move();

	public abstract void render(GraphicsContext gc);

	public abstract boolean update();

	public void takeDamage(double damage) {
		this.setHp(this.getHp() - damage);
		return;
	}

	public double getImpactDmg() {
		return impactDmg;
	}

	public void setImpactDmg(double impact) {
		this.impactDmg = impact;
	}

	public double getHp() {
		return hp;
	}

	public void setHp(double d) {
		this.hp = d;
	}

}
