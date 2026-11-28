package collection_framework;

public class a2 {

	public static void main(String[] args) {


		student s= new student(22,"abc");//depend hash code is memory refernce
		student s1= new student(22,"abc");
		student s2= new student(22,"abc");
		
		System.out.println(s.hashCode());//unique value of each object 
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		student stud= new student(27,"mkl");
		student stud1=stud;
		student stud2=stud1;
		
		
		
		System.out.println(stud.hashCode());//each object one hashcode because creating new keyword one object
		System.out.println(stud1.hashCode());
		System.out.println(stud2.hashCode());
		
		
		

		
	}

}
class student
{
	int id;
	String name;
	
	public student(int i,String n)
	{
		this.id=i;
		this.name=n;
	}
}