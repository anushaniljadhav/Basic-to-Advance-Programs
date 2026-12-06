package oct21;
public class TryCatchExample {
	static void display()throws Exception
	{
		int []arr= {1,2,3,4};
		System.out.println(arr[5]);//Exception
	}
	public static void main(String[] args) {
		try {
		int a=10 , b=0;
		System.out.println("hello");
		System.out.println(a/b);
		System.out.println("A");
		System.out.println("Anush");
		System.out.println("Aaa");
		display();
		}catch(ArrayIndexOutOfBoundsException a)
		{
			System.out.println("Exception in array");}
		catch(Exception e)
		{
			System.out.println(e);
			System.out.println("error in program");
		}
	}
}
