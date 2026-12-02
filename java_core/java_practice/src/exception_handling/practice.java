package exception_handling;

public class practice {

	public static void main(String[] args) {


		        try {
		            System.out.println("A");
		            throw new NullPointerException();
		        }
		        catch (ArithmeticException e) {
		            System.out.println("B");
		        }
		        finally {
		            System.out.println("C");
		        }

		        System.out.println("D");
		    
		
	}

}
