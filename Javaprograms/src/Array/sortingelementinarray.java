package Array;

import java.util.Arrays;

public class sortingelementinarray {

	public static void main(String[] args) {
int a[]= {50,20,40,60,100};
/*Arrays.sort(a);

System.out.println(Arrays.toString(a));*/
	for(int i=0; i<=a.length-1; i++) {
		for (int j=0; j<=a.length-1; j++) {
			if(a[i]<a[j]) {// if used '<' then sorted in lower to higher 
				           // and '>' then sorted in higher to lower 
				int s=a[i];
				a[i]=a[j];
				a[j]= s;
			}
		}
	}
	 String sort = Arrays.toString(a);
	System.out.println(sort);
	}
	

}
