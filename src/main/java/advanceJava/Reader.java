package advanceJava;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Reader {

    public static void main(String[] args) {
        String fileName = "Test.txt";

        try (FileReader reader = new FileReader(fileName)) {
            int a;
            while ((a = reader.read()) != -1) {
                System.out.print((char) a);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fileName);
        }
    }
}
