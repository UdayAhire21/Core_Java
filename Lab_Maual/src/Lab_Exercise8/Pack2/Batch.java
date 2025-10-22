package Lab_Exercise8.Pack2;

public class Batch {
	public String batchname;
	public String batchno;
	public int batchstrength;
	public int classroom;
	
	public Batch() {
		batchname = "IT-2025";
		batchno = "It4042";
		batchstrength = 67;
		classroom = 324;
	}
	
	public void display() {
		System.out.println("Batch Name :"+batchname);
		System.out.println("Batch No :"+batchno);
		System.out.println("Batch Strength :"+batchstrength);
		System.out.println("ClassRoom No :"+classroom);
	}
}
