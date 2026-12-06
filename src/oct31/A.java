package oct31;

public class A {
	
	static {
		System.out.println("A called static");
	}//2     //1
	
	A()
	{
		System.out.println("default A");
	}//5
	
	void show()
	{
		System.out.println("method in A");
	}//7
}