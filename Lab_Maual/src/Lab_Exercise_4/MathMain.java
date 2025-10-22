package Lab_Exercise_4;

import java.util.Scanner;

public class MathMain {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Math m1 = new Math();
		m1.Calculate();
		System.out.println(m1.toString());
		
		System.out.println();
		
		Math m2 = new Math();
		m2.Calculate(2,2.3f);
		System.out.println(m2.toString());
		
		System.out.print("Enter the integer value: ");
		int nextInt  = sc.nextInt();
		System.out.print("Enter the float value: ");
		float nextFloat = sc.nextFloat();
		Math m3 = new Math();
		m3.Calculate(nextInt, nextFloat);
		System.out.println(m3.toString());
		
		sc.close();
	
	}
}
