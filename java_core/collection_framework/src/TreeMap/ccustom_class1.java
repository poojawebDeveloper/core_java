package TreeMap;

import java.util.Comparator;
import java.util.Objects;
import java.util.TreeMap;
public class ccustom_class1 {

	public static void main(String[] args) {

		TreeMap<city,Integer>map=new TreeMap<city,Integer>(new  pincomparator());
		
		
		city c1= new city(411038,"kothrud");
		city c2= new city(411052,"pmc");
		city c3= new city(415206,"satara");
		
		map.put(c1,56000 );
		map.put(c2, 98888);
		map.put(c3, 23000);
		
		System.out.println(map);
		
		
		
	}

}
class city 
{
	int pin;
	String name;
	@Override
	public String toString() {
		return "city [pin=" + pin + ", name=" + name + "]";
	}
	public city(int pin, String name) {
		super();
		this.pin = pin;
		this.name = name;
	}
}
class pincomparator implements Comparator<city>
{

	@Override
	public int compare(city o1, city o2) {
		
		return Integer.compare(o1.pin, o2.pin);
	}
	
}