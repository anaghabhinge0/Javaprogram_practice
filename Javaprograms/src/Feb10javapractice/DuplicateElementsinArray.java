package Feb10javapractice;
import java.util.HashSet;

public class DuplicateElementsinArray {

	public static void main(String[] args) {

		int[] arr= {1,2,2,4,3,5,3};
		
		//create hashset because it does not allow dupplicates
		HashSet<Integer> Set= new HashSet<>();
		HashSet<Integer> duplicates= new HashSet<>();

		//for each loop through array
		for(int n:arr) {
			//try to add element in hashset
			if(!Set.add(n)) {
				duplicates.add(n);
			}
		}
		System.out.println(duplicates);
	}

}
