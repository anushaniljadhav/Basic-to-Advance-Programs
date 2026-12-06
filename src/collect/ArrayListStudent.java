package collect;

import java.util.ArrayList;
import java.util.List;

public class ArrayListStudent {

	public static void main(String[] args) {
		System.out.println("***ArrayList***");
		List<Student> al = new ArrayList();
		al.add(new Student(12,"Java",77.77,true));
		al.add(new Student(12,"Java",7.79,true));
		al.add(new Student(12,"Java",54.70,false));
		al.add(new Student(12,"Java",47.57,true));
		al.add(new Student(12,"Java",91.90,false));
		//System.out.println(al);
		for (Student s : al) {
			//System.out.println(s);
		}
		
		List<Integer> all = new ArrayList();
		all.add(null);
		all.add(55);
		System.out.println(all);
	}
}
