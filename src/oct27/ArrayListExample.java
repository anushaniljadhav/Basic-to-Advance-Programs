package oct27;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {

	void display()
	{
		System.out.println();
	}
	public static void main(String[] args) {
		ArrayList al = new ArrayList();//[]
		al.add(10);
		al.add("rahul");
		al.add(55.55);
		al.add(true);
		//System.out.println(al);
		
		ArrayList<Integer> all = new ArrayList<>();//[]
		all.add(10);
		all.add(5);
		all.add(55);
		all.add(37);
		all.add(1, 90);//specific index
		all.set(0, 77);
		all.remove(4);//element remove at that index	
		//System.out.println(all);
		/*for (Integer i : all) {
			System.out.print(i+" ");
		}*/
		System.out.println();
		Collections.sort(all);
		System.out.println(all);
		Collections.reverse(all);
		System.out.println(all);
		System.out.println();
		//System.out.println(all.size());
		//System.out.print(all.get(0));//
		
		
	}
}
