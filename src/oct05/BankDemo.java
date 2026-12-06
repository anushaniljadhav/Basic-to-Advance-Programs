package oct05;

import java.util.Scanner;

public class BankDemo {

	public static void main(String[] args) {
         
	BankAccount bank1 = new BankAccount();
	bank1.getBalance();
		//System.out.println(bank.balance);
		//bank.balance=-1000;
		//System.out.println(bank.balance);
		
	Scanner sc = new Scanner(System.in);
	System.out.println("enter number");
	int num = sc.nextInt();
	BankAccount bank = new BankAccount();
	bank.getBalance();
	bank.setBalance(num);//-500
	System.out.println(bank.getBalance());

    System.out.println("Enter withdraw amount");
    int withdraw = sc.nextInt();//200
    bank.withdraw(withdraw);
    System.out.println(bank.getBalance());
	}
}
