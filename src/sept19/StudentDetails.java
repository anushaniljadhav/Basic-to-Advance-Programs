package sept19;

import java.util.Scanner;

public class StudentDetails {
   public static void main(String[] args) {
	   StudentDetails s = new StudentDetails();
	   s.getDetails();
}
   void getDetails()	
   {
	    Scanner sc = new Scanner(System.in);//input from user
	    System.out.println(10 + 20 +"Rahul"+10 + 20);//
	    System.out.println(70 + "Rahul"+50 + 20);
	    System.out.println("Rahul"+30 + 20);
	    System.out.println(10 + 90 + 20);
	    System.out.println(50 + 2010 + 20 +"Rahul");
		System.out.println("enter student details");
		System.out.println("enter name");
		String str = sc.nextLine();//rahul
		System.out.println("enter Id");
		int id = sc.nextInt();//1
		System.out.println("enter Age");
		int age = sc.nextInt();//12
		System.out.println("enter Marks");
		int marks = sc.nextInt();//100
		displayDetails(str ,id, age , marks);
		sc.close();
   }
   
   void displayDetails(String str ,int id , int age , int marks)
   {
	   System.out.println("Student Name "+str);
	   System.out.println("Student ID "+id);
	   System.out.println("Student Age "+age);
	   System.out.println("Student Marks "+marks);
   }
}

