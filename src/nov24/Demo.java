package nov24;

public class Demo {

	String get()
	{
		return "Raj";
	}
	boolean getname()
	{
		return true;
	}
	public static void main(String[] args) {
		try {
//		Demo d = new Demo();
//		String name =d.get();
//		System.out.println(name);
		int n=10,m=0;
		int []arr= {34,22,11,55};
		System.out.println(arr[5]);
		System.out.println(n/m);
		}catch(Exception e)
		{
		   System.out.println(e.getMessage());
			//e.printStackTrace();
			System.out.println();
		}
	}
}
