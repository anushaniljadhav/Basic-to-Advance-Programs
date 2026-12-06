package sept23;

public class Parent {
	
	int Id ;
	String Surname;
	Double salary;
	
	Parent()
	{
		System.out.println("default constructor parent class");
	}
	
	public Parent(int id, String Surname, Double salary) {
		
		this.Id = id;
		this.Surname = Surname;
		this.salary = salary;
		System.out.println("parameterize constructor called");
	}
	
	void parentPrint()
	{
		System.out.println("method in parent class");
	}
}
