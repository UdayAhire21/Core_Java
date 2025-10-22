package Lab_Exercise_9;

public class ByReferance {
	
	public static void swap(Date d1, Date d2) {
		
		int tday = d1.day;
		int tmonth = d1.month;
		int tyear = d1.year;
		
		d1.day = d2.day;
		d1.month = d2.month;
		d1.year = d2.year;
		
		d2.day = tday;
		d2.month = tmonth;
		d2.year = tyear;
		
		System.out.println("After Swaping :"+d1.toString()+" "+d2.toString());
	}
	public static void main(String args[]) {
		Date d1 = new Date(20,8,2004);
		Date d2 = new Date(21,4,2030);
		System.out.println("Before Swaping :"+d1.toString()+" "+d2.toString());
		swap(d1,d2);
		
		
	}
}
