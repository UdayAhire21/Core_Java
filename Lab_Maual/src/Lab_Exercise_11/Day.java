package Lab_Exercise_11;

public enum Day {
	SUNDAY(0),
	MONDAY(1),
	TUESDAY(2),
	WEDNESDAY(3),
	THURSDAY(4),
	FRIDAY(5),
	SATURDAY(6);
	
	private final int value;
	
	Day(int value) {
		this.value = value;
	}
	
	public int getValues() {
		return value;
		
	}
}
