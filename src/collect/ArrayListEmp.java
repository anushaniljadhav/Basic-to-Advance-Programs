package collect;

import java.util.ArrayList;

public class ArrayListEmp {

	public static void main(String[] args) {
		
		ArrayList<Employee> al = new ArrayList();
		al.add(new Employee(2,"Java"));
		al.add(new Employee(3,"Testing"));
		al.add(new Employee(4,"Dev"));
		al.add(new Employee(5,"Senior"));
		al.add(new Employee(7,"Jr"));
		System.out.println(al);
	}
}
