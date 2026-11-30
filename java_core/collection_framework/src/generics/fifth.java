package generics;

public class fifth {

	public static void main(String[] args) {


		a_1 <String> a1 = new b();
		
		a1.get("abc");
		
	}

}
interface a_1 <T>
{
	void get(T t1);
}
class b implements a_1<String>
{

	@Override
	public void get(String t1) {
		System.out.println("using void");
	}
	
}