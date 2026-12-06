package nov05;

abstract class Abstract2
{
	void pratik()
	{
		System.out.println("Prathamesh");
	}
	
	abstract void rahul();
}
 abstract class Abstract1 {

	void displY()
	{
		System.out.println("hello");
	}
	abstract void aniket();
	
}

public class AbstractExample extends Abstract1
{
	public static void main(String[] args) {
		
		AbstractExample a = new AbstractExample();
		a.displY();
		
		//Abstract1 aa = new Abstract1();
		
	}

	@Override
	void aniket() {
		
	}
}
