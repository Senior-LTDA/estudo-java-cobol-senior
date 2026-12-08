public class AutorizacaoSaque {
    public static void main(String[] args) {
        boolean contaAtiva = false;
        long saldo = 400;
        long saque = 500;
        boolean saqueIsento = true;

        boolean primeiraExpressao = contaAtiva && saldo >= saque || saqueIsento;
        boolean segundaExpressao = contaAtiva && (saldo >= saque || saqueIsento);

        System.out.println(primeiraExpressao);
        System.out.println(segundaExpressao);

        contaAtiva = true;

        boolean terceiraExpressao = contaAtiva && saldo >= saque || saqueIsento;
        boolean quartaExpressao = contaAtiva && (saldo >= saque || saqueIsento);

        System.out.println(terceiraExpressao);
        System.out.println(quartaExpressao);
    }    
}
