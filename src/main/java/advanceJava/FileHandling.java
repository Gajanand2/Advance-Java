package advanceJava;

import java.io.FileWriter;
import java.io.IOException;

public class FileHandling {

	public static void main(String[] args) {
		String fileName = "Test.txt";
		try (FileWriter writer = new FileWriter(fileName)) {
			writer.write("HAHA");
			writer.flush();
			System.out.println("File Written");
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
