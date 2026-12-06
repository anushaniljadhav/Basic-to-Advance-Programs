package oct22;

public class Array2D {

	public static void main(String[] args) {
		

	int [][]arr= {
			{1,12,13},
			{4,5,70},
			{4,5,60},};
	
	System.out.println(arr.length);//2
	System.out.println(arr[0].length);//3
	System.out.println(arr[1].length);
	
	int sum=0;
	for(int i=0;i<arr.length;i++) {
		sum+=arr[i][i];
		System.out.println(sum);
	}
		
	}
}
