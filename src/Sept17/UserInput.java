package Sept17;

import java.util.Scanner;

public class UserInput {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter roll no:");
		int roll = sc.nextInt();
		System.out.println("enter first name"); 
		String name = sc.next();
		UserInput ui = new UserInput();
		ui.details(roll , name);
		sc.close();
	}
	
	void details(int roll , String name) {
		
		System.out.println("roll no " +roll);
		System.out.println("name:"+name );
	}
}
