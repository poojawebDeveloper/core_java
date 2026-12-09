package Reflection_Api;

import java.lang.reflect.Constructor;

public class a2 {

	public static void main(String[] args) throws ClassNotFoundException {


		Class<?>cls=Class.forName("Reflection_Api.school");
		
		Constructor<?>[]cns=cls.getDeclaredConstructors();
		
		for(int i=0;i<cns.length;i++)
		{
			System.out.println(cns[i]);
		}
		
		Constructor<?>c=cns[0];
		
		System.out.println(c.getModifiers());
		System.out.println(c.getParameterCount());
		System.out.println(c.getClass());
		System.out.println(c.getDeclaringClass());
		
	}

}
class school
{
	private school()
	{
		System.out.println("**********************************************");
	}
	private school(int i)
	{
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++");
	}
	public school(String s)
	{
		System.out.println("---------------------------------------------------------");
	}
	public school(int x,int y)
	{
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	}
}
