package Reflection_Api;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class priate_method_acess {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {

		Class<?>cls=Class.forName("Reflection_Api.hii");
		Constructor<?>cons=cls.getDeclaredConstructor(int.class);
		cons.setAccessible(true);
		Object obj=cons.newInstance(100);
		
		     Method m= cls.getDeclaredMethod("demo", String.class);
		
		     m.setAccessible(true);
		     m.invoke(obj, "abc");

		
		
	}

}
class hii
{
	private hii(int i)
	{
		System.out.println("private constructor"+i);
	}
	private void demo (String s)
	{
		System.out.println("private method"+s);
	}
	private void demo(int i,int y)
	{
		System.out.println("pass to integer");
	}
}