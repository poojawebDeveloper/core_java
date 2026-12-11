package Hashmap;

import java.util.Objects;
import java.util.*;
public class Custom_class {

	

	public static void main(String[] args) {


		city c1= new city("pune");
		city c2= new city("pune");
		
		
		HashMap<city,Integer>map= new HashMap<city,Integer>();
		map.put(c1, 411038);
		map.put(c2, 411052);
		
		System.out.println(map);
		
	}

}
class city
{
	String name="pune";

	public city(String name) {
		
		this.name = name;
	}

	@Override
	public String toString() {
		return "name:"+name;
	}
	public int hashCode()
	{
		System.out.println("****************************");
		return Objects.hash(this.name);
	}
	public boolean equals(Object obj)
	{
		System.out.println("---------------------------------");
		city c= (city)obj;
		return this.name.equals(c.name);
	}
	
}