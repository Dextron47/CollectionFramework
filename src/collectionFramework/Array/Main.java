package collectionFramework.Array;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) {
		
		
		int a = 19;
		
		// syntax 
		// datatype[] variable_name = new datatype[size]
		// store 5 roll numbers 
		int[] rollno = new int[5];
		// or diretly
		int[] rollnos2 = {1,2,3,4,5};
		System.out.println(rollnos2);   // prints reference address
		System.out.println(Arrays.toString(rollnos2));  // print array elements 
 
		System.out.println(rollno[1]);
		
		String[] arr = new String[5];
		System.out.println(arr[2]);
		
		
	}

}
