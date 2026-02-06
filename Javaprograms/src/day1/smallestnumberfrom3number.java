package day1;

public class smallestnumberfrom3number {

	public static void main(String[] args) {
		int a, b, c;
		a=20;
		b=40;
		c=10;
		if (a<=b && b<=a) {
			System.out.println("The smallest number is " +a);
		}
			else if (a<=c && b<=c) {
				System.out.println("The smallest number is" +b);
			}
			else
				System.out.println("The smallest number is"+c);
		}
	
	}


