package day1;

public class nameofweek {

	public static void main(String[] args) {
	     String weekname = "friday" ;
		 
	     switch (weekname) 
	     {
	      case "sunday" : System.out.println("0"); break;
	      case "monday" : System.out.println("1"); break;
	      case "tuesday" : System.out.println("2"); break;
	      case "wensday" : System.out.println("3"); break;
	      case "thursday" : System.out.println("4"); break;
	      case "friday" : System.out.println("5"); break;
	      case "satday" : System.out.println("6"); break;
	     default : System.out.println("Invalid weekname");
	    	 
	     }

	}

}
