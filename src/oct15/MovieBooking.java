package oct15;
class SeatNotAvailableException extends Exception
{
	SeatNotAvailableException(String msg)
	{
		super(msg);
	}}

public class MovieBooking {

	static void movieTicket(int seats) throws SeatNotAvailableException
	{
		int balance = 50;
		if(balance < seats)
		{
			throw new SeatNotAvailableException("tickets are not available");
		}
		System.out.println("tickets are available");
	}
	
	public static void main(String[] args) {
		try
		{
			movieTicket(60);
		}catch(SeatNotAvailableException e)
		{
			System.out.println(e);
		}
	}
}
