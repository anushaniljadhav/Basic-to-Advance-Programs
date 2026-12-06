package sept29;

public class ChildClass extends Cars{
	//2000
    // Child class
	
	@Override//annotation
	void car()//same method name in the parent class
	{
		System.out.println("Kia ");
		super.car();// parent class method call
	}
	
	public static void main(String[] args) {
		ChildClass c = new ChildClass();
		c.car();
	}
}


/*
 * write a java program use the following concepts:
 *   method overloading (compile time polymorphism)
 *   method overridding (runtime polymorphism)
 *   super keyword use for calling method of parent class
 *   this  , call the parameterize constructor using this method.
 *   
 * 
 */

