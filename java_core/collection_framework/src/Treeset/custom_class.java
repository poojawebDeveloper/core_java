package Treeset;

import java.util.TreeSet;
public class custom_class {

	public static void main(String[] args) {

		TreeSet<city> set= new TreeSet<city>();

		city city1 = new city(1000,"pune");
		city city2= new city(3000,"satara");
		city city3=new city(2000,"nanded");
		
		set.add(city1);
		set.add(city2);
		set.add(city3);
		
		System.out.println(set);
		
	}

}
class city implements Comparable<city>
{
	int population;
	String name;
	public city(int population, String name) {
		super();
		this.population = population;
		this.name = name;
	}
	@Override
	public int compareTo(city o) {
		System.out.println("*");
		return Integer.compare(this.population, o.population);
	}
	@Override
	public String toString() {
		return "city [population=" + population + ", name=" + name + "]";
	}
	
}