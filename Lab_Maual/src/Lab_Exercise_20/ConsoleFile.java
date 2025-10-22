//package Lab_Exercise_19;
//
//import java.io.*;
//import java.util.Scanner;
//
//public class ConsoleFile {
//
//	public static void main(String args[]) {
//		
//		ConsoleFile file1 = new ConsoleFile("file1.txt");
//		
//		if(file1.exists()) {
//			System.out.println("File Exists");
//			System.out.println("File Name :"+file1.getName());
//			System.out.println("Absolute Path :"+filegetAbsolutePath());
//			System.out.println("Writable: " + file1.canWrite());
//            System.out.println("Readable: " + file1.canRead());
//            System.out.println("File Size: " + file1.length() + " bytes");
//		} else {
//			System.out.println("Fileis not exist");
//		}
//		
//		try {
//			Scanner sc = new Scanner(System.in);
//			System.out.println("Enter txt to write into console.txt");
//			String data = sc.nextLine();
//			
//			FileWriter writer = new FileWriter("console.txt");
//			writer.write(data);
//			writer.close();
//			
//			System.out.println("Data written to console.txt sucessfully!!");
//			sc.close();
//		} catch (IOException e){
//			
//			System.out.println("An Error While Writing to the file.");
//			e.printStackTrace();
//		}
//	}
//}
package Lab_Exercise_20;


