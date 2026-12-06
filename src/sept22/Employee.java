package sept22;

public class Employee {
  
   static String team = "Developer";	
    int id;//1
	
   Employee(int ID)//no arg constructor //2
   {
	  id = ID;
   }
	
	void printEmployee()  
	{
	  System.out.println("Employee ID "+id+" and position "+team);// name will be display
	}
	
  public static void main(String[] args) {// main method 
   Employee e = new Employee(12);// no need to call default constructor it will automatically call
   Employee emp = new Employee(120);
   emp.printEmployee();
   Employee.team="testing";
    e.printEmployee();
	}
}
