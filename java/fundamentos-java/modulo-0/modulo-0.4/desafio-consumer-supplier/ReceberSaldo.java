import java.util.function.Consumer;
import java.util.function.Supplier;

public class ReceberSaldo {
    public static void main(String[] args) {
        // Esta interface fornece o valor
        Supplier<Integer> saldoInicial = () -> 70;
        
        // Esta interface consome o valor fornecido
        Consumer<Integer> recebeSaldoInicial = valor -> System.out.println("Saldo inicial " + valor + " centavos");
    
        int saldo = saldoInicial.get();
        recebeSaldoInicial.accept(saldo);
    }
}
