package Array;

public class singledimesional {

	public static void main(String[] args) {
 //Approach 1
		//int a[] = new int [6]; //declaring array 
		//add values into array
       // a[0]=100;
	//	a[1]=200;
		//a[2]=300;
		//a[3]=400;
		//a[4]=500;
		//a[5]=600;
		//add values into array
 
 //Approach2 is used when size is not fixed, this is dynamic in nature
		int a[]= {100, 200, 300, 400, 500}; //declaring array and add values into array
 System.out.println(a.length);//find the length of array
 System.out.println(a[4]);//read single array from array
 // read multiple values of array
 //Normal for loop
 /*for(int i=0; i<=a.length-1; i++) {
	 System.out.println(a[i]);}
 */
 //enhanced loop
 for(int x:a) {
	 System.out.println(x);
 }
 
	}

}
