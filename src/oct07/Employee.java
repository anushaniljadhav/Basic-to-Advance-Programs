package oct07;

public class Employee extends Manager{

  void instruction()
  {
	  super.instruction();
	  System.out.println("insruction from Employee");
  }
	
	public static void main(String[] args) {
	Employee e = new Employee();
	e.instruction();
	e.rules();
	}
	
}
