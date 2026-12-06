package collect;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class ArraylistString {

	public static void main(String[] args) {
		System.out.println("*****ArrayList*****");
		ArrayList<String> al = new ArrayList<>();
		al.add("Anush");
		al.add("Java");
		al.add("Rajesh");
		al.add(null);
		//System.out.println(al);
		
		
		//in this case we use the hashset
		// to not print the duplicate str.
		//does not follow the order.
		System.out.println("*****HashSet*****");
		System.out.println("select city ");
		HashSet<String> als = new HashSet<>();
		als.add("Nashik");
		als.add("Pune");
		als.add("ambernath");
		als.add("Mumbai");
		als.add("Pune");
		als.add("Nashik");
		als.add(null);
		als.add(null);
		//System.out.println(als);
		for (String str : als) {
			System.out.println(str);
		}
		
		System.out.println("*****TreeSet*****");
		//tree set when we use if we want to
		//print it in the ascending order
		//and it does not allow the null values
		//and it follows the case sensitive
		//unique + sorted(ascending order)
		TreeSet<String> ts = new TreeSet<>();
		ts.add("Nashik");
		ts.add("Pune");
		ts.add("Ambernath");
		ts.add("Mumbai");
		ts.add("Pune");
		ts.add("Nashik");
		//ts.add(null);
		//System.out.println(als);
		for (String str : ts) {
			System.out.println(str);
		}
		
		//linkedhashset first come first serve
		//and it follows the insertion order
		System.out.println("*****LinkedHashSet*****");
		LinkedHashSet<String> lhs = new LinkedHashSet<>();
		lhs.add("Nashik");
		lhs.add("Pune");
		lhs.add("Ambernath");
		lhs.add("Mumbai");
		lhs.add("Pune");
		lhs.add("Nashik");
		//ts.add(null);
		//System.out.println(als);
		for (String str : lhs) {
			System.out.println(str);
		}
	}
}
