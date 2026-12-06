package oct07;

public class Child2 extends ParentShop {

  void behaviour()
  {
  System.out.println("Rude");
  }
  void sales()
  {
    System.out.println("margin low rate");
  }
	
  public static void main(String[] args) {
  Child2 c1 = new Child2();
  c1.parentMethod();
  }
}
