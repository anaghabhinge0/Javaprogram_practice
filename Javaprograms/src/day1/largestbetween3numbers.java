package day1;

public class largestbetween3numbers {

	public static void main(String[] args) {
		int a,b,c;
		a=10;
		b=20;
		c=30;
		if(a>=b && b>=a) {
			System.out.println("The largest number is" +a );
		}
		else if(a>=c && b>=c) {
			System.out.println("The largest number is" +b);
		}
		else
		System.out.println("The largest number is " +c);
	}

}
