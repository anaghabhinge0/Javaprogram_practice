package Loopingstatements;

public class countevenodddigitusingloop {

	public static void main(String[] args) {
 int i=2457986, evencount=0, oddcount=0;
 while(i>0) {
	int reminder=i%10;
	 if(reminder%2==0) {
	 evencount++;
	 
 }else
  {
	 oddcount++;
 }
 i=i/10;
 }
 System.out.println(+evencount);
 System.out.println(+oddcount);
	
	}
}


