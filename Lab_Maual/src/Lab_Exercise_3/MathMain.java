package Lab_Exercise_3;

public class MathMain {

	public static void main(String args[]) {
		Math m1 = new Math();
		m1.Calculate();
		System.out.println(m1.toString());
		Math m2 = new Math();
		m2.Calculate(2,2.3f);
		System.out.println(m2.toString());
	}
}
