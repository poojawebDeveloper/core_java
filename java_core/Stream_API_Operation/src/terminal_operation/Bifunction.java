package terminal_operation;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;

public class Bifunction {

	
	

	public static void main(String[] args) {

		/*
		 * 
		 */

		BiFunction<String ,Double,Integer>function=(s1,s2)->{
			return s1.length()+s2.intValue();
		};
		System.out.println(function.apply("java", 90.23));
		
		int salary=1_00_000;
		
		System.out.println(salary);
		
		BinaryOperator<Integer>op=(o1,o2)->{
			return o1+o2;};
			System.out.println(op.apply(20, 26));
	}

	
}
