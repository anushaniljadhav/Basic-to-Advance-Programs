package oct14;

public class BankAccount {

  public static void main(String[] args) {
	int balance = 1000;
	int withdraw = 5000;
if(balance < withdraw)
	{
	 throw new IllegalArgumentException(" insufficient balance");
	}
	}
}
