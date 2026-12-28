package terminal_operation;

import java.util.List;
import java.util.ArrayList;

public class book_class {

	public static void main(String[] args) {


		List <book>list= new ArrayList<book>();
		
		list.add(new book(500,"secrete","abcd"));
		list.add(new book(900,"shyamachi aai","saneguruji"));
		list.add(new book(200,"the mind set","cyz"));
	     list.add(new book(150,"shod","vhok"));
        list.add(new book(2000,"java","gems"));
        
        System.out.println(list);
        
        list.stream()
        .filter((i)->{return i.page>300;})
        .forEach((i)->{System.out.println(i);});
        
	}
}
class book
{
	int page;
	String name;
	String author;
	public book(int page, String name, String author) {
		super();
		this.page = page;
		this.name = name;
		this.author = author;
	}
	@Override
	public String toString() {
		return "book [page=" + page + ", name=" + name + ", author=" + author + "]";
	}
	
}