package exception_handling;

public class logical {

	public static void main(String[] args) {


		String s=null;
		
		try
		{
			System.out.println(s.length());
		}
		catch(Exception e)
		{
			System.out.println("exception handle");
		}
	}

}
