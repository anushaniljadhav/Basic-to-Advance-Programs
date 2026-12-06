package oct31;

import java.util.ArrayList;
import java.util.HashMap;

public class MapExample {

	public static void main(String[] args) {
		
		HashMap<Integer, String> hm = new HashMap();
		hm.put(1, "Aniket");
		hm.put(12, "Madhura");
		hm.put(19, "Radhika");
		hm.put(65, "Divya");
		System.out.println(hm.get(1));//
		hm.put(1, "Rupesh");
		System.out.println(hm.get(1));
		hm.put(199, "Rupesh");
		hm.put(13, "Sakshi");
		hm.put(18, "Prathamesh");
		hm.put(22, "Neha");
		hm.put(1, "pratik");
		hm.put(null, "pratik");
		
		hm.put(55,null);
		//System.out.println(hm);
//		System.out.println(hm.size());
//		System.out.println(hm.get(65));
//		System.out.println(hm.values());
//		System.out.println(hm.keySet());
//		System.out.println(hm.remove(22));
		System.out.println(hm);//?
//		System.out.println(hm.get(100));
		
		//Map<Integer, String> mp= new LinkedHashMap();
		
		//Hashtable<K, V>
		
		ArrayList<HashMap<Integer, String>> al = new ArrayList<>();
		
		HashMap<Integer, String> hh= new HashMap<Integer, String>();
		hh.put(2, "Anush");
		hh.put(22, "Sam");
		hh.put(42, "Ram");
		
		HashMap<Integer, String> hhh= new HashMap<Integer, String>();
		hhh.put(2222, "Raj");
		hhh.put(222, "Khushi");
		hhh.put(462, "Pratik");
		
		al.add(hh);
		al.add(hhh);
		//System.out.println(al);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
