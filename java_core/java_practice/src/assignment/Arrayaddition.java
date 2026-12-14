package assignment;

public class Arrayaddition {

	public static void main(String[] args) {

    int arr[][]= {
    		{4,5},
    		{8,7}
    };
    int arr1[][]= {
    		{6,4},
    		{3,8}
    };
    
    int arr3[][]=new int[2][2];
    
    for(int i=0;i<arr.length;i++)
    {
    	for(int j=0;j<arr1.length;j++)
    	{
    		arr3[i][j]=arr[i][j]+arr1[i][j];
    	}
    }
    for(int i=0;i<arr3.length;i++)
    {
    	for(int j=0;j<arr3.length;j++)
    	{
    		System.out.print(arr3[i][j]+" ");
    	}
    	System.out.println();
       }
   
    	
	}

}
