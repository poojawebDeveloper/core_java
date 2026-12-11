package Reflection_Api;

public class count_object {

	public static void main(String[] args) {

		
		Demo d=new Demo();
		Demo d1=new Demo();
		Demo d2=new Demo();
		Demo d3=new Demo();
		Demo d4=new Demo();
		Demo d5=new Demo();
		
		System.out.println(Demo.count);
    }

}
class Demo
{
	static int count=0;
	
	public Demo()
	{
		count++;
	}
}