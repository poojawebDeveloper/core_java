package logic_question_stream_api;

import java.util.List;
public class maximum_minimum {

	public static void main(String[] args) {


		List<Integer> list = List.of(10, 20, 30, 40, 50, 60, 70);
	int res=	list.stream()
		.reduce(0,(i,j)->{return i+j;});
	
	System.out.println(res);
	}

}
