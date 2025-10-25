package advanceJava;

public class MathAndRandomClass {
public static void main(String[] args) {
	System.out.println(Math.abs(-88));
	System.out.println(Math.ceil(88.05));
	System.out.println(Math.floor(88.05));
	System.out.println(Math.round(88.05));

	for (int i = 0; i < 10; i++) {
		int random=(int) Math.round(Math.random()*100);
		System.out.println(random);
	}
	
}
}
