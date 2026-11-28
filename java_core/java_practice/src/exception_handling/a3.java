package exception_handling;

public class a3 {

	public static void main(String[] args) {


		int age = 17;
		
		if(age<18)
		{
			throw new  RuntimeException("underage");
		}
		System.out.println("The end.....");
		
	}

}
