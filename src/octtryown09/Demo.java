package octtryown09;

public class Demo {

	static {
		System.out.println("static Demo");
	}
	
	Demo()
	{
		System.out.println("Constructor Demo");
	}
	
	public static void main(String[] args) {
		A aa = new A();
		aa.m1();
	}
	
}
