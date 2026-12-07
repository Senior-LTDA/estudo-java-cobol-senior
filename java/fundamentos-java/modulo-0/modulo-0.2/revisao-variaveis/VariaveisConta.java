public class VariaveisConta {
    public static void main(String[] args) {
        String titular = "Daniel";
        long saldo = 200;
        boolean status = true;
        var descricaoMovimentacao = "deposito";
        long deposito = 100;

        saldo += deposito;

        System.out.printf("Titular da conta: %s %n", titular);
        System.out.printf("Status da conta: %s %n", status? "ativa":"desativada");
        System.out.printf("Saldo da conta: %d %n", saldo);
        System.out.printf("Tipo de movimentação: %s %n", descricaoMovimentacao);
    }
}
