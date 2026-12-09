package Reflection_Api;

import java.lang.reflect.Method;

public class a3_method {

	public static void main(String[] args) throws ClassNotFoundException {


		Class<?>cls=Class.forName("Reflection_Api.bank");
		
		Method [] m=cls.getDeclaredMethods();  
		
		for(int i=0;i<m.length;i++)
		{
			System.out.println(m[i]);
		}
		Method m1=m[0];
		System.out.println(m1.getModifiers());
		System.out.println(m1.getName());
		System.out.println(m1.getParameterTypes());
		
		
	}

}
class bank
{
	public bank()
	{
		System.out.println("++++++++++++++++++++++++++++++++++++");
	}
	public bank(int i)
	{
		System.out.println("--------------------------------------");
	}
	public bank(String s)
	{
		System.out.println("**************************************");
	}
	public void dispaly()
	{
		System.out.println("display method");
	}
	public void display(int i)
	{
		System.out.println("passing one parametor");
	}
	public int dispaly(int x,int y)
	{
		return x+y;
	}
}