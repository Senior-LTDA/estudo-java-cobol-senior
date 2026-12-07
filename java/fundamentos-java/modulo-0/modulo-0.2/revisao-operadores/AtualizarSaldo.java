public class AtualizarSaldo {
    public static void main(String[] args) {
        long saldoInicial = 1000;
        long deposito = 200;
        int movimentacoes = 0;

        System.out.println("Saldo inicial: " + saldoInicial);

        while (movimentacoes < 2) {
            saldoInicial += deposito;
            movimentacoes ++;
        }

        System.out.println("Saldo mais movimentações: " + saldoInicial);
    }    
}
