package sept19;

import java.util.Scanner;
public class Try {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter name");
		String str = sc.next();
		
		System.out.println("enter Id");
		int id = sc.nextInt();
		System.out.println("name "+str+" Id "+id);
		sc.close();
	}
}
