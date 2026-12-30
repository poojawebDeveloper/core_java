package terminal_operation;

import java.util.List;

public class allmatch {

	public static void main(String[] args) {


		/*
		 * anymatch<predicate>
		 * allmatch<<predicate>
		 * nonematch<predicate>
		 */
		
	boolean res=List.of(45,12,17,18,19,21,26)
		.stream()
		.anyMatch((i)->{
			return i>20;});
        System.out.println(res);
        System.out.println("************************");
        boolean res1=List.of(45,12,17,18,19,21,26)
        		.stream()
        		.allMatch((i)->{
        			return i>20;});
                System.out.println(res1);
                System.out.println("************************");             
                boolean res3=List.of(45,12,17,18,19,21,26)
                		.stream()
                		.noneMatch((i)->{
                			return i>20;});
                        System.out.println(res3);
                       
		
	}

}
