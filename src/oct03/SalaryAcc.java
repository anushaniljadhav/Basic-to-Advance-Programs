package oct03;

public class SalaryAcc extends Account {

double MIN_Balance = 1000.00;
	
    SalaryAcc(int AccNo , String name ,double balance)
	{
		super(AccNo , name , balance);
	}
	
	void Withdraw(double Amount)
	{
		if(Amount > 0 && MIN_Balance - Amount >= 100)
		{
			MIN_Balance -=Amount;
		}
}
}