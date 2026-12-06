package oct22;

public class MinMax {

	public static void main(String[] args) {
		
		int arr[]= {3,5,1,77,99,'A',};
		
		String str[]= {"rahul","ram","Aniket"};
		
		for(int i=0;i<str.length;i++)
		{
		 // System.out.print(str[i]+" ");
		}
		for(int i=0;i<arr.length;i++)
		{
		  System.out.print(arr[i]+" ");
		}
		int max=arr[0];//3
		int min=arr[0];
		for(int i=0;i<arr.length;i++)
		{
		  if(arr[i] >max)  //   99  > 77
		  {
			  max=arr[i];
		  }
		  if(arr[i] < min)
		  {
			  min=arr[i];
		  }
	}
		System.out.println("maximum "+max);
		System.out.println("minimum number "+min);
}}
