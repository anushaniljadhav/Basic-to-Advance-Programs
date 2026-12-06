package sept21;

public class Empployee {
  
	static String college = "MET";
	String name ;
	
	  Empployee()//no arg constructor
	{
		name ="Rahul";//initialize value
	}
	
	void printEmployee()  
	{
		System.out.println("enployee name "+name);// name will be display
	}
	
	public static void main(String[] args) {// main method 
		Empployee e = new Empployee();// no need to call constructor
		e.printEmployee();	
	}
}
