package nestedAndInnerClasses;

public class Car {
	private int noOfDoors;

	void repair() {
		Tyre t = new Tyre();
	}
	private static class Tyre {
		private double width;

	}

}
