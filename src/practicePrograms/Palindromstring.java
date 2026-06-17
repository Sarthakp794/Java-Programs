package practicePrograms;

import java.util.Scanner;

public class Palindromstring {

	public static void main(String[] args) {
		      Scanner sc = new Scanner(System.in); 
		      System.out.print("Enter a string: "); 
		      String str = sc.nextLine();  
		      String rev = ""; 
		      for (int i =str.length()-1; i >=0; i--) { 
		          
		           rev = rev + str.charAt(i); 
		        } 
		System.out.println("Reversed String is : " + rev); 
		{
			
			if(rev.contentEquals(str)) {
				System.out.println("String is palindrom");
			}else
			{
				System.out.println("String is not palindrom");
			}
		}
		 
	}
}
