package Array;

public class objectarray {

	public static void main(String[] args) {

		//it is used to store different types of data
		//it is heterogenious in nature
		// object x is data type which includes all data types
		/*int i=10;
		double d =10.7;
		char c= 'A';
		boolean b = true;*/
		
		
		Object a[]= {10, 10.7, 'A', true,};
		for (Object x:a) {
			System.out.println(x);
		}
	}

}
