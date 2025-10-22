package Lab_Exercise_17;

public class StringDemo {
	
	public static void main(String args[]) {
	
	String str = "Hello World!!";
	
	StringBuffer sb = new StringBuffer(str);
	sb.reverse();
	
	System.out.println("The string before :"+str);
	System.out.println("The string after :"+sb.toString());
	
	}
	
}
