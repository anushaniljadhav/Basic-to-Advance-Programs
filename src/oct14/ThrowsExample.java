package oct14;

public class ThrowsExample {

	public static void main(String[] args) {
		
		//checked Exception
		System.out.println("***** voting card Eligibility***");
		int age =16;
		if(age < 18)
		{
			//System.out.println("you are not eligible");
			throw new IllegalArgumentException("you are not eligible to voting ");
		}
		System.out.println("this will always print");
	}
}
