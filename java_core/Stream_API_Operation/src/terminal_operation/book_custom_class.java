package terminal_operation;
import java.util.List;
import java.util.ArrayList;
public class book_custom_class {

	public static void main(String[] args) {

/*
 * using stream API sort method using comparator interface
 * sorted method is itermidiate method which is going to accept comparator 
 * we will sort the element base on the specific order given in the comparator
 */
		
		List<book1>list=new ArrayList<book1>();
		list.add(new book1(500,"secrete","abcd"));
		list.add(new book1(900,"shyamachi aai","saneguruji"));
		list.add(new book1(200,"the mind set","cyz"));
	     list.add(new book1(150,"shod","vhok"));
        list.add(new book1(2000,"java","gems"));
        
        System.out.println(list);
        
        list.stream()
        .sorted()
        .forEach((i)->{
        	System.out.println(i);
        });
        
		
	}

}
class book1 implements Comparable<book1>
{
	int page;
	String name;
	String author;
	public book1(int page, String name, String author) {
		super();
		this.page = page;
		this.name = name;
		this.author = author;
	}
	@Override
	public String toString() {
		return "book [page=" + page + ", name=" + name + ", author=" + author + "]";
	}
	@Override
	public int compareTo(book1 o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name);
	}
	//@Override
//	public int compareTo(book1 o) {
//		
//		return Integer.compare(this.page, o.page);
//	}
	
}