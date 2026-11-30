package generics;

public class third {

	public static void main(String[] args) {


		city <String,String,String> c1= new school();
		
		System.out.println(c1.get("mit", "pune"));
		
	}

}
interface city<T ,R ,U>
{
	public R get(T t1  , U u1);
	
}
class school implements city <String ,String,String>
{

	
	@Override
	public String get(String t1, String u1) {
		// TODO Auto-generated method stub
		return t1+u1;
	}
	
}