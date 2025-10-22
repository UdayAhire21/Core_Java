package Lab_Exercise_19;

public class WrapperDemo {
	
	public static void main(String args[]) {
		 Integer intobj = Integer.valueOf(45);
		 Double doubleobj = Double.valueOf(23.45);
		 Character charobj = Character.valueOf('A');
		 
		 System.out.println("Int :" + intobj);
		 System.out.println(doubleobj);
		 System.out.println(charobj);
		 
		 System.out.println(Integer.max(10, 20));
		 System.out.println(Integer.min(23, 56));
		 System.out.println(Integer.compare(10, 23));
		 System.out.println(Character.isAlphabetic('r'));
		 System.out.println(Character.isDigit('9'));
	
	
		 int x = 51;
		 Integer Boxing = x;
		 System.out.println(Boxing);
		 
		 int unbox = Boxing;
		 System.out.println(unbox); //unboxing
	}
}
