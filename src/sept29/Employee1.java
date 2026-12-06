package sept29;

public class Employee1 extends Employee {
	
	Employee1()
	{
		System.out.println("child default");
	}
	
	public static void main(String[] args) {
		Employee e = new Employee(20);
		Employee emp = new Employee();
	}
}