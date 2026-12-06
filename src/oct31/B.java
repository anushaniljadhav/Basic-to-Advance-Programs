package oct31;

public class B extends A {
	
	static {
		System.out.println("B called static");
	}//1 b  //2
	
	B()
	{
		System.out.println("default b");
	}//4
	
	void show()
	{
		
		System.out.println("method in b");//
		super.show();
	}//.6
	
	public static void main(String[] args) {
		
		System.out.println("welcome");//3
		B b = new B();
		b.show();
	}

}