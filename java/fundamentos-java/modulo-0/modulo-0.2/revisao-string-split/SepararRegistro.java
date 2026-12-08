public class SepararRegistro {
    public static void main(String[] args) {
        String transacao = "PIX,TRX-5842,12500,APROVADO";
        String[] transacaoSplited = transacao.split(",");
        String data = "2026-12-08";
        String[] dataSplited = data.split("-");

        System.out.println("Linha original: " + transacao);
        System.out.println("Quantidade de campos: " + transacaoSplited.length);

        for (int i = 0; i < transacaoSplited.length; i++) {
            System.out.println("Campo " + (i + 1) + ": " + transacaoSplited[i]);
        }

        for (int i = 0; i < dataSplited.length; i++) {
            System.out.println("Campo " + (i + 1) + ": " + dataSplited[i]);
        }
    }    
}
