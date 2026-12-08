public class DesafioAtualizarSaldo {
    public static void main(String[] args) {
        long saldoInicial = 1000;
        long deposito = 200;

        // A diferença entre essas atribuições é que a segunda é uma forma mais curta que o Java oferece para fazer a mesma coisa da primeira atribuição.
        saldoInicial = saldoInicial + deposito;
        saldoInicial += deposito;

        System.out.println("Saldo inicial mais depoistos: " + saldoInicial);
    }    
}
