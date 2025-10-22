package Lab_Exercise_5;

public class DateMain {

	public static void main(String []args) {
		Date d1 = new Date();
		System.out.println(d1.tostring());
		
		Date d2 = new Date(21,9);
		System.out.println(d2.tostring());
		
		Date d3 = new Date(27,2,2004);
		System.out.println(d3.tostring());
	}
}
