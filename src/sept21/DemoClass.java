package sept21;

public class DemoClass {

	DemoClass()// no args constructor
	{
		System.out.println("from method");
	}
	void Demo()
	{
		System.out.println("hello display method");//3
	}
	
	public static void main(String[] args) {// starting point
		DemoClass dd = new DemoClass();//object creation
		dd.Demo();// call method
		System.out.println("from main method");
	}
}