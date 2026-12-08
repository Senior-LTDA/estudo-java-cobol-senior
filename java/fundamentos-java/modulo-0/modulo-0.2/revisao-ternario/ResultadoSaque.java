public class ResultadoSaque {
    public static void main(String[] args) {
        long saldo = 1000;
        long saque = 300;

        String mensagemOperacao = saldo >= saque ? "Saque realizado com sucesso" : "O valor de saque não pode ser maior do que o valor de saldo";

        System.out.println(mensagemOperacao);
    }    
}
