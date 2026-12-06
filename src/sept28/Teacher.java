package sept28;

public class Teacher {
//parent class
	String name;
	int age;
	
	Teacher()// default constructor
	{
		System.out.println("teacher default constructor");
	}
	
	Teacher(int n)//parameter constructor
	{
		System.out.println("parameter constructor");
	}
	 void teaching()
	{
		System.out.println("teaching mwthod calling ");
	}
}
