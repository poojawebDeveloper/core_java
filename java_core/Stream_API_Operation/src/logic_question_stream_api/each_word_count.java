package logic_question_stream_api;
import java.util.List;
public class each_word_count {

	public static void main(String[] args) {


		List<String> list = List.of(
			    "java", "python", "spring", "java",
			    "hibernate", "python", "javascript");
		
		list.stream()
		.filter((i)->{   return i.length()>5;})
		.forEach((i)->{	System.out.println(i.toUpperCase());});
	}

}
