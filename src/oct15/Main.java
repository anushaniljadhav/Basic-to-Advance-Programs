package oct15;

public class Main {

	public static void main(String[] args) {
	String str1 = "nirmaan";
	String str2 ="nirmaan";
	//System.out.println(str1 == str2);// nirmaan (3) // false(2) //true
	System.out.println(str1.equals(str2));//true     //true   // true
	String s = new String("nirmaan");
	String s1 = new String("nirmaan");
	//System.out.println(s == s1);//nirmaan    //true  //true // true
	//System.out.println(str1 == s);//     // false  //false // false
	
	
	int num1=21 , n=25;
	//System.out.println(n <num1 && num1 >n );//
	
	System.out.println(num1++);// false
	                  //true    ||        //false
	System.out.println(num1);//
	System.out.println(num1--);// false
    System.out.println(++num1);//22
    System.out.println(num1++);//22
    
    System.out.println(num1++ + n++);
    System.out.println('A');
	}
}