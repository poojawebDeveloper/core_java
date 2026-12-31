package logic_question_stream_api;

import java.util.Comparator;
import java.util.List;
public class second_heights_number {

	public static void main(String[] args) {


		List<Integer> list = List.of(10, 25, 30, 15, 40, 25, 10, 50);
		list.stream()
		.sorted(new desc())
		.limit(2)
		.skip(1)
		.forEach((i)->{ System.out.println(i);});
	}

}
class desc implements Comparator<Integer>
{

	@Override
	public int compare(Integer o1, Integer o2) {
		// TODO Auto-generated method stub
		return Integer.compare(o2, o1);
	}
	
}