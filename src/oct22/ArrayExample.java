package oct22;

public class ArrayExample {

	public static void main(String[] args) {
		
		int marks=20;
		int marks1=30;
		System.out.println(marks);//20
		
		          //0  1   2   4
		int []arr= {5, 6, 7,8,9};
		//System.out.println(arr[3]);//1
		
		for(int i=0; i<arr.length;i+=9)
		{
			System.out.print(arr[i]+" ");
		}
	}
}
