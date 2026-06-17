package practicePrograms;

import java.util.*;


public class Test1 {
	public static void main(String[] args) {
		
		int[] arr= {1,2,3,4,2,3,5,8,9};
		
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1; j<arr.length;j++) {
				for (int k=arr.length-1;k>j;k--) {
					System.out.println(arr[k]);
				if(arr[i]==arr[j]) {
					System.out.println("duplicate element is: "+arr[i]);
	
			}
		}
	}
	
}
	}
}