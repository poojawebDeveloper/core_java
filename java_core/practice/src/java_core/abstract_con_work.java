package java_core;

public class abstract_con_work {

	public static void main(String[] args) {

		freee f= new freee();
		f.hii();

		
	}

}
abstract class free
{
	public free()
	{
		System.out.println("constructor for abstract");
	}
	public void hii()
	{
		System.out.println("concrete method");
	}
}
class freee extends free
{
	//defaut constructor callautomatically abstract onstructor
}