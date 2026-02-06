package Array;

public class largestnumberinarray {

	public static void main(String[] args) {
 int a[]= {20,10,4,89,36};
 int largest = a[0];
 for (int i=0; i<=a.length-1;i++) {
	 if(a[i]>largest) {
		 largest=a[i];
		 
	 }
 }
 System.out.println(+largest);
	}

}
