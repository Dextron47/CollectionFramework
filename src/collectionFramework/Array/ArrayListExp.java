package collectionFramework.Array;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListExp{

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		
		System.out.println(list);
		
		list.add(89);  // this will add 89 at the end of the list
		
		list.add(2, 100);  // this will add 100 in the list at index position 2
		System.out.println(list);
		
		List<Integer> newList = new ArrayList<>();  // creating new array list
		newList.add(10);
		newList.add(20);
		
//		list.addAll(newList); // This will add all elements from the newList to the list
//		System.out.println(list);
//		
//		System.out.println(list.get(1));  // gets element from the list at index 1
//		
//		list.remove(1);   // This will remove element at index 1
//		System.out.println(list);
//		
//		list.remove(Integer.valueOf(100));
//		System.out.println(list); 
//		
		
		list.set(1, 1000);
		System.out.println(list);
		
		System.out.println(list.contains(100));
		
		for(int i = 0; i < list.size(); i++) {
			System.out.println("The element is " + list.get(i));
		}
		
		for(Integer num : list) {
			System.out.println("For each element is " + num);
		}
		
		Iterator<Integer> it = list.iterator();
		
		while(it.hasNext()) {
			System.out.println("iterator " + it.next());
		}
		
	}

}
