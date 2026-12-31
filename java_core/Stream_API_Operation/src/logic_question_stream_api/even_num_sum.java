package logic_question_stream_api;

import java.util.List;

public class even_num_sum {

	public static void main(String[] args) {


		List<Integer> list = List.of(10, 15, 20, 25, 30, 35, 40);
			int res=	list.stream()
				.filter((i)->{return i%2==0;})
				.reduce(0,(i,j)->{return i+j;});
				//.forEach((i)->{ System.out.println(i);});
			
			System.out.println(res);
		
	}

}
