package terminal_operation;
import java.util.List;
import java.util.ArrayList;

public class sort_method_using_lambda_comarator {

	public static void main(String[] args) {

		List <product>list=new ArrayList<product>();
		list.add(new product(45,"parle-g",10));
		list.add(new product(46,"good-day",20));
		list.add(new product(47,"twenty-twenty",15));
		list.add(new product(48,"happy-happy",43));
		list.add(new product(49,"marry-gold",50));
		
		System.out.println(list);
		
		list.stream()
		.sorted((o1,o2)->{
			//return Integer.compare(o2.id, o1.id);})
			return o1.name.compareToIgnoreCase(o2.name);})
		.forEach((i)->{
			System.out.println(i);});
		

		
	}

}
class product
{
	int id;
	String name;
	int prize;
	public product(int id, String name, int prize) {
		super();
		this.id = id;
		this.name = name;
		this.prize = prize;
	}
	@Override
	public String toString() {
		return "product [id=" + id + ", name=" + name + ", prize=" + prize + "]";
	}
	
}