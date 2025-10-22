package Lab_Exercise_2.Question1and2;

public class MyDate {

	public static void main(String args[]) {
		
		Date d = new Date();
		System.out.println(d.toString());
		
		Date d1 = new Date (27,2,2004);
		System.out.println(d1.toString());
		
		System.out.println(d1.getDay());
		d1.setDay(9);
		System.out.println(d1.getMonth());
		d1.setMonth(6);
		System.out.println(d1.getYear());
		d1.setYear(2003);
		
		System.out.println(d1.toString());
	}
}
