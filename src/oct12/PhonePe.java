package oct12;

public class PhonePe implements Payment{

	public void pay()
	   {
		System.out.println("PhonePe payment received");
	   }
	
	public static void main(String[] args) {
		PhonePe p = new PhonePe();
		p.pay();
	}
}
