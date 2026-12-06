package sept21;

public class StudentTable {
 
	int age;
	StudentTable()
	{
		age = 10;
	}
	
	void display()
	{
		System.out.println("student age "+age);
	}
	
	public static void main(String[] args) {
		StudentTable s = new StudentTable();
		s.display();
	}
}
