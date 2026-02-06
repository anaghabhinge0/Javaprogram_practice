package Loopingstatements;

public class reversenumber {

	public static void main(String[] args) {
	
		int i=1234, reversed=0;
	
		while(i!=0) {
			 int reminder= i%10;
			 reversed = reversed *10 + reminder;
			i/=10;
		}
		System.out.println(reversed);
	
	
	

	}

}
