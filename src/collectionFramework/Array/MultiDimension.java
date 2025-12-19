package collectionFramework.Array;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {

	public static void main(String[] args) {
		
		/*
		 *   1 2 3
		 *   4 5 6
		 *   7 8 9 
		 */
		
		Scanner sc = new Scanner(System.in);
		
		int[][] arr2 = new int[3][3];
		
		int[][] arr = {
				{1, 2, 3},  // 0th index
				{4, 5, 6},  // 1st index
				{7, 8, 9} // 2nd index - arr[2] = {7, 8, 9}
		};
//		
//		System.out.println(Arrays.toString(arr[2]));
//		System.out.println(arr[1][0]);
		
		// input
		for(int row = 0; row < arr2.length; row++) {
			for(int col = 0; col < arr2[row].length; col++) {
				arr2[row][col] = sc.nextInt();
			}
		}
		
		// output
		for(int row = 0; row < arr2.length; row++) {
			for(int col = 0; col < arr2[row].length; col++) {
				System.out.print(arr2[row][col] + " ");
			}
			System.out.println();
		}		
		
		// output using two string method
		for(int row = 0; row < arr2.length; row++) {
			System.out.println(Arrays.toString(arr[row]));
		}		
		
		// output using enhanced for loop
		for(int num[] : arr2) {
			System.out.println(Arrays.toString(num));
		}
		
		
		
		System.out.println(Arrays.toString(arr2[1]));

	}

}
