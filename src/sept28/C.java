package sept28;

public class C extends B{

   C()
	{
	   super("raj");
		System.out.println("A class called");
	}
	
	public static void main(String[] args) {
		C c = new C();
		c.get();
	}
}
