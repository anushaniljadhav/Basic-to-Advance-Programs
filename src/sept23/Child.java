package sept23;

public class Child extends Parent {

	String name;
	
	Child(String name)
	{
		this.name = name;
	}
	
	void display()
	{
		Parent p = new Parent(1,"Jadhav",45000.454);
		System.out.println(p.Id);
		System.out.println(name);
	}
}
