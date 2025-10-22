package Lab_Exercise_11;

public class EnumTest {

	public static void main(String args[]) {
		
		for(Day day : Day.values()) {
			System.out.println(day.getValues()+" "+day);
		}
	}
}
