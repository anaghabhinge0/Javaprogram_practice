package Feb7javapractice;

public class Countcharacterinstring {

	public static void main(String[] args) {

		String s= "Java is Programming language";
		int count=0;
		for(int i=0; i<s.length()-1; i++) {
			count++;
		}
		System.out.println(count);
	}

}
