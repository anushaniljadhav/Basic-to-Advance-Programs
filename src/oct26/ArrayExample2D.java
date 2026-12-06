package oct26;

public class ArrayExample2D {

	public static void main(String[] args) {
		
		int arr[]=new int[3];
		int arr1[]= {4,5,6,7,8};
		int arr2[][]= new int[2][3];  // 6
		
		arr2[0][0]=5;
		arr2[0][1]=6;
		arr2[0][2]=7;
		arr2[1][0]=8;
		arr2[1][1]=9;
		arr2[1][2]=10;

		System.out.println();
		
		int [][]ar= {
				    {3,4,5},
		            {6,9,7}
		            };
		
		System.out.println(ar.length);//  
		System.out.println(ar[0].length);//
		System.out.println(ar[1].length);//n
		
		for(int i=0;i<1;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.print(ar[i][j]+" ");   //3 4   //3 4 	                               
			}
			System.out.println();
		}
	}
}
