package practicePrograms;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int [] arr= {12,-9,13,17,9,23};
       System.out.print("Original array is:  ");
       for(int i=0;i<arr.length;i++) {
    	   System.out.print(arr[i]+ " ");
       }
       int temp = 0;
       for(int i=0;i<arr.length;i++) {
    	   for(int j=i+1;j<arr.length;j++) {
    		   if(arr[j]<arr[i]) {
    			   temp=arr[i];
    			   arr[i]=arr[j];
    			   arr[j]=temp;
    		   }
    	   }
       }
		
       System.out.print("\nSorted array is:  ");
       for(int i=0;i<arr.length;i++) {
    	   System.out.print(arr[i]+ " ");
	}
	}
}
