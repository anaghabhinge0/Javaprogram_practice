package Array;

public class evenoddnumberusingarray {

	public static void main(String[] args) {
		int counteven=0, countodd=0;
 int a[]= {1,2,3,5,6,7,8};
 for (int i=0;i<=a.length-1;i++) {
	 if(a[i]%2==0) {
		 counteven++;
	 }

	 else {
		 countodd++;
	 }
	 
	 
 }
 System.out.println("Even " +counteven);
 System.out.println("Odd " +countodd);


	}

}
