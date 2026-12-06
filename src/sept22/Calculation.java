package sept22;

public class Calculation {
	
	static {//static block
		System.out.println("hello from the static method");//1
	}
	
	Calculation()
	{
		System.out.println("constructor called");//2
	}
	
	Calculation(String str)
	{
		System.out.println(str+"constructor called");//5
	}
	
	void display()
	{
		System.out.println("display method called");//3
	}
	
	public static void main(String[] args) {
		Calculation c = new Calculation();
		Calculation calc = new Calculation("parameterize");	
		c.display();
		calc.display();
		System.out.println("main method run");//4
	}
}
