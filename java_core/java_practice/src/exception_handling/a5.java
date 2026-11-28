package exception_handling;

public class a5 {

	public static void main(String[] args) {


int age=17;
		
		try {
		if(age<18)
		{
			throw new RuntimeException("runtime time exception");
		}
		}
		catch(RuntimeException ex)
		{
			ex.printStackTrace();


		}
		System.out.println("The end....");
	}

}
