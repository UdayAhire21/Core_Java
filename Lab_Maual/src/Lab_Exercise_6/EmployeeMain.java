package Lab_Exercise_6;

public class EmployeeMain {

	public static void main(String args[]) {
		Employee e1 = new Employee(21,"Devil",230000);
		e1.EmployeeDetails();
		
		Employee e2 = new Employee(9,"vidhi",600000);
		e2.EmployeeDetails();
		
		Employee e3 = new Employee(27,"rohan",90000);
		e3.EmployeeDetails();

		Employee.totalemployees();
	}
}
