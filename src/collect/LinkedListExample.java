package collect;

import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {

	public static void main(String[] args) {
		System.out.println("***linkedlist***");
		List<Employee> al = new LinkedList();
		al.add(new Employee(12,"Java"));
		al.add(new Employee(13,"Testing"));
		al.add(new Employee(14,"Dev"));
		al.add(new Employee(15,"Senior"));
		al.add(new Employee(17,"Jr"));
		//System.out.println(al);
		
		List<Integer> all = new LinkedList();
		all.add(null);
		all.add(55);
		System.out.println(all);
	}
}
