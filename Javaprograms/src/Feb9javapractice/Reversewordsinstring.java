package Feb9javapractice;

public class Reversewordsinstring {

	public static void main(String[] args) {

		String s = "I Love Selenium";
//split sentence into words
		String[] words = s.split(" ");
		
		//created stringbuilder 
		// used to build final string efficiently
		StringBuilder result = new StringBuilder();

		//loop from last word to first
		for (int i = words.length - 1; i >= 0; i--) {
			
			//append words in reverse order
		    result.append(words[i]).append(" ");
		}

		System.out.println(result.toString().trim());
	}

}
