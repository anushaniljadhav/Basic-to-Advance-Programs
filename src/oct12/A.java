package oct12;

public class A extends B{
  A()
  {
     System.out.println("2A constructor called");//1R  //1
  }
  
  static{//2R
   System.out.println("Static method of A");//2   //1 //1
  }
  
  void get()
 {//5R
     System.out.println("get method in A");//3
  }
  
  public static void main(String[] args) {
	
	  A a = new A();
	  a.get();
}
}