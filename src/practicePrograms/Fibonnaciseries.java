package practicePrograms;

import java.util.Scanner;

public class Fibonnaciseries {
	
	public static void main(String [] args) {
		try (Scanner Sc = new Scanner(System.in)) {
			System.out.println("enter the number of terms:  ");
			int num= Sc.nextInt();
			int first=0; 
			int Second=1;
			int next;
			 for(int i=0; i<=num;i++) {
				 next=first+Second;
			
				first=Second;
				Second=next;
			     
			     System.out.println(next);
				 
			 }
		}
	}

}
