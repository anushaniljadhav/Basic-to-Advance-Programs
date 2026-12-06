package oct12;
public interface Parent2 {

	void age();
	void home();
	default void contactNo()
	{
	  System.out.println("Parent 2 method");
	}
}