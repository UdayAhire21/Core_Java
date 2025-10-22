package Lab_Exercise_12;

public class Employee {
		int id;
		String name;
		double salary;
		Date doj;
		
		public Employee(int id, String name, int salary, Date doj) {
			this.id =id;
			this.name = name;
			this.salary = salary;
			doj = new Date();
			this.doj = doj;
		}

		public void PrintDisplay() {
			System.out.println("Employee ID :"+id);
			System.out.println("Employee Name :"+name);
			System.out.println("EMployee Salary"+salary);
			System.out.println("Employee Date of Joining :");
			doj.DateDisplay();
		}
	

}
