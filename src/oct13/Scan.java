package oct13;

import java.util.Scanner;

public class Scan {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter");
		//int n = sc.nextInt();
		/*
		 try-:
		     
		 * */
	try {	
	    System.out.println("first try block will execute 1");
	    try {
	    	System.out.println("nested try block");
	    	
	    	int arr[]= {1,2,3};
	    	System.out.println("inside try block will end");
	    	System.out.println("inside try block will end 1");
	    	System.out.println("inside try block will end 2");
	    	//System.exit(0);
	    	System.out.println(arr[5]);
	    }catch(ArithmeticException e)//-,+/     particular Exception
	    {
	    	System.out.println("exception caught");
	    }
	}catch(Exception e)// generic exception 
	{
		System.out.println("generic block will execute");
	}
	finally {
		 sc.close(); 
		System.out.println("finally block will execute always");
	}
	System.out.println("******** outside the try block end ******");
	}
}