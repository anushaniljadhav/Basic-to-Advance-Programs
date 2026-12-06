package sept28;

public class Student extends Teacher{

	//child class
	String name ;
	int age;
	
	Student()// default constructor
	{
	   super(10);//parameterize constructor called of parent
		System.out.println("student class constructor");
	}
	void learning()
	{
	 System.out.println("Learning method calling");	
	// System.out.println(super.name);//parent class calling 
	 System.out.println(this.name);//name 
	}
}
