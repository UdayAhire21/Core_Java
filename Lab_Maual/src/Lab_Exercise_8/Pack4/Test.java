package Lab_Exercise_8.Pack4;

import Lab_Exercise8.Pack2.Batch;
import Lab_Exercise_8.Pack1.student;
import Lab_Exercise_8.Pack3.Date;

public class Test {

	public static void main(String args[]) {
		
		student s = new student();
		s.display();
		
		Batch b = new Batch();
		b.display();
		
		Date d = new Date();
		Date.showDate();
	}
}