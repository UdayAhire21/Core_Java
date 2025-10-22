package Lab_Exercise_9;

public class ByValue {

	public static void swap(Date d1, Date d2) {
		Date tmpdate =  d1;
		d1 = d2;
		d2 = tmpdate;
		System.out.println("After Swaping :"+d1.toString()+" "+d2.toString());
	}
	
	public static void main(String args[]) {
		Date d1 = new Date(23,4,2004);
		Date d2 = new Date(24,5,2030);
		System.out.println("Before Swaping :"+d1.toString()+" "+d2.toString());
		swap(d1,d2);
		
		
	}
}
