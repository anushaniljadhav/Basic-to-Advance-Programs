package oct29;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {

	public static void main(String[] args) {
		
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
	 System.out.println(hs);
	
	}
}
