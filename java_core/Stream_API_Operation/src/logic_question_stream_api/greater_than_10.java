package logic_question_stream_api;

import java.util.List;
public class greater_than_10 {

	public static void main(String[] args) {


		List<Integer> list = List.of(5, 12, 8, 21, 30, 7, 16, 40);
		list.stream()
		.filter((i)->{ return i>10;})
		.forEach((i)->{ System.out.println(i*i);});
			}

}

