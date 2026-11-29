import java.util.function.Function;

public class ReferenciaMetodo {
    public static void main(String[] args) {
        Function<Integer, Integer> tarifa = numero -> acrescentaTarifa(numero);
        Function<Integer, Integer> tarifa2 = ReferenciaMetodo::acrescentaTarifa;

        System.out.println(tarifa.apply(100));
        System.out.println(tarifa2.apply(100));
    }

    public static int acrescentaTarifa(int numero) {
        return numero + 50;
    }
}