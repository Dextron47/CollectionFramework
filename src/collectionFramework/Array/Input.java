package collectionFramework.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		
		int[] arr = new int[5];
		
		Scanner sc = new Scanner(System.in);
		
		arr[0] = 23;
		arr[1] = 45;
		arr[2] = 32;
		arr[3] = 99;
		arr[4] = 123;
		
		// {23, 45, 32, 99, 123}
		
//		System.out.println(arr[3]);
		
//		System.out.println(arr[5]);  // index out of bound error
		
		// input using for loop
//		for(int i = 0; i < arr.length; i++) {
//			arr[i] = sc.nextInt();
//		}
//		
//		// output using for loop 
//		for(int i = 0; i < arr.length; i++) {
//			System.out.print(arr[i] + " ");
//		}
//		System.out.println();
		// output using enhanced for loop
//		
//		for(int num : arr) {  // for every element in array, print the element
//			System.out.print(num + " ");  // here num represents elements of the array 
//		}
//		System.out.println();
//		
//		// output using toString() method
//		System.out.println(Arrays.toString(arr));
//		
		
		// Array of objects 
		String[] str = new String[4];
		
		// input
		for(int i = 0; i < str.length; i++) {
			str[i] = sc.next();
		}
		
		System.out.println(Arrays.toString(str));
		
		// modify
		str[1] = "sudhanshu";
		System.out.println(Arrays.toString(str));
		

	}

}
