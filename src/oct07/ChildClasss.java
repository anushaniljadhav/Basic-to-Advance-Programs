package oct07;

public class ChildClasss extends ParentClasss {

 void show()
  {
	System.out.println("Child class method call");
  }
 
 void get()
 {
	 System.out.println("hello 1");
	 System.out.println("hello 2");
	 System.out.println("hello 3");
 }
 
 
 public static void main(String[] args) {
 ChildClasss  c = new ChildClasss();
 c.show();
}
}
