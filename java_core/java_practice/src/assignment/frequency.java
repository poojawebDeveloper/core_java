
//each element frequency
package assignment;

public class frequency {

	public static void main(String[] args) {
		
		int arr[]= {1,3,4,5,3,2,4,3,4,2,1,5};
		
		for(int i=0;i<arr.length;i++)
		{
			int num;
			int count=0;
			num=arr[i];
			for(int j=0;j<arr.length;j++)
			{
				if(arr[j]==num)
				{
					count++;
				}
			}
			System.out.println(arr[i]+":"+count);
		}

	}

}
