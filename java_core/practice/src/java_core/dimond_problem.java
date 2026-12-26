package java_core;

public class dimond_problem {

	public static void main(String[] args) {

		son s= new son();
		s.read();

		
	}

}
interface father
{
	public void read();
}
interface mother
{
	public void read();
}
class son implements father,mother
{

	@Override
	public void read() {
		System.out.println("your choice implement method so method is come for two interface");
		
	}
	
}