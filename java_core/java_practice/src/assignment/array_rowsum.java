package assignment;

public class array_rowsum {

	public static void main(String[] args) {

        int arr[][]= {
        		   {4,5,6},
        		   {8,9,7},
        		   {2,3,5}
        };
        int sum=0;
        
        for(int i=0;i<arr.length;i++)
        {
        	for(int j=0;j<arr.length;j++)
        	{
        		System.out.print(arr[i][j]+" ");
        		sum=sum+arr[i][j];
        	}
        	System.out.println("row:"+sum);
    	}
        }
        

}
