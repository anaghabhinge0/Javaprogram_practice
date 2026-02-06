package Array;

public class twodimensionalarray {

	public static void main(String[] args) {
 int a[][]= {{100,200},{300,400},{500,600},{700,800}};//declaring array and addig values in array
 System.out.println(+a.length);
 //System.out.println(+a[3].length);
 //Normal for loop
 /*for(int r=0; r<=a.length-1; r++) {
	for(int c=0;c<=a[r].length-1; c++) {
		System.out.print(a[r][c]+ "  ");

	}

 }*/

 //enhanced for loop
 for(int x[]: a) {
	 for(int i:x) {
		 System.out.println(i+ " ");
	 }
 }
 
	}

}
