package Lab_Exercise_16;

public class Employee {
	int id;
	 String name;
	 double salary;
	 
	 public Employee() {
		 id = 21;
		 name = "uday";
		 salary = 50000;
	 }
	 
	 class Locker{
		 int locId;
		 
		 public Locker(int locId) {
			 this.locId = locId;
		 
		 
		 if (locId == 123) {
			 System.out.println(id);
			 System.out.println(name);
			 System.out.println(salary);
		 }
		 else 
		 {
			 System.out.println("Wrong Locker key input!!");
		 }
	 }
}
	 
	 public static void main(String args[]) {
		 Employee e1 = new Employee();
		 Employee.Locker loc = e1.new Locker(123);
	 }
	 
 }



