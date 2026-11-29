import java.util.function.Predicate;

public class ValidacoesComReferencia {
    public static void main(String[] args) {
        Predicate<Integer> positivo = ValidacoesComReferencia::ehPositivo;

        System.out.println(positivo.test(2));
        System.out.println(positivo.test(0));
        System.out.println(positivo.test(-1));
    }

    public static boolean ehPositivo(int numero) {
        return numero > 0;
    }
}