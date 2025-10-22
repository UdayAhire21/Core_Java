package Lab_Exercise_10;

public class Date {
	int day,month,year;
	
	public Date() {
		day = 1;
		month = 1;
		year = 2000;
	}
	
	public Date(int day,int month,int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}
	
	public void DateDisplay() {
		System.out.println(day+"/"+month+"/"+year);
	}
}
