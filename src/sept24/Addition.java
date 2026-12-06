package sept24;
public class Addition {

	String name;
	
	void getDisplay(String name)
	{
		this.name = name;
		System.out.println("display"+this.name);
	}
	
	int add(int a , int b)
	{
		return a+b;
	}
	
	int add(int a , int b ,int c)
	{
		return a+b+c;
	}
	
	void add(String a , String b)
	{
		System.out.println(b);//java
		System.out.print(a);//hello
	}
	
	void add(String str , int a)//
	{
		System.out.println(str);
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		
		Addition a = new Addition();
		int TwoNum = a.add(10, 20);
		int ThreeNum = a.add(10, 20, 30);
		a.add("hello", "java");
		System.out.println(ThreeNum);//60
		a.add("Aniket", 20);
		System.out.println(TwoNum);
		a.getDisplay("Raj");
	}
}



//Employee  



/*
 int number = 29;
   
  System.out.print(number++);////29
  System.out.print(number);
  System.out.print(++number);//30
  
   number = 25;
  System.out.print(number++ + ++number);
                   
  System.out.print(number);//
  System.out.print(number++);//
  
  int total = 99;
  System.out.print((total + 5) * 3);
  System.out.print(10 + 15 +"hello"+ 10+20);
  System.out.print(1+99);
  
  
  
  
  
  

 */

    































