package Reflection_Api;

import java.lang.reflect.Field;

public class a4_fields {

	public static void main(String[] args) throws ClassNotFoundException {


		Class<?>cls=Class.forName("Reflection_Api.city");
		
		Field[]fl=cls.getDeclaredFields();
		
		for(int i=0;i<fl.length;i++)
		{
			System.out.println(fl[i]);
		}
		Field f=fl[0];
		System.out.println(f.getModifiers());
		System.out.println(f.getName());
		System.out.println(f.getAnnotatedType());
		
	}

}
class city
{
	int pin;
	String name;
	String loctation;
	int population;
	public city()
	{
		System.out.println("++++++++++++++++++++++++++++++");
	}
	private city(int i)
	{
		System.out.println("********************************");
	}
	private city(String s)
	{
		System.out.println("-----------------------------------");
	}
	public void dispalay()
	{
		System.out.println("dis"
				+ "play method");
	}
	public int display(int x,int y)
	{
		return x+y;
	}
}