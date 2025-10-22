package Lab_Exercise_17;

import java.util.Scanner;

public class Calculator {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first no :" );
		double x = sc.nextDouble();
		
		System.out.println("Enter the first no :" );
		double y = sc.nextDouble();
		
		sc.nextLine();
		
		System.out.println("Enter the Operation :"+"/n"+"1. Add, 2. Substract, 3. Multiply, 4. Divide");
		String equn = sc.nextLine();
		
		
		boolean valid = true;
		double z = 0;
		
		switch(equn) {
		case "Add":
			z = x+y;
			 break; 
		case "Substract":
			z= x-y;
			break;
		case "Multiply":
			z = x*y;
			break;
		case "Divide":
			if(y == 0) {
				System.out.println("Not divisible by zero!!");
			}
			else
			z = x/y;
			break;
		default :
			valid  = false;
		}
		
		if (valid) {
			System.out.println("The require output is :"+z);
		}
		else
			System.out.println("The given input is wrong");
		sc.close();
	}
}
