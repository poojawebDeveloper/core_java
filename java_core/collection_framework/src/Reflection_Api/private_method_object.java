package Reflection_Api;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class private_method_object {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {


		Class<?>cls=Class.forName("Reflection_Api.City_1");
	
		Constructor<?>cons=cls.getDeclaredConstructor(int.class);
		
		    cons.trySetAccessible();
		     Object obj=    cons.newInstance(200);
		     
		     Method m=cls.getDeclaredMethod("demo", int.class);
			    
			    m.setAccessible(true);
			    m.trySetAccessible();
			    
			    m.invoke(obj, 100);
				
		
	}

} 
class City_1
{
	private City_1(int i)
	{
		System.out.println("***********************");
	}
	private void demo(int i)
	{
		System.out.println("private method");
	}
}