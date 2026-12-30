package terminal_operation;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class employee_second_heights_salary {

	public static void main(String[] args) {

		List<empl>list=new ArrayList<empl>();
		list.add(new empl(55,"sham",64000));
		list.add(new empl(48,"raj",99000));
		list.add(new empl(65,"ajay",84000));
		list.add(new empl(63,"akshay",78000));
		list.add(new empl(78,"amol",34000));
		
		System.out.println(list);
		list.stream()
		.sorted(new salary_desc())
		.limit(2)
		.skip(1)
		.forEach((i)->{ System.out.println(i);});
		

		
	}

}
class empl
{
	int id;
	String name;
	int salary;
	public empl(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "empl [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}
class salary_desc implements Comparator<empl>
{

	@Override
	public int compare(empl o1, empl o2) {
		
		return Integer.compare(o2.salary, o1.salary);
	}
	
}