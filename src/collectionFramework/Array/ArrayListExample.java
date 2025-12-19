package collectionFramework.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// syntax
		ArrayList<Integer> list = new ArrayList<>(10);
		
//		list.add(67);
//		list.add(10);
//		list.add(12);
//		list.add(134);
//		list.add(151);
//		list.add(1643);
//		list.add(67);
//		list.add(10);
//		list.add(12);
//		list.add(134);
//		list.add(151);
//		list.add(1643);
		
		
//		System.out.println(list.contains(6712312));
		
//		System.out.println(list.set(0, 99));
//		
//		System.out.println(list.remove(2));
		
		// input using for loop
		for(int i = 0; i < 5; i++) {
			list.add(sc.nextInt());
		}
		
		// output using for loop
		for(int j = 0; j < 5; j++) {
			System.out.println(list.get(j));  // pass index here, list[index] syntax will not work here
		}
		
		
		System.out.println(list);
	}

}
