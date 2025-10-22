package Lab_Exercise_12;

public class EmployeeMain {
	
 public static void main(String args[]) {
		
		Employee e1 = new Manager(21,"uday",50000,new Date(23,8,2005),5000,4000,2000);
		Manager m1 = (Manager)e1;
		m1.Calculatesalary();
		m1.DisplayDetails();
	}
}
