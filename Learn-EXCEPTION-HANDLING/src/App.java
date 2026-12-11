import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter an integer number = ");
            int number = scanner.nextInt();
            System.out.println(number);
            scanner.nextLine();
        } catch (ArithmeticException e) {
            System.err.println("YOU CAN'T DIVIDE BY ZERO!");
        } catch (InputMismatchException e) {
            System.err.println("THAT WASN'T AN INTEGER NUMBER!");
        } catch (Exception e) {
            // * Safety net
            System.err.println("SOMETHING WENT WRONG.");
        } finally {
            scanner.close();
            System.out.println("finally block always executes.");
        }

    }
}
