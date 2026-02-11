package Feb11javaPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class FindDuplicateFromArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> list =new ArrayList<>(Arrays.asList(1,5,4,3,8,7,2, 1,4,6));
		//Sorting array using collections.sort
		Collections.sort(list);
		//using hashset because it doesnot allow duplicate numbers
		HashSet<Integer> set = new HashSet<>();
		
		//printing set after removing duplicates
		//System.out.println(list);
		//for finding the duplicates
		for(int n:list) {
			
			//if add() gets true then we get repeated number is number is already exists
			if(!set.add(n)) {
				System.out.println(n);
			}
		}
	}

}
