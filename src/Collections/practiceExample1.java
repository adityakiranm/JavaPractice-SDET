package Collections;

import java.util.ArrayList;

public class practiceExample1 {
	
	public static void main(String[] args) {
		
		int a[] = {4, 5, 5, 5, 4, 6, 6, 9, 4};
		
		//Count the occurrence of each element in the above array and print the output as: 4 - 3; 5 - 3; 6 - 2; 9 - 1
		
		ArrayList<Integer> arrlist = new ArrayList<Integer>();
		
		for(int i = 0; i < a.length; i++) {
			if(arrlist.isEmpty() || !arrlist.contains(a[i])) {
				arrlist.add(a[i]);
			} else if(arrlist.contains(a[i])) {
				continue;
			}
			
			int k = 1;
			for(int j = i+1; j < a.length; j++) {
				if(a[j] == a[i]) {
					k++;
				}
			}	
			System.out.println(a[i] + " has occurred in the array for " + k + " times");
		}
	}

}
