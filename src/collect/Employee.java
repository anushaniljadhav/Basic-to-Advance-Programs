package collect;

public class Employee {
	int EmpExp;
	String Department;
	
	public Employee() {

	}
	
	public Employee(int exp ,String Dept) {

		this.EmpExp = exp;
		this.Department=Dept;
	}
	@Override
	public String toString() {
		return "Employee [EmpExp=" + EmpExp + ", Department=" + Department + "]"+"\n";
	}
}