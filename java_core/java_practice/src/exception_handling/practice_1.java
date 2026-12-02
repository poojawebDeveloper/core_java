package exception_handling;

public class practice_1 {

	public static void main(String[] args) {

	                try {
		            throw new NullPointerException();
		        } catch (ArithmeticException e) {
		            System.out.println("A");
		        } finally {
		            System.out.println("B");
		        }

		        System.out.println("C");
		
	}

}
