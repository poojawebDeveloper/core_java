package java_core;

public class encapsulation {

	public static void main(String[] args) {


		student s= new student();
		s.setprn("202505694", "pass");
		System.out.println(s.getresult());
		
	}

}
class student
{
 private String  result;
 
 public void setprn( String prn,String r)
 {
	 if(prn.equals("202505693"))
	 {
		 this.result=r;
	 }
	 else
	 {
		 System.out.println("fail");
	 }
	 
 }
public String getresult()
{
	return this.result;
}
	
}