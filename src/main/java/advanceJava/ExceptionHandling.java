package advanceJava;

public class ExceptionHandling {

	public static void main(String[] args) {

		System.out.println(accept("Gaju-P"));

	}

	public static String accept(String name) throws IllegalArgumentException {
		if (name.contains("-")) {
			throw new IllegalArgumentException();

		} 
		return name;

	}

}
