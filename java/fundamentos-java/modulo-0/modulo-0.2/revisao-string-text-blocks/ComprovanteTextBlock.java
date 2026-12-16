public class ComprovanteTextBlock {
    public static void main(String[] args) {
        String jsonTransacao = """
            {
                "tipo": "corrente",
                "conta": "0123456",
                "valorCentavos": 2000
            }""";
        String cabecalho = """
            Título do comprovante: Mercado Livre SA
            Instituição: Itaú
            Conta: 0123456""";

        System.out.println("Imprimindo jsonTransacao: " + jsonTransacao);
        System.out.println("Imprimindo quantidade de linhas de cabeçalho: " + cabecalho.split("\n").length);

    }    
}
