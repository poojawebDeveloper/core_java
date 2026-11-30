package exception_handling;

public class exception_marks {

	public static void main(String[] args) {


		int marks=35;
		try
		{
		if(marks>=35&&marks<=50)
		{
			throw new gradeCexception ("Grade C");
		}
		else if(marks>=51&&marks<=70)
		{
			throw new gradeBexception ("Grade B");
		}
		else if(marks>=71&&marks<=100)
		{
			throw new gradeAexception ("Grade A");
		}
		else
		{
			System.out.println("fail");
		}
		}
		catch(gradeCexception ex)
		{
			ex.printStackTrace();
		}
		catch(gradeBexception ex)
		{
			ex.printStackTrace();
		}
		catch(gradeAexception ex)
		{
			ex.printStackTrace();
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		finally
		{
			System.out.println("The end program");
		}
		
	}

}
class gradeCexception extends Exception 
{
	public gradeCexception(String s)
	{
		super(s);
	}
}
class gradeBexception extends Exception 
{
	public gradeBexception(String s)
	{
		super(s);
	}
}
class gradeAexception extends Exception 
{
	public gradeAexception (String s)
	{
		super(s);
	}
}
