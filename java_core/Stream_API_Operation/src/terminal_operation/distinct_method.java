package terminal_operation;

import java.util.List;

public class distinct_method {

	public static void main(String[] args) {


		List<Integer>list=List.of(11,11,12,15,17,17,17,11,19,13);
		
		list.stream()
		.distinct()
		.forEach((i)->{
			System.out.println(i);});
	}

}
