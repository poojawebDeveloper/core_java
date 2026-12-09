package Reflection_Api;

import java.lang.reflect.Constructor;

public class a1 {

	public static void main(String[] args) throws ClassNotFoundException {


		 Class<?>cls=Class.forName("Reflection_Api.student");
		 
		 Constructor<?>[]cons=cls.getDeclaredConstructors();//all method dispaly //getconstructor only public method 
		 
		 for(int i=0;i<cons.length;i++)
		 {
			 System.out.println(cons[i]);
		 }
		
		 
		 
		
		
	}

}
class student
{
	
	private student()
	{
		System.out.println("***************************************");
	}
	private student(int i)
	{
	    System.out.println("-------------------------------------------");
	}
	public student(String s)
	{
		System.out.println("++++++++++++++++++++++++++++++++++++++++++++++");
	}
	public student(int i,int y)
	{
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	}
}