package terminal_operation;

import java.util.List;
import java.util.ArrayList;

public class custom_class {

	public static void main(String[] args) {


		List<employee>list=new ArrayList<employee>();
		list.add(new employee(1,"ajay",50000));
		list.add(new employee(2,"raj",80000));
		list.add(new employee(3,"ram",40000));
		list.add(new employee(4,"sham",35000));
		list.add(new employee(5,"sai",95000));
		
		System.out.println(list);
		list.stream()
		.filter((i)->{return i.salary>=50000;})
		.forEach((i)->{System.out.println(i);});
		
		

	}

}
class employee
{
	int id;
	String name;
	int salary;
	public employee(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}