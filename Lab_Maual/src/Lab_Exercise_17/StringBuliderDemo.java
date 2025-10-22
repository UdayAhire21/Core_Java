package Lab_Exercise_17;

public class StringBuliderDemo {

	public static void main(String args[]) {
		String str = "Java ";
		
		StringBuilder sb = new StringBuilder(str);
		
		sb.append("Programming");
		System.out.println("After Append :"+sb);
		
		sb.insert(4, " is ");
		System.out.println("After insert :"+sb);
		
		sb.replace( 5, 7, "Was");
		System.out.println("After Replace :"+sb);
		
		sb.delete(5, 9);
		System.out.println("After Delete :"+sb);
		
		sb.reverse();
		System.out.println("After reverse :"+sb);
		
		System.out.println(sb.capacity());
		
		System.out.println(sb.length());
	}
}
