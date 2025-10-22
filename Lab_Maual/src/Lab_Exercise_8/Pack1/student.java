package Lab_Exercise_8.Pack1;

public class student {

	protected String name;
	private int rollno;
	protected int age;
	public String schoolname;
	
	public student() {
		name = "uday";
		rollno = 21;
		age = 22;
		schoolname = "L.V.H Academy";
	}
	
	public void display() {
		System.out.println("School Name :"+schoolname);
		System.out.println("Student Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("RollNo :"+rollno);
	}
}
