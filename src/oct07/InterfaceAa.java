package oct07;

public class InterfaceAa implements  InterfaceB ,InterfaceA{

	//@Override
	public void show() {
		System.out.println("show will call from the InterfaceAa class");
	}
	@Override
	public void showA() {
		
	}

	@Override
	public void showB() {

	}
}
