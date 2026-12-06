package sept23;

public class Student {
	
	String name;
	int age;
	Student(String name, int age)//aniket
	{
		this.name=name;//refer to the current object 
		this.age=age;
		System.out.println(this.name+" "+this.age);//1
	}
	void show()
	{
		this.display();
	}
	
	void display()
	{
		System.out.println("method display");//2
		getDetails();
		System.out.println("display called");//3 
	}
	
	void getDetails()
	{
		System.out.println("getDetails called");}// 3 
	
	public static void main(String[] args) {
		Student s = new Student("aniket",21);
		s.show();
		System.out.println("main method");
		s.getDetails();
		System.out.println("terminate");
		
		
		// write a java progam use the following : constructor , static method , static block, this keyword , method.
		// take 5 parameter and different data types
		
		
		
		//    f  = 22.2222   
		//    a  = 12.5663
		//      ch = "a"
	}
}
