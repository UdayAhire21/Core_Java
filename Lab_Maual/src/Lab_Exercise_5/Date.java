package Lab_Exercise_5;

public class Date {

	int day, month, year;
	
	public Date() {
		day = 1;
		month = 1;
		year = 2000;
	}
	
	public Date(int day,int month) {
		this(day,month,2000);
	}
	
	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}
	
	public String tostring() {
		return "Date :"+day+"/"+month+"/"+year;
	}
}
