
//find 2D array element prime and display index prime number
package assignment;

public class array2D_indexprime {

	public static void main(String[] args) {
	
		int[][] arr = {
			    {12, 7, 15},
			    {4, 11, 23},
			    {31, 8, 17}
			};

		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				boolean flag=false;
				for(int k=2;k<arr[i][j];k++)
				{
					if(arr[i][j]%k==0)
					{
						flag=true;
						break;
					}
				}
				if(!flag)
				{
					System.out.println("peime number:"+arr[i][j]+":index"+i+","+j);
					
				}
			}
		}
	}

}
