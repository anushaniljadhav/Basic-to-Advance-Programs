package collect;

import java.util.HashSet;
import java.util.Set;

public class HashmapEmp {

	public static void main(String[] args) {
		//System.out.println("Hashset with the object");
		Set<Employee> al = new HashSet();
		al.add(new Employee(12,"Java"));
		al.add(new Employee(13,"Testing"));
		al.add(new Employee(12,"Java"));
		al.add(new Employee(15,"Senior"));
		al.add(new Employee(17,"Jr"));
		//System.out.println(al);
		
		//System.out.println("Hashset with the object");
		Set<Integer> Hs = new HashSet();
		System.out.println("Hashset with the 1 Data Type");
		Hs.add((12));
		Hs.add((13));
		Hs.add(12);
		Hs.add(15);
		Hs.add(17);
		System.out.println(Hs);
	}
}
