package exception_handling;

public class custom_exception {

	public static void main(String[] args) {

		student s= new student("custom exception");
		
		System.out.println(s.getmsg());

		
	}

}
class throwable
{
	String msg;
	
	public String getmsg()
	{
		return this.msg;
	}
	public throwable(String s)
	{
		this.msg=s;
	}
}
class exception extends throwable
{
	public exception(String s)
	{
		super(s);
	}
}
class student extends exception
{
	public student(String s)
	{
		super(s);
	}
}