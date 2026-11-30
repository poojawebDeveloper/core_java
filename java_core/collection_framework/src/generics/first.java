package generics;

public class first {

	public static void main(String[] args) {


		a <String,String> a1= new student();
		
		System.out.println(a1.run("abc", "xyz"));
		
	}

}
interface a<T ,R>
{
	public R run(T t1,T t2);
}
class student implements a<String ,String>
{

	@Override
	public String run(String t1, String t2) {
		return t1+t2;
	}
	
	
	
	
	
	
}