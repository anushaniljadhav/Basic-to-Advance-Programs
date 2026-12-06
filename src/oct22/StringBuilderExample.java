package oct22;

public class StringBuilderExample {

	public static void main(String[] args) {
		
		StringBuilder str = new StringBuilder("Program");
	//	System.out.println(str);
		str.append(" java");//  end of the array
		System.out.println(str);
		str.insert(8, " hello ");//specific index insert
		System.out.println(str);
		str.replace(0, 4, " raj");// starting index ,  ending index and what to replace
		System.out.println(str);
		str.reverse();
		System.out.println(str);
		           //0
		String a = "java";
		System.out.println(a.charAt(0));
		
		
	}
}
