package Lab_Exercise_7;

public class EmployeeMain {

	public static void main(String []args) {
		
		Employee e1 = new Employee(21,"Devil",230000);
		System.out.println(e1.toString());
		
		Employee e2 = new Employee(9,"vidhi",600000);
		System.out.println(e2.toString());
		
		Employee e3 = new Employee(27,"rohan",90000);
		System.out.println(e3.toString());

		Employee.totalemployees();
	}
}
