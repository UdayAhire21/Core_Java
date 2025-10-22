package Lab_Exercise_1;

public class Date {

	int day, month, year;
	
	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	public String toString() {
		return "Date: "+day+"/"+month+"/"+year;
	}
}
