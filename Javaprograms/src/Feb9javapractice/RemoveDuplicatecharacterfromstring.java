package Feb9javapractice;

import java.util.LinkedHashSet;

public class RemoveDuplicatecharacterfromstring {

	public static void main(String[] args) {

		String s= "selenium";
		LinkedHashSet<Character>Set=new LinkedHashSet<>();
		for(char c: s.toCharArray()) {
			Set.add(c);
		}
		StringBuilder result = new StringBuilder();
		for(char c: Set) {
			result.append(c);
		}
		System.out.println(result.toString());
	}

}
