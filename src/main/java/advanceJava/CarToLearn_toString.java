package advanceJava;

public class CarToLearn_toString {
int noOfWheels;
String company;


public CarToLearn_toString( int noOfWheels , String company ) {
    this.noOfWheels = noOfWheels;
    this.company = company;
}
@Override
public String toString() {
    return "Car [Company=" + company + ", Number of Wheels=" + noOfWheels + "]";
}
public static void main(String[] args) {
    CarToLearn_toString car = new CarToLearn_toString(4,"Audi");

	System.out.println(car);
	
}
}

