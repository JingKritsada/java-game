package component.base;

import application.GameApp;

public class BaseComponent {
	private double x, y;
	private double picW, picH;

	public BaseComponent(double x, double y, double picW, double picH) {
		super();
		picW *= GameApp.getXRatio();
		picH *= GameApp.getYRatio();
		this.x = x + picW / 2.0;
		this.y = y + picH / 2.0;
		this.picH = picH;
		this.picW = picW;
	}

	public double getPicW() {
		return picW;
	}

	public double getPicH() {
		return picH;
	}

	public void setPicW(double picW) {
		this.picW = picW;
	}

	public void setPicH(double picH) {
		this.picH = picH;
	}

	public void setX(double x) {
		this.x = x;
	}

	public void setY(double y) {
		this.y = y;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public double getRadius() {
		return Math.max(picH, picW) / 2.0;
	}

	/*
	 * // HIT BOX use to render approximately hit box gc.setFill(Color.BLUE);
	 * gc.fillOval(getX() - 3, getY() - 3, 6, 6);
	 * 
	 * double radius = getRadius(); gc.setStroke(Color.GREEN); gc.strokeOval(getX()
	 * - radius, getY() - radius, radius * 2, radius * 2);
	 */

}
