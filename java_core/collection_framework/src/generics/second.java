package generics;

public class second {

	public static void main(String[] args) {

      animal <String , Integer, Integer> ani=new tiger();
		
      System.out.println(ani.run("tiger", 101));
	}

}
interface animal<T,R,U>//T means datatype R means return type U alter datatype
{
	public R run(T n,U i);
}                             //T        R      U
class tiger implements animal<String ,Integer,Integer>
{

	@Override
	public Integer run(String n, Integer i) {
		
		return n.length()+i;
	}
	
}

