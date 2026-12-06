package collect;

import java.util.ArrayList;

public class Arraylist {
	public static void main(String[] args) {
		int a=10;
		ArrayList al = new ArrayList();
		al.add("java");
		al.add(a);
		al.add(77.77);
		al.add(77.7f);
		al.add(true);
		System.out.println(al);
		
		for (Object i : al) {
			System.out.println(i);
		}
		
		
	}
}