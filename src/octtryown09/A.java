package octtryown09;

public class A {

	static {
		System.out.println("static A");
	}
	
	A()
	{
		System.out.println("Constructor parent");
	}
	
	void m1()
	{
		System.out.println("m1 called parent");
	}
}
