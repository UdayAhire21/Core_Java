package Lab_Exercise_4;

public class Math {

	int a;
	float b, c;
	
	public Math() {
		a=1;
		b=3.5f;
	}
	
	public Math(int a, float b) {
		this.a = a;
		this.b = b;
	}
	
	public void Calculate() {
		c = a+b;
	}
	
	public void Calculate(int a , float b ) {
		c = a+b;
	}
	
	public String toString() {
		return "ANSWER: "+ c;
	}
}
