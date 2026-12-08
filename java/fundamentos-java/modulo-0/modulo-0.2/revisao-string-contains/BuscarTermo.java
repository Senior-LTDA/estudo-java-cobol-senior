public class BuscarTermo {
    public static void main(String[] args) {
        String transacao = "Pagamento no CRÉDITO aprovado";
        boolean termo = transacao.contains("CRÉDITO");
        boolean termoLowercase = transacao.contains(transacao.substring(13,21).toLowerCase());
        boolean reprovado = transacao.contains("reprovado");

        System.out.println(termo);
        System.out.println(termoLowercase);
        System.out.println(reprovado);
    }
}
