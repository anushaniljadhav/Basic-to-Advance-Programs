package oct31;

import java.util.HashSet;

public class RevisionSet {

	public static void main(String[] args) {
		
		HashSet<Integer> hs = new HashSet<Integer>();
		hs.add(11);
		hs.add(12);
		hs.add(11);
		hs.add(12);
		hs.add(22);
		hs.add(39);
		System.out.println(hs.size());
	}
}
