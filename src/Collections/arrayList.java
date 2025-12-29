package Collections;

import java.util.ArrayList;

public class arrayList {
	
	public static void main(String[] args) {

//Arrays:
		//In Arrays, the size of the array is fixed. In ArrayLists, the size is dynamic, can add or remove and manipulate elements
		//Object arrays (Integer[], String[]) can hold null values, but primitive arrays (int[], boolean[], double[]) cannot
		int[] a = {1,2,3,4,5};
		//int[] a = new int[5];		//Alternative way of defining an array
		Integer[] a1 = {1, null, 2,3, 4, 5};	//This is wrapper class over int[]
		String[] a2 = {"test", null, "tester"};
		Object[] a3 = {"regression", null, 1, 2,3};
		System.out.println(a.length);
		for(int i=0; i<a.length; i++) {
			a[i] = a[i]+1;
		}
		for(int i=0; i<a.length; i++) {
			System.out.println(a[i]);
		}
		
		
//ArrayList Example below:
		//Access, insert, remove any value in any index which is not possible with arrays
		//Arraylist is considered where Indexing is important cannot be negotiated
		//Example: Grocery Shopping List
		ArrayList<String> b = new ArrayList<String>();
		
		//Add elements to list
		b.add("Aditya");
		b.add("Java");
		b.add("Java");
		System.out.println(b);
		
		b.add(0, "Kiran");
		System.out.println(b);
		
		System.out.println(b.get(2));
		System.out.println(b.contains("testing"));
		System.out.println(b.contains("Java"));
		
		System.out.println(b.indexOf("Aditya"));
		System.out.println(b.isEmpty());
		System.out.println(b.size());				//In Arrays, this is length, see above
		
		//Remove elements in a list
		b.remove(1);
		System.out.println(b);
		b.remove("Java");
		System.out.println(b);
		b.set(1, "test");
		System.out.println(b);
		b.add(2, null);
		System.out.println(b);
		System.out.println(b.get(2));
		b.removeAll(b);
		System.out.println(b);
		
	}

}
