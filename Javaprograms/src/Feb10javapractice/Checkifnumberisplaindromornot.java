package Feb10javapractice;

public class Checkifnumberisplaindromornot {

	public static void main(String[] args) {

		int n= 123;
		int s=n;
		int rev=0;
		int rem;
		
		while(n!=0) {
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		
		}
		System.out.println(rev);
		if(s==rev) {
			System.out.println("Number is palindrome");
		}else {
			System.out.println("Number is not palindrome");

		}
	}

}
