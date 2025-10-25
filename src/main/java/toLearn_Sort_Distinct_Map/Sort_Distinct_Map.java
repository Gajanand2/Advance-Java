package toLearn_Sort_Distinct_Map;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sort_Distinct_Map {
public static void main(String[] args) {
	List<Integer> numbers=List.of(1,2,3,4,5);
	List<Integer> sortedNumbers=numbers.stream()
	                                   .sorted()
	                                   .collect(Collectors.toList());
System.out.println("Sorted Numbers"+sortedNumbers);	

List<String> words=Arrays.asList("I","Love","Java","Java");
List<String> distinctItems = words
                             .stream()
                             .distinct()
                             .collect(Collectors.toList());
		System.out.println(distinctItems);

		
		List<String> upperCase = words
				          .stream().map(String::toUpperCase)
                          .collect(Collectors.toList());
        System.out.println(upperCase);


}
}
