package oct12;

 abstract class BankAcc {

	 void accountNo()
	{
		System.out.println("method call");
	}
	 
	 abstract void ifscCode();
}

public class BankAccount extends BankAcc
{
	public static void main(String[] args) {
		
		BankAccount bk = new BankAccount();
		bk.ifscCode();
		bk.accountNo();
	}
	void ifscCode() {
		System.out.println("ifsc code print in child class");
	}
}
