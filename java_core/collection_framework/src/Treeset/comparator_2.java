package Treeset;

import java.util.*;
public class comparator_2 {

	public static void main(String[] args) {


		TreeSet<collage>tree= new TreeSet<collage>();
		collage c1= new collage("mit",203,"pune");
		collage c2= new collage("potdar",899,"kothrud");
		collage c3= new collage("bharati",7554,"katraj");
		
		tree.add(c1);
		tree.add(c2);
		tree.add(c3);
		
		System.out.println(tree);
		
		
	}

}
class collage implements Comparable<collage>
{
	String name;
	int id;
	String location;
	public collage(String name, int id, String location) {
		super();
		this.name = name;
		this.id = id;
		this.location = location;
	}
	
	@Override
	public String toString() {
		return "collage [name=" + name + ", id=" + id + ", location=" + location + "]";
	}

	@Override
	public int compareTo(collage o) {
		
		return Integer.compare(this.id, o.id);
	}
	
}