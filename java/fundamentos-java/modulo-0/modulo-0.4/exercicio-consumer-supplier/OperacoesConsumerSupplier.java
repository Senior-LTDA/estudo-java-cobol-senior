import java.util.function.Consumer;
import java.util.function.Supplier;

public class OperacoesConsumerSupplier {
    public static void main(String[] args) {
        Supplier<Integer> obterTarifa = () -> 50;
        Consumer<Integer> receberTarifa = tarifa -> System.out.println("Tarifa " + tarifa + " centavos");

        int tarifa = obterTarifa.get();
        receberTarifa.accept(tarifa);
    }
}
