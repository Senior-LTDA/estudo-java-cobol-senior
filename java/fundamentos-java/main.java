import java.util.function.Function;

public class main {
    public static void main(String[] args) {
        Function<Integer, Integer> factorialNumber = number -> {
            int result = 1;

            if (number < 0) {
                return 0;
            }

            if (number == 0 || number == 1) {
                return 1;
            }

            for (int i = 1; i <= number; i++) {
                result *= i;
            }

            return result;
        };

        // System.out.println(factorialNumber.apply(1));
        // System.out.println(factorialNumber.apply(-1));
        System.out.println(factorialNumber.apply(4));
    }
}
