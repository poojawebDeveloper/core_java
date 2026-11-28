package exception_handling;

public class a1 {

	public static void main(String[] args) {


		System.out.println("hello");
		System.out.println("good morning");
		try {
		System.out.println(10/0);
		}catch(ArithmeticException e){
			System.out.println("handle the exception");
		}
		System.out.println("pune");
	}

}


