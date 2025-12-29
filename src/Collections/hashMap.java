package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class hashMap {
	
	public static void main(String[] args) {
		
		HashMap<Integer, String> hsm = new HashMap<Integer, String>();
		hsm.put(0, "test");
		hsm.put(1, "regression");
		hsm.put(42, "tester");
		hsm.put(3, "uAT");
		System.out.println(hsm.get(0));
		hsm.remove(1);
		System.out.println(hsm);
		
		Set<Map.Entry<Integer, String>> testset = hsm.entrySet();
		Iterator<Entry<Integer, String>> i = testset.iterator();
		while(i.hasNext()) {
			System.out.println(i.next().getKey());
		}
		
		//HashMap is not thread-safe and non-synchronous. HashTable is thread-safe and synchronized
		//HashMap allows multiple null values and one null key. HashTable does not allow null keys and null values
		//HasMap can be iterated with iterator, HashTable requires enumerator to be iterated
	}

}
