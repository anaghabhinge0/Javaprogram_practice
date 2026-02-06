package Loopingstatements;

public class reversenumberforloop {

	public static void main(String[] args) {
		int i = 578038,reversed=0;
		for(; i!=0; i/=10) {
		int	reminder= i%10;
		reversed = reversed *10+reminder;
		
		}
		System.out.println("reversed number is =" +reversed);
		

	}
	

}
