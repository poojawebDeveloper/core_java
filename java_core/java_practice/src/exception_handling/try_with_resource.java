package exception_handling;

public class try_with_resource {

	public static void main(String[] args) throws Exception {


		try(A a = new A();)
		{
			
		}
		
	}

}
class A implements AutoCloseable
{

	@Override
	public void close() throws Exception {

		System.out.println("a is colse using  AutoCloseable interface ");
		
	}
	
}