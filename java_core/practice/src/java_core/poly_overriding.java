package java_core;

public class poly_overriding {

	public static void main(String[] args) {


		As a1= new b();
		a1.sum(20, 40);
		
	}

}
class As
{
	public void sum(int x,int y)
	{
		System.out.println("method of sum");
	}
}
class b extends As
{
	public void sum(int x,int y)
	{
		System.out.println("override the method");
	}
}