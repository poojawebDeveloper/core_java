package Hashmap;

import java.util.Objects;
import java.util.HashMap;
public class custom_class2 {

	
	public static void main(String[] args) {

		Movie m1=new Movie("RDTHM");
		Movie m2=new Movie("RDTHM");
		
		HashMap<Movie,String>map=new HashMap<Movie,String>();
		map.put(m1, "maddy");
		map.put(m2, "srk");
		
		System.out.println(map);
		
//		System.out.println(m1.equals(m2));
//		System.out.println(m1.hashcode()==m2.hashcode());
//		
//		
		
	
		
		System.out.println(m1.equals(m2));
	}

}
class Movie
{
	String name;
	
	public Movie(String name)
	{
		this.name=name;
	}

	@Override
	public String toString() {
		return "name:"+name;
	}
	public int hashCode()
	{
		return Objects.hash(this.name);
	}
	public boolean equals(Object obj)
	{
		Movie m=(Movie)obj;
		return this.name.equals(m.name);
		
	}
}