package Sept17;

import java.util.Scanner;

public class UserDetails {

	public static void main(String[] args) {
		UserDetails u = new UserDetails();
		u.getAge();
	}
	
	void getAge() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the age");
		int age = sc.nextInt();
		System.out.println("enter the name");
		String name = sc.next();
		sc.nextLine();
		System.out.println("enter the Address");
		String Address = sc.nextLine();
		System.out.println("enter the PinCode");
		int Pin = sc.nextInt();
		System.out.println("enter the Class");
		String Class = sc.next();
		display(age,name,Address,Pin,Class);	
		//return age;
		sc.close();
	}
	
	void display(int age , String name , String Address , int Pin , String Class)
	{
		System.out.println("Age of Student :"+ age);
		System.out.println("Name Of Student :"+ name);
		System.out.println("Address of Student :"+Address);
		System.out.println("Pin of Student :"+Pin);
		System.out.println("Class of Student :"+Class);
	}

}
