package octtryown09;

public class D extends C {

	void display()
	{
		
	}
	
	void done()
	{
		System.out.println("done call");
	}
	
	public static void main(String[] args) {
		C d = new D();
		d.display();
		d.done();
		
	}	
}
