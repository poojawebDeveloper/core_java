package Treeset;

import java.util.*;
public class book_comparable {

	public static void main(String[] args) {
    
		TreeSet<Book>tree=new TreeSet<Book>();

		Book b1= new Book(200,300.00,"shyamach aai");
		Book b2= new Book(500,150.25,"Bhagvatgeeta");
		Book b3= new Book(300,129.56,"secrete");
		
		tree.add(b1);
		tree.add(b2);
		tree.add(b3);
		
		System.out.println(tree);
		
	}

}
class Book implements Comparable<Book>
{
	int page;
	double prize;
	String name;
	public Book(int page, double prize, String name) {
		super();
		this.page = page;
		this.prize = prize;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Book [page=" + page + ", prize=" + prize + ", name=" + name + "]";
	}
	@Override
	
	
	public int compareTo(Book o) {
		
		return Double.compare(this.prize, o.prize);
	}
	
}