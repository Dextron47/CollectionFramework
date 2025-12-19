package collectionFramework.Array;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {

		int[] arr = new int[5];
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] =  sc.nextInt();
		}
	
//		reverse(arr);
		reverse2(arr);
		 
	}
	
	// this print only prints the array in reverse, it will not actually reverse the place of array elements
	static void reverse(int[] arr) {
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
	
	static void reverse2(int[] arr) {
		int start = 0;
		int end = arr.length - 1;
		
		while(start < end) {
			// swap
			int temp = arr[start];
	        arr[start] = arr[end];
	        arr[end] = temp;
			start++;
			end--;
		}
		
		for(int num : arr) {
			System.out.print(num + " ");
		}
	}

}
