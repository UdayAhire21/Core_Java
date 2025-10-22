package Lab_Exercise_15;

public class Employee implements Printable {
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, int salary) {
		this.id =id;
		this.name = name;
		this.salary = salary;
	}

	public void Print() {
		System.out.println("Employee ID :"+id);
		System.out.println("Employee Name :"+name);
		System.out.println("EMployee Salary"+salary);
	}
	

	public static void main(String args[]) {
		
		Employee e1 = new Employee(21,"uday",50000);
		e1.Print();
		System.out.println("==================================================");
		Employee e2 = new Employee(9,"vidhi",45000);
		e2.Print();
	}
}
