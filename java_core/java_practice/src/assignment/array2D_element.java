package assignment;

public class array2D_element {

	public static void main(String[] args) {

      int arr[][]= {
    		  {1,2,3},
    		  {4,5,6},
    		  {7,8,9}
      };
      int count=0;
      int sum=0;
      for(int i=0;i<arr.length;i++)
      {
    	  for(int j=0;j<arr.length;j++)
    	  {
    		  count++;
    		  sum=sum+arr[i][j];
    	  }
      }
      System.out.println("array sum:"+sum);
      System.out.println("count array:"+count);
	}

}
