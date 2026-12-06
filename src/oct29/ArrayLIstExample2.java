package oct29;

import java.util.ArrayList;
import java.util.HashMap;

public class ArrayLIstExample2 {

	public static void main(String[] args) {
		
		ArrayList<ArrayList<Integer>> all =new  ArrayList();
		ArrayList<Integer> al= new ArrayList<Integer>();
		al.add(2);
		al.add(4);
		al.add(88);
		al.add(99);
		al.add(11);
		//System.out.println(al);
		
		
		
		
		
		
		
		
		ArrayList<Integer> al1= new ArrayList<Integer>();
		al1.add(2);
		al1.add(4);
		al1.add(88);
		al1.add(99);
		al1.add(11);
		//System.out.println(al);
		all.add(al);
		all.add(al1);
		System.out.println(all);
		
		ArrayList<Integer> alllll = new ArrayList<Integer>();
		int arr[] = {1,4,6,6,7,};
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		ArrayList<HashMap> al2= new ArrayList();
		
		HashMap<Integer, String> h = new HashMap<Integer, String>();
		h.put(1, "Aniket");
		h.put(12, "Madhura");
		h.put(19, "Radhika");
		h.put(65, "Divya");
		
		al2.add(h);
		System.out.println(al2);
		
	}
}
