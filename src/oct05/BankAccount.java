package oct05;

public class BankAccount {

	public int getBalance() {
		return balance;
	}//read the values

	private int balance = 5000;//4500  5500

	public void setBalance(int balance) {//-500
		if(balance > 0)//validation
		{
		 this.balance += balance;//addition
		//this.balance = this.balance + balance
		}
	}// setting the values
	
  public void withdraw(int amount) {//20000
	if (amount > 0 && amount <= balance) {// validation check
	     balance -= amount;
	            
	} else {
	    System.out.println("insufficient balance");
	   }
	 }
}