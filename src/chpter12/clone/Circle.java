package chpter12.clone;

public class Circle implements Cloneable{
	
	point point;
	int radius;
	
	public Circle(int x, int y, int radius) {
		point = new point (radius, radius);
		this.radius=radius;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	}

	@Override
	public String toString() {
		return "Circle [point=" + point + ", radius=" + radius + "]";
	}
}
