package Loopingstatements;

public class countnumbersusingloop {

	public static void main(String[] args) {
     long l=8767922805l, count=0;
     while(l!=0) {
    	 l/=10;
    	 ++count;
     }
	 System.out.println(count);

	}

}
