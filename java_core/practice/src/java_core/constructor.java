package java_core;

public class constructor {

	public static void main(String[] args) {


		employee e= new employee(22,"abc");
		employee e1=new employee(25,"jkl");
		System.out.println(e.id);
		System.out.println(e.name);
		
		System.out.println("*****************************");
		
		a a1= new a();
	}
	
	

}
class employee
{
	int id;
	String name;
	public employee(int i,String n)
	{
		this.id=i;
		this.name=n;
	}
}
class a
{
	public a()
	{
		System.out.println("non parameterized constructor");
	}
}