package filterAndReduce;

import java.util.List;
import java.util.function.Consumer;

public class TestingFilterAndReduce {

	public static void main(String[] args) {
List<String> fruits=List.of("Mango", "Banana", "Chikoo", "Berry", "Fig", "Amba") ;
	System.out.println(fruits.size());
	
	for (String fruit : fruits) {
		System.out.println(fruit);
	}
	System.out.println("Printing Fruits Using stream");

	fruits.stream().forEach(new Consumer<String>() {
		
		@Override
		public void accept(String fruit) {
			System.out.println(fruit);
		}
	});
	System.out.println("Printing Fruits Using Filter");
	
	fruits.stream()
	      .filter(fruit->fruit.endsWith("o"))
	     .forEach(fruit->System.out.println(fruit));
	
	
	
	
	
	
	
	}

}
