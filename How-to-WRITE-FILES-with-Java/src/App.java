import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class App {
    public static void main(String[] args) throws Exception {
        String filePath = "C:\\Users\\User\\OneDrive\\Desktop\\Text.txt";
        String textContent = "I like coffee\nIt's really good\nJust like java";

        try (FileWriter fileWriter = new FileWriter(filePath)) {
            fileWriter.write(textContent);
            System.out.println("File has been written");
        } catch (FileNotFoundException e) {
            System.err.println("The specified file location could not be found");
        } catch (IOException e) {
            System.err.println("Could not write file");
        }

    }
}
