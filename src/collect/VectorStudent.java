package collect;
import java.util.List;
import java.util.Vector;

public class VectorStudent {

	public static void main(String[] args) {
		System.out.println("***Vector***");
		List<Student> al = new Vector();
		al.add(new Student(12,"Java",77.77,true));
		al.add(new Student(12,"Java",7.79,true));
		al.add(new Student(12,"Java",54.70,false));
		al.add(new Student(12,"Java",47.57,true));
		al.add(new Student(12,"Java",91.90,false));
		//System.out.println(al);
		for (Student s : al) {
			System.out.println(s);
		}
	}
}
