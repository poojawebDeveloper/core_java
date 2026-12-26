package java_core;

public class abstract_1 {

	public static void main(String[] args) {


		demo d=new child();
		d.demo();
		d.run();
		
	}

}
abstract class demo
{
	public abstract void run();
	public void demo()
	{
		System.out.println("concrte method");
	}
}
class child extends demo
{

	@Override
	public void run() {
		System.out.println("this is abstract method");
		
	}
	
}