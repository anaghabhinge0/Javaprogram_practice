package Array;

public class smallestnumberinarray {

	public static void main(String[] args) {
int a[]= {6789, 65,4,1,903};
int smallest = a[0];
for (int i=0; i<=a.length-1;i++) {
	if (a[i]<smallest) {
		smallest=a[i];
	}
}
System.out.println(+smallest);
	}

}
