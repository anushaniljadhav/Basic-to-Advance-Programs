package collect;

import java.util.ArrayList;

public class ArrayLIstSingleDatatype {

	public static void main(String[] args) {
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(11);
		al.add(13);
		al.add(-18);
		al.add(14);
		al.add(15);
	//	al.add("Anush");
		System.out.println(al);
		int max=0;
		for (Integer i : al) {
			if(i> max)
			{
				max=i;
			}
			System.out.println(i);
		}
		System.out.println("the maximum number is"+max);
	}
}
