package oct29;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class LinkedHashSetExample {

	public static void main(String[] args) {
		
		System.out.println("****Hashset Example*****");
		Set<Integer> hs = new HashSet<Integer>();
		 hs.add(10);
		 hs.add(20);
		 hs.add(50);
		 hs.add(10);
		 hs.add(90);
		 hs.add(10);
		 hs.add(10);
		 hs.add(null);
		 hs.add(null);
		 //System.out.println(hs.contains(10));
		 System.out.println(hs);
		
		 System.out.println();
		 System.out.println("****LinkedHashSet Example*****");
		 Set<Integer> lhs = new LinkedHashSet<Integer>();
		 lhs.add(10);
		 lhs.add(20);
		 lhs.add(50);
		 lhs.add(30);
		 lhs.add(90);
		 lhs.add(10);
		 lhs.add(10);
		 lhs.add(null);
		 lhs.add(null);
		 System.out.println(lhs);
		 
		 System.out.println();
		 System.out.println("****TreeSet Example*****");
		 Set<Integer> ts= new TreeSet();
		 ts.add(10);
		 ts.add(20);
		 ts.add(50);
		 ts.add(10);
		 ts.add(90);
		 ts.add(10);
		 ts.add(10);
		 System.out.println(ts);
	}
}
