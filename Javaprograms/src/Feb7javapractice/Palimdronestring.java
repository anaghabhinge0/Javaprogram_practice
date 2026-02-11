package Feb7javapractice;

public class Palimdronestring {

	public static void main(String[] args) {

		String s = "MADAM";
		String reverse = "";
		
		for (int i=s.length()-1; i>=0; i--) {
			reverse= reverse+s.charAt(i);
		}
		System.out.println("Reverse: " + reverse);
		if(s.equals(reverse)) {
			System.out.println("This is palindrome string");
			
		}else {
			System.out.println("This is not plaindrom string");
		}
	
	}

}
