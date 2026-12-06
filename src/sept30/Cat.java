package sept30;

class Animal
{
	void sound()
	{
		System.out.println("animal sound");
	}
	void eat()
	{
		System.out.println("eat method call");
	}
}


public class Cat {

	public static void main(String[] args) {
		
		
		  Dog d = new Dog();//obj creation
		  d.sound(); 
		  d.eat();
		
		Animal aa = new Dog();//Upcasting 
		aa.sound();
		aa.eat();
	}
}
