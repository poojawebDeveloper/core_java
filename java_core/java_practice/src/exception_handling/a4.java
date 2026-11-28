package exception_handling;

public class a4 {

	public static void main(String[] args) {


		int age=17;
		
		try {
		if(age<18)
		{
			throw new Exception("compile time exception");
		}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			System.out.println(ex.getMessage());
			
		}
		System.out.println("handle compiletie exception");
	}

}
