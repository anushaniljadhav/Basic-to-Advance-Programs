package oct07;

public abstract class ParentShop {

	ParentShop()
	{
		System.out.println("parent constructor");
	}
			
	abstract void behaviour();
	abstract void sales();//
	void parentMethod()
	{
		System.out.println("parent method");
	}
}

/*
 - abstraction means hiding the implementation details 
   & showing only necessary things.
 - abstract can have only the method declaration not the body.
 - we cannot create the object of the abstract class.
 - abstract class can have both the methods abstract 
   and the non abstract.
 - you can create the constructor of the abstract class.
 
 
 * write a java program related to
 *  the Teacher and the Student take 2 class 
 *  Assignement , course select , Instruction , 
 *  and use 4 methods and 3 will be abstract in that
 *   and implement that program
 */
