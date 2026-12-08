public class TransacoesArray {
    public static void main(String[] args) {
        long[] valores = {100,300,898,200,357};
        long total = 0;
        
        for (long valor : valores) {
            total += valor;
            System.out.println("Valor adicionado: " + valor + " centavos");
        }

        System.out.println("Valor total: " + total + " centavos");
    }
}