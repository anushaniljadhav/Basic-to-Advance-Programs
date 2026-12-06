package oct12;
public interface Parent1 {

	void surName();
	void home();
   default void contactNo()
   {
	 System.out.println("Parent 1 method");
   }
}