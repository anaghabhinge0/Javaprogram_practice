package Feb7javapractice;

public class Palimdronenumber {

	public static void main(String[] args) {

		int n= 1221;
		int original = n;
		int rev=0;
		int rem;
		
		while(n!=0) {
			rem=n%10;
			rev= rev*10+rem;
			n=n/10;
			
		}System.out.println("reverse: " +rev);
		
		if(original==rev) {
			System.out.println("This number is palindrome: " +rev);
		}else {
			System.out.println("This is not palindrome: " +rev);
		}
	}
	

}
