package exception_handling;

public class a2 {

	public static void main(String[] args) {


		int age=17;
		
		try {
			if(age<18)
			{
				System.out.println("upage");
			}
			else
			{
				System.out.println("allowing voting");
			}
		}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		System.out.println("allowing done....");

	}

}
