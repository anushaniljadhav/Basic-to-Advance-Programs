package Sept17;

public class Demo1 {
	
	public static void main(String[] args) {
		
		Demo1 d = new Demo1();
		d.name();
		int agee = d.age();
		System.out.println(agee);
		//print surname
		
	}
   
	void name()
	{
		System.out.println("name");
	}
	
	int age()
	{
		int a= 22;
		return a;
	}
}
