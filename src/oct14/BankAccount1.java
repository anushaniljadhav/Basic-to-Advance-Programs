package oct14;

public class BankAccount1 {

	static void withdraw() throws Exception
	{
		int num1 = 3;
		int num2 = 0;
		System.out.println(num1/num2);
	}
	
	public static void main(String[] args) {
		
	try {
	  System.out.println("try will execute now");
	  withdraw();
	  //System.out.println("try will execute now");
			
	  } catch (Exception e) {
		System.out.println("print error");
	 }	
	}
}
