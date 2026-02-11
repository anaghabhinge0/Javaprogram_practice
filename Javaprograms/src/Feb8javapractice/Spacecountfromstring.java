package Feb8javapractice;

public class Spacecountfromstring {

	public static void main(String[] args) {

		String s = "java is programming";
		int spacecount =0;
		
		for(int i=0; i<s.length(); i++) {
			if(s.charAt(i)==' ') {
				spacecount++;
			}
		}
		System.out.println(spacecount);
	}

}
