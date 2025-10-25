package enums;

public class EnumTest {

	public static void main(String[] args) {
		  LearnEnum colour = LearnEnum.RED;
	        System.out.println("Selected colour: " + colour);

	        // Loop through all values
	        System.out.println("All colours:");
	        for (LearnEnum c : LearnEnum.values()) {
	            System.out.println(c);	}

}
}