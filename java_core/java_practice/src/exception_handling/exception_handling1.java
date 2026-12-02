package exception_handling;

public class exception_handling1 {

	public static void main(String[] args) {


		try
		{
			throw new AException("exception",500);
		}
		catch(AException ex)
		{
			System.out.println(ex.getMessage()+"with status"+ex.getval());
		}
	}

}
class AException extends Exception
{
	int status_code;
	
	public AException (String str,int s)
	{
		super(str);
		this.status_code=s;
	}
	public int getval()
	{
		return this.status_code;
	}
}