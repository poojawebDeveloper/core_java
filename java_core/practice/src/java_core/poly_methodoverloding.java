package java_core;

public class poly_methodoverloding {

	public static void main(String[] args) {


		overloading o= new overloading();
		
		o.add(20, 40);
		
	}

}
class overloading
{
	public void add(int i,int b)
	{
		System.out.println("accept two parameter integer");
	}
	public void add (String s,int y)
	{
		System.out.println("accpet two parameter ");
	}
	public void add (int x,int y,int z)
	{
		System.out.println("aceeptthe three parameter");
	}
}