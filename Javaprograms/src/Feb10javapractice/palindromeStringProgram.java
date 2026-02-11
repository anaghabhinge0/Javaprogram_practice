package Feb10javapractice;

public class palindromeStringProgram {

	public static void main(String[] args) {
         String s="MADAM";
         String rev=new StringBuilder(s).reverse().toString();

      /* for(int i=s.length()-1; i>=0; i--) {
	    rev= rev+s.charAt(i);
            }
           if(s.equals(rev)) {
              	System.out.println("String is palindrom");
           }else {
	          System.out.println("String is not palindrom");
}*/
         System.out.println(rev);
         if(s.equals(rev)) {
        	 System.out.println("String is palindrome");
         }
         else {
        	 System.out.println("String is not palindrome");
         }


	}

}
