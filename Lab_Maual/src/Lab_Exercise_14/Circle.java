package Lab_Exercise_14;

public class Circle extends Shape {
	int r;
	static float pi;
	double a;
	
	static{
		pi = 3.14f;
	}
	
	public Circle() {
		r = 2;
	}
	
	public void area() {
		a = pi*r*r;
		System.out.println(a);
	}
	
	public static void main(String args[]) {
		Circle c1 = new Circle();
		c1.area();
	}
}
