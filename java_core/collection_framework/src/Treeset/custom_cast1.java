package Treeset;

import java.util.*;
public class custom_cast1 {

	public static void main(String[] args) {

	TreeSet<Teacher>tree=new TreeSet<Teacher>();
		
		Teacher t1= new Teacher("rohan",25);
		Teacher t2= new Teacher("rakesh",28);
		Teacher t3= new Teacher("aakash",29);
		Teacher t4= new Teacher("sahil",30);
		Teacher t5= new Teacher("gourav",27);
		
		tree.add(t1);
		tree.add(t2);
		tree.add(t3);
		tree.add(t4);
		tree.add(t5);
		
		System.out.println(tree);
		
		
		
	}

}
class Teacher implements Comparable<Teacher>
{
	String name;
	int age;
	public Teacher(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	
	@Override
	public String toString() {
		return "Teacher [name=" + name + ", age=" + age + "]";
	}

	@Override
	public int compareTo(Teacher o) {
		
		//return Integer.compare(this.name.length(), o.name.length()); name length sorted
		//return Integer.compare(this.age,o.age);//asending order
		//return Integer.compare(o.age,this.age);//desending order
		return this.name.compareTo(o.name);
	}
	
}