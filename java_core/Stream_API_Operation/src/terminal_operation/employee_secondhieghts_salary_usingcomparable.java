package terminal_operation;
import java.util.List;
import java.util.ArrayList;

public class employee_secondhieghts_salary_usingcomparable {

	public static void main(String[] args) {


		List<empl4>list= new ArrayList<empl4>();
		list.add(new empl4(55,"sham",64000));
		list.add(new empl4(48,"raj",99000));
		list.add(new empl4(65,"ajay",84000));
		list.add(new empl4(63,"akshay",78000));
		list.add(new empl4(78,"amol",34000));
		
		System.out.println(list);
		
		list.stream()
		.sorted()
		.limit(2)
		.skip(1)
		.forEach((i)->{System.out.println(i);});
		
		
	}

}
class empl4 implements Comparable<empl4>
{
	int id;
	String name;
	int salary;
	public empl4(int id, String name, int salary) {
		super();
		this.id = id;
		
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "empl4 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	@Override
	public int compareTo(empl4 o) {
		
		return Integer.compare(this.salary, o.salary);
	}
	
}