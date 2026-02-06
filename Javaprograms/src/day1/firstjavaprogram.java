package day1;

public class firstjavaprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 float first = 1.34f , second = 1.89f;
		 System.out.println("before swapping");
		 System.out.println("first number ="  +first);
		 System.out.println("second number ="  +second);
		 
		 first = first-second;
		 second= first+second;
		 first= second-first;
		 System.out.println("After swapping");
		 System.out.println("first number ="  +first);
		 System.out.println("second number ="  +second);
	}

}
