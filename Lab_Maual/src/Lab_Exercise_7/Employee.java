package Lab_Exercise_7;

public class Employee {
	private static int employeecount = 0;
	int id;
	String name;
	double salary;
	
	public Employee(int id,String name, double salary){
		employeecount++;
		this.id = id;
		this.name = name;
		salary = this.salary;
	}
	
	public static void totalemployees() {
		System.out.println("Total Employees :"+employeecount);
	}
	
	public String tostring() {
		return "EmployeeId: "+id+"\n"+"EmployeeName :"+name+"\n"+"Employeesalary :"+salary+"\n"+"=======================";
	}
}

