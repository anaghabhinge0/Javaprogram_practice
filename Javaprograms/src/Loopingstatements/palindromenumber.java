package Loopingstatements;

public class palindromenumber {

	public static void main(String[] args) {
        int i=121, reversed=0;
        int originali=i;
        while(i!=0) {
        	int reminder = i%10;
        	reversed= reversed* 10 +reminder;
        	i/=10;
        	}
    	//System.out.println(reversed);
    	if(originali==reversed) {
    		System.out.println("number is palindrome  " +reversed);
    	}
    	else {
    		System.out.println("number is not palindrome" +reversed);

	}

}
}
