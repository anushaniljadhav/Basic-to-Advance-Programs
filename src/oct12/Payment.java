package oct12;

public interface Payment  {

	void pay();//
	
	default void contact()
	{
		System.out.println("Default contact names");
	}
}
