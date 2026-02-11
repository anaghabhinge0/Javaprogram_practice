package Feb9javapractice;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map.Entry;

public class nonrepeatingcharactertostring {

	public static void main(String[] args) {

		String s ="Selenium";
		LinkedHashMap<Character, Integer>Map= new LinkedHashMap<>();
		
		//Count frequency
		for (char c: s.toCharArray()) {
			Map.put(c, Map.getOrDefault(c,0)+1);
		}
		//find first non repeating 
		for(Entry<Character, Integer> entry: Map.entrySet()) {
			if (entry.getValue()==1) {
				System.out.println(entry.getKey());
				break;
			}
		}
		
	}

}
