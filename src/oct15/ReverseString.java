package oct15;
public class ReverseString {

	public static void main(String[] args) {
		String str = "madam";//4
		String rev="";
		for(int i=str.length()-1; i>=0 ;i--)
		{
			rev = rev+str.charAt(i); //4             //java     //avaj
		}
		
		System.out.println(rev);//
		if(rev.equals(str))
		{
			System.out.println("it is palindrome");}
		else 
			System.out.println("it is not palindrome");
	}
}