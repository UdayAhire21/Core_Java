package Lab_Exercise_6;

public class Employee {
	private static int employeecount = 0;
	int id;
	String name;
	double salary;
	
	public Employee(int id,String name, double salary){
		employeecount++;
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	public static void totalemployees() {
		System.out.println("Total Employees :"+employeecount);
	}
	
	public void EmployeeDetails() {
		System.out.println("EmployeeID :"+id);
		System.out.println("EmployeeName :"+name);
		System.out.println("Employeesalary :"+salary);
		System.out.println("===================================");
	}
}
