import java.util.function.Function;
import java.util.function.Predicate;

public class Lambdas {
    public static void main(String[] args) {
        Predicate<Integer> transactionNumberIsEven = number -> number % 2 == 0;
        // faz a fatoração de um numero positivo
        Function<Integer, Integer> factorialNumber = number -> {
            int result = 1;

            //negativos são entradas inválidas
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

        System.out.println(transactionNumberIsEven.test(4));
        System.out.println(transactionNumberIsEven.test(5));
        System.out.println(transactionNumberIsEven.test(6));

        System.out.println(factorialNumber.apply(1));
        System.out.println(factorialNumber.apply(-1));
        System.out.println(factorialNumber.apply(4));
    }
}
