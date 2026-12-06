package oct12;

public class Child implements Parent1 ,Parent2{
	public static void main(String[] args) {
		
		Child c = new Child();
		c.age();
		c.contactNo();
	}

	public void age() {
		System.out.println("child age is 21");
	}

	public void surName() {
		System.out.println("child Surname is Patil");
	}

	public void home() {
		System.out.println("Pune");
	}
	
	public void contactNo()
	{
		Parent1.super.contactNo();
		System.out.println("child contact number");
	}
}



/*
 * write a java program create 1 class university and 2 interface 
 * college 1 and college 2
 */


/*
  public class A
  {
    A()
    {
       System.out.println("1A");
    }
    
    static{
     System.out.println("Static method of A");
    }
    
    void get()
   {
       System.out.println("get method in A");
    }
  }
  
   public class B
  {
    B()
    {
       System.out.println("1A");
    }
    
    static{
     System.out.println("Static method of B");
    }
    
    void get()
    {
       System.out.println("get method in B");
    }
  
  }
 */
















