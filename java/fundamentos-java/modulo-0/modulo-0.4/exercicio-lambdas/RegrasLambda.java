import java.util.function.Function;
import java.util.function.Predicate;

public class RegrasLambda {
    public static void main(String[] args) {
        Predicate<Integer> isTransactionPositive = val -> val > 0;
        Function<Integer, Integer> taxCharger = valueCents -> valueCents + 40;


        System.out.println(isTransactionPositive.test(2));
        System.out.println(isTransactionPositive.test(0));
        System.out.println(isTransactionPositive.test(-2));

        System.out.println(taxCharger.apply(20));
        System.out.println(taxCharger.apply(10));
        System.out.println(taxCharger.apply(40));
    }
}
