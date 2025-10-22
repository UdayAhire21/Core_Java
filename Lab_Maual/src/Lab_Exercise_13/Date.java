package Lab_Exercise_13;

public class Date {
	
	int day,month,year;
 
 	public Date(int day,int month,int year) {
 		this.day = day;
 		this.month = month;
 		this.year = year;
 	}
 	
 	public String toString () {
 		return day+"/"+month+"/"+year;
 	}
 	
 	public static void main (String args[]) {
 		Object d1 = new Date(21,2,2004);
 		Object d2 = new Date(21,2,2004);
 		
 		System.out.println(d1.hashCode());
 		System.out.println(d2.hashCode());
 		
 		if( d1.equals(d2))
 			System.out.println("D1 is Equal to d2!!");
 		else
 			System.out.println("D1 is not Equal to D2!!");	
 	}
}
