package oct12;

public class B{
  B()
  { //2R
     System.out.println("1A constructor called");//1 
  }
  
  {//4R
   System.out.println("Static method of B");//1  //1
  }
  
  void get()//4
 {
     System.out.println("get method in B");
  }
}
