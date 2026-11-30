package generics;

public class fourth {

	public static void main(String[] args) {


		i_city <Integer,Integer,String> p= new pune();
		
		System.out.println(p.get(22, "kothrud"));
		
     i_city <String,String,String> m= new mumbai();
		
		System.out.println(m.get("getwayofindia", " mumbai"));
		
		
		
		
	}

}
interface i_city<T,R,U>
{
	public R get(T t1 ,U  u1);
}
class pune implements i_city<Integer , Integer , String>
{

	@Override
	public Integer get(Integer t1, String u1) {


		return t1+u1.length();
	}
	
}
class mumbai implements i_city<String,String, String>
{

	@Override
	public String get(String t1, String u1) {
		// TODO Auto-generated method stub
		return t1+u1;
	}
	
}