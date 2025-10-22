package Lab_Exercise_2.Question3;

public class EmployeeMain {

	public static void main (String args[]) {
		Employee e1 = new Employee();
		e1.Calculate_GrossSalary();
		e1.Calculate_NetSalary();
		System.out.println(e1.toString());
		System.out.println("===========================");
		Employee e2 = new Employee(3,"Vidhi",50000,2200,3000,2500,4100);
		e2.Calculate_GrossSalary();
		e2.Calculate_NetSalary();
		System.out.println(e2.toString());
	}
}
