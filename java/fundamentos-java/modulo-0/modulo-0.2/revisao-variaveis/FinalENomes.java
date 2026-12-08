public class FinalENomes {
    static final int LIMITE_DE_CONTA = 3;
    static long saldo = 0;

    public static void main(String[] args) {

        saldo = depositar(40);
        saldo = depositar(40);

        System.out.println(saldo);
    }

    public static long depositar(long valor) {
        return saldo += valor;
    }
}
