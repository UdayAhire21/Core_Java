package Lab_Exercise_10;

public class EmployeeMain {
	
	public static void main(String args[]) {
		
		Employee e1 = new Employee(21,"uday",50000,new Date(2,3,2025));
		e1.PrintDisplay();
		
		Employee e2 = new Employee(21,"uday",50000,new Date(2,3,2025));
		e2.PrintDisplay();
	}
}
