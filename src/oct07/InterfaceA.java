package oct07;

public interface InterfaceA {

	void showA();

	void show();
	
	default void display()
	{
		System.out.println("display called");
	}
}
