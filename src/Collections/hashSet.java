package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class hashSet {
	
	//Set interface doesn't accept duplicate values; Elements may not be present in a sequential order
	//HashSet, LinkedHashSet permit single null value
	//TreeSet does not allow null
	//The primary goal of a HashSet is to ensure uniqueness
	//Example: Guest List at a party
	
	public static void main(String[] args) {
	
		ArrayList<String> a = new ArrayList<String>();
		HashSet<String> hs = new HashSet<String>();
	
		hs.add("UK");
		hs.add("India");
		hs.add("India");
		hs.add("Nepal");
		hs.add("USA");
		hs.add("Germany");
		System.out.println(hs.isEmpty());
		System.out.println(hs);
		hs.remove("India");
		hs.isEmpty();
		System.out.println(hs);
		System.out.println(hs.size());
		hs.add("India");
		System.out.println(hs);
		
		Iterator<String> hsi = hs.iterator();
		while(hsi.hasNext()) {
			System.out.println(hsi.next());
		}
	}
}
