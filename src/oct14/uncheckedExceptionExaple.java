package oct14;

public class uncheckedExceptionExaple {

	public static void main(String[] args) {
		try {
		//uncheckedException
		int age = 19;
		if(age < 18)
		{
			//System.out.println("you are not eligible");
			throw new Exception("you are not eligible to voting ");
		}
		System.out.println("this will always print");
		}catch(Exception e)
		{
			//System.out.println("error");
		}
	}
	
	

}
