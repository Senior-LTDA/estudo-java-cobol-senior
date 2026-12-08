public class CompararSaldo {
    public static void main(String[] args) {
        long saldo = 1000;
        long saque = 1000;
        
        
        boolean igual = saldo == saque;
        saque += 1;
        boolean diferente = saldo != saque;
        boolean menor = saldo < saque;
        boolean maior = saldo > saque;
        boolean menorIgual = saldo <= saque;
        boolean maiorIgual = saldo >= saque;


        System.out.println(igual);
        System.out.println(diferente);
        System.out.println(menor);
        System.out.println(maior);
        System.out.println(menorIgual);
        System.out.println(maiorIgual);
    }
}
