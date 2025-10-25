package methodReferences;

import java.util.List;

public class TestingMethodReferences {

	public static void main(String[] args) {
		List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);

		// Normal Use
		numbers.stream()
		       .filter(num -> num % 2 == 0)
		       .forEach(num -> System.out.println(num));

		// Method Reference Use
		numbers.stream()
		       .filter(num -> num % 2 == 0)
		       .forEach(System.out::println);

		//Normal Sum
		int sum = numbers.stream()
				         .reduce(0, (a, b) -> a + b);
		System.out.println(sum);
		
		//Method Reference Sum
		 sum = numbers.stream()
		         .reduce(0, Integer::sum);
        System.out.println(sum);

		
	}

}
