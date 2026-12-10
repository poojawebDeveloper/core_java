package TreeMap;

import java.util.Comparator;
import java.util.TreeMap;

public class custom_class {

	public static void main(String[] args) {

		TreeMap<employee,Integer>map=new TreeMap<employee,Integer>(new salarycomparator ());
		
		employee emp1=new employee(45000,"abc");
		employee emp2=new employee(95000,"xyz");
		employee emp3=new employee(22220,"lkm");
		employee emp4=new employee(22220,"pkm");
		
		map.put(emp1, 25);
		map.put(emp2, 25);
		map.put(emp3, 78);
		map.put(emp4, 89);
		
		System.out.println(map);
		
}

}
class employee
{
	int salary;
	String name;
	public employee(int salary, String name) {
		super();
		this.salary = salary;
		this.name = name;
	}
	@Override
	public String toString() {
		return "employee [salary=" + salary + ", name=" + name + "]";
	}
	

}
class salarycomparator implements Comparator<employee>
{

	@Override
	public int compare(employee o1, employee o2) {
		
		return Integer.compare(o1.salary, o2.salary);
	}
	
}