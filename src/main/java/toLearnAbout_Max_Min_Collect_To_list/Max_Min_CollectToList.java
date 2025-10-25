package toLearnAbout_Max_Min_Collect_To_list;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Max_Min_CollectToList {

	public static void main(String[] args) {
List<Integer> numbers=List.of(1,2,3,4,5);
Optional<Integer> maxNumber=numbers.stream()
                                   .max(Integer::compareTo);
maxNumber.ifPresent(System.out::println);
		

Optional<Integer> minNumber=numbers.stream()
                                   .min(Integer::compareTo);
minNumber.ifPresent(System.out::println);

List<String> words=Arrays.asList("I","Love","Java");
List<String> collectedWords = words.stream()
                                   .collect(Collectors.toList());
		System.out.println(collectedWords);
		
	}

}
