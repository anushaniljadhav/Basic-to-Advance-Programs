package collect;

import java.util.List;
import java.util.Vector;

public class Vectoreg {

	public static void main(String[] args) {
		List<Employee> al = new Vector();
		al.add(new Employee(12,"Java"));
		al.add(new Employee(13,"Testing"));
		al.add(new Employee(14,"Dev"));
		al.add(new Employee(15,"Senior"));
		al.add(new Employee(17,"Jr"));
		System.out.println(al);
	}
}
