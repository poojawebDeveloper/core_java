package terminal_operation;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class sort_method_using_comparator {

	public static void main(String[] args) {

		List<employee1>list=new ArrayList<employee1>();
		list.add(new employee1(102,"raj",78000));
		list.add(new employee1(103,"sham",96000));
		list.add(new employee1(104,"sai",38000));
		list.add(new employee1(105,"sham",56000));
		list.add(new employee1(101,"soham",28000));
		
		System.out.println(list);
		
		list.stream()
		.sorted(new salary_comparator())
		.forEach((i)->{
			System.out.println(i);});

		
	}

}
class employee1
{
	int id;
	String name;
	int salary;
	public employee1(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "employee1 [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}
class salary_comparator implements Comparator<employee1>
{

	@Override
	public int compare(employee1 o1, employee1 o2) {
		
		return Integer.compare(o1.salary,o2.salary);
	}
	
}