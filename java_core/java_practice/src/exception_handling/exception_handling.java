package exception_handling;

public class exception_handling {

	public static void main(String[] args) {


		int age=17;
		try {
		if(age>=15&&age<=17)
		{
			throw new invalidageexception ("invalid age");
		}
		else if(age>=20&&age<=30)
		{
			throw new demoexception ("allow vote");
		}
		else
		{
			System.out.println("please votetr");
		}
		}
		catch(invalidageexception ex)
		{
			ex.printStackTrace();
		}
		catch(demoexception ex)
		{
			ex.printStackTrace();
		}
		finally
		{
			System.out.println("The prgram end");
		}
		
	}

}
class invalidageexception extends Exception
{
	public invalidageexception(String msg)
	{
		super(msg);
	}
}
class demoexception extends Exception
{
	public demoexception (String msg)
	{
		super(msg);
	}
}