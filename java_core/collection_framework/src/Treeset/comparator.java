package Treeset;

import java.util.*;
public class comparator {

	public static void main(String[] args) {


		TreeSet<bank>tree= new TreeSet<bank>(new namecomparator());
		
		bank b1=new bank("Hdfc",302,"satara");
		bank b2= new bank("axis",809,"pune");
		bank b3= new bank("kotak",996,"mumbai");
		
		tree.add(b1);
		tree.add(b2);
		tree.add(b3);
		
		System.out.println(tree);
		
		
	}

}
class bank
{
	String name;
	int code;
	String branch;
	public bank(String name, int code, String branch) {
		super();
		this.name = name;
		this.code = code;
		this.branch = branch;
	}
	@Override
	public String toString() {
		return "bank [name=" + name + ", code=" + code + ", branch=" + branch + "]";
	}
	
	
}
class namecomparator implements Comparator<bank>
{

	@Override
	public int compare(bank o1, bank o2) {
		
		return o1.name.compareToIgnoreCase(o2.name);
	}

}
class branchcomparator implements Comparator<bank>
{

	@Override
	public int compare(bank o1, bank o2) {
	
		return Integer.compare(o1.name.length(), o2.name.length());
	}
	
}
class codecomparator implements Comparator<bank>
{

	@Override
	public int compare(bank o1, bank o2) {
		
		return Integer.compare(o1.code, o2.code);
	}
	
}