package exception_handling;

public class arr {

	public static void main(String[] args) {


		int arr[]= {10,20,30,40,50};
		
		try {
		System.out.println(arr[10]);
		throw new RuntimeException("array bound");
		}
		catch(ArrayIndexOutOfBoundsException ex)
		{
			//System.out.println("handle the code");
			//ex.printStackTrace();
			System.out.println(ex.getMessage());
			
		}
		System.out.println("the end");
	}

}
