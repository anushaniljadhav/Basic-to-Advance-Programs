package oct07;

import java.util.*;
//take input from user & count number of vowels in an String 
public class CheckVowels
{
   
	public static void main(String[] args) {
	    
	   Scanner sc = new Scanner(System.in);
		System.out.println("enter a String: ");
		String str = sc.nextLine();
		int consonent =0;
		int count=0;
		char [] charArr = str.toCharArray();
		for(int i = 0 ; i< charArr.length;i++)
		{
		  if(charArr[i] =='A' || charArr[i] =='E' || charArr[i] =='I' || charArr[i] =='O' ||
			  charArr[i] =='U' || charArr[i] =='a' || charArr[i] =='e' || charArr[i] =='i' ||
			  charArr[i] =='o' || charArr[i] =='u')
		  {
			  System.out.println("The "+charArr[i]+" is Vowel");
			  count ++;
		  }else
		  {
			  System.out.println("The "+charArr[i]+" is consonents");
			  consonent ++;
		  }
		  
		}
		System.out.println("the total vowel count in the given String "+count);
		System.out.println("the total consonents count in the given String "+consonent);
		System.out.println("this is the given String "+str);
	}
}
