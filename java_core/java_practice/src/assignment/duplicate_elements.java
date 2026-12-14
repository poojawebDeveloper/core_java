
//Duplicate elements
package assignment;

public class duplicate_elements {

	public static void main(String[] args) {

		int arr[]= {10,20,30,40,50,80};
		int arr1[]= {20,30,40,70,90,60};
		
	for(int i=0;i<arr.length;i++)
	{
		for(int j=0;j<arr1.length;j++)
		{
			if(arr[i]==arr1[j])
			{
				System.out.println(arr[i]);
			}
		}
	}

	}

}
