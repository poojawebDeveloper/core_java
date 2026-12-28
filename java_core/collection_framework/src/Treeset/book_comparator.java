package Treeset;

import java.util.*;
public class book_comparator {

	public static void main(String[] args) {

		TreeSet<book_12>tree = new TreeSet<book_12>(new bookname());
		
		book_12 b1= new book_12(200,156.33,"secrete");
		book_12 b2= new book_12(400,200.00,"shyamachi aai");
		book_12 b3 = new book_12(300,100.20,"change mindset");
		
		tree.add(b1);
		tree.add(b2);
		tree.add(b3);
		
		System.out.println(tree);
		

	}

}
class book_12
{
	int page;
	double prize;
	String name;
	public book_12(int page, double prize, String name) {
		super();
		this.page = page;
		this.prize = prize;
		this.name = name;
	}
	@Override
	public String toString() {
		return "book_12 [page=" + page + ", prize=" + prize + ", name=" + name + "]";
	}
	
	
}
class pagecomparator implements Comparator <book_12>
{

	@Override
	public int compare(book_12 o1, book_12 o2) {
		
		return Integer.compare(o1.page, o2.page);
	}
	
}
class prizecomparator implements Comparator<book_12>
{

	@Override
	public int compare(book_12 o1, book_12 o2) {
		
		return Double.compare(o1.prize, o2.prize);
	}
	
}
class bookname implements Comparator <book_12>
{

	@Override
	public int compare(book_12 o1, book_12 o2) {
		
		return o1.name.compareToIgnoreCase(o2.name);
	}
	
}