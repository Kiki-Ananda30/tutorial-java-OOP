import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        String filePath = "C:\\Users\\User\\tutorial java OOP\\How-to-READ-FILES-with-Java\\poem.txt";

        // BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) { // ? In try catch
                                                                                             // ? BufferedReader is
                                                                                             // ? automatically closed

            String line;

            // ? per line
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

            int data;
            // ? per character
            while ((data = bufferedReader.read()) != -1) {
                char character = (char) data;
                System.out.print(character);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File cannot be found");
        } catch (IOException e) {
            System.err.println("Something went");
        }

        // bufferedReader.close();
    }
}
