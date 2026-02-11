package Feb8javapractice;

public class seperatenofromstring {
// seperate the digits and letters from string 
	public static void main(String[] args) {

		String s= "hfiuhe6$hekd^vbkr945#79dwk3*64634";
		char z;
		String digits="";
		String letters="";
		String specialchar="";
		
		//seperate the digits and letteres
		//for loop for entire digit and letters
		for(int i=0; i<s.length();i++) {
			z=s.charAt(i);
			if(Character.isDigit(z)) {
				digits +=z;
			}
			else if(Character.isAlphabetic(z)) {
				letters +=z;
			}
			else {
				specialchar= specialchar + z;
			}
			
		}
		System.out.println("Digits are...");
		//for loop for digits
		for(int x=0; x<digits.length(); x++) {
			System.out.println(digits.charAt(x));
			
		}
		System.out.println("characters are...");
		//for loop for letters
		for(int y=0; y<letters.length(); y++) {
			System.out.println(letters.charAt(y));
		}
		System.out.println("Special characters are....");
		for (int a=0; a<specialchar.length(); a++) {
			System.out.println(specialchar.charAt(a));
		}
	}
	}
