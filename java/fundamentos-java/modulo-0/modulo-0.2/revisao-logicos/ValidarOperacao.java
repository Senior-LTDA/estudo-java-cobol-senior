public class ValidarOperacao {
    public static void main(String[] args) {
        boolean contaAtiva = true;
        long saldo = 1000;
        long saque = 100;
        boolean contaPrioritaria = false;
        boolean operacaoDentroDoHorario = true;
        boolean contaBloqueada = false;

        boolean saqueLiberado = contaAtiva && saldo > 0 && saldo >= saque;
        boolean atendimentoLiberado = contaPrioritaria || operacaoDentroDoHorario;
        boolean contaEstaLiberada = !contaBloqueada;
        boolean quocienteMaiorQueZero = saldo > 0 && (12 / saldo) > 0;

        System.out.println(saqueLiberado);
        System.out.println(atendimentoLiberado);
        System.out.println(contaEstaLiberada);
        System.out.println(quocienteMaiorQueZero);
    }   
}
