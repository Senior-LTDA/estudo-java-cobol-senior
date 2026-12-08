public class Autorizacao {
    public static void main(String[] args) {
        long valorCentavos = 1000;
        int quantidadeParcelas = 10;
        char codigoStatus = 'A';
        boolean aprovado = true;
        String descricao = "Pagamento autorizado com sucesso!";

        System.out.println("Segue os dados do pagamento.");
        System.out.println("Valor em centavos: " + valorCentavos);
        System.out.println("Quantidade de parcelas: " + quantidadeParcelas + "x sem juros");
        System.out.println("Código de status: " + codigoStatus);
        System.out.println("Statuso do pagamento: " + (aprovado ? "aprovado" : "reprovado"));
        System.out.println("Descrição do pagamento: " + descricao);
    }
}
