package Feb11javaPractice;

import java.util.Arrays;

public class Anagramprogram {

	public static void main(String[] args) {

		String s1="listen";
		String s2="silent";
		
		//String s1="test";
		//String s2="best";
		
       //Step1- remove spaces and convert to the lower case
		s1= s1.replaceAll("\\s1", "").toLowerCase();
		s2= s2.replaceAll("\\s2", "").toLowerCase();
		
		//check length
		if(s1.length()!=s2.length()) {
			System.out.println("Element is not anagram");
		}
		
		//convert to char array
		char[]a1=s1.toCharArray();
		char[]a2=s2.toCharArray();
		
		//sort array
		Arrays.sort(a1);
		Arrays.sort(a2);
		
		//compare equality
		if(Arrays.equals(a1, a2)) {
			System.out.println("Elements are anagram");
		}
		else {
			System.out.println("Elements are not anagram");
		}
		
		
		
		}

}
