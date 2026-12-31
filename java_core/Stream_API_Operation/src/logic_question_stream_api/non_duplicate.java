package logic_question_stream_api;
import java.util.List;
public class non_duplicate {

	public static void main(String[] args) {


		List<Integer> list = List.of(10, 25, 30, 15, 40, 25, 10, 50);
		list.stream()
		.distinct()
		.count();
		
		
	}

}
