package collect;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LInkedHashSetEmp {

	public static void main(String[] args) {
		/*
		 * Set<Employee> al = new LinkedHashSet<>(); al.add(new Employee(12,"Java"));
		 * al.add(new Employee(13,"Testing")); al.add(new Employee(12,"Java"));
		 * al.add(new Employee(15,"Senior")); al.add(new Employee(17,"Jr"));
		 * System.out.println(al);
		 */
		
		Set<Integer> Hs = new LinkedHashSet();
		System.out.println("Hashset with the 1 Data Type");
		Hs.add((12));
		Hs.add((13));
		Hs.add(12);
		Hs.add(15);
		Hs.add(17);
		System.out.println(Hs);
	}
}
