// import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        // * varargs = allow a method to accept a varying # of arguments
        // *                  makes methods more flexible, no need for overloaded methods
        // *                  java will pack the arguments into an array
        // *                  ... (ellipsis)

        System.out.println(add(1, 3, 6, 4));

        System.out.println(avarage(2, 8, 5, 14, 3));
    }

    static int add(int... numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
            
        }
        return sum;
    }

    static double avarage(double... numbers) {
        double sum = 0;

        if (numbers.length == 0) {
            return 0;
        }

        for (double number : numbers) {
            sum += number;
        }
        return sum / numbers.length;
    }
}
