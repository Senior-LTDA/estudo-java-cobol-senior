public class ExtrairReferencia {
    public static void main(String[] args) {
        String numeroTransacao = "PIX-5842-2026";
        String identificador = numeroTransacao.substring(4, 8);
        String ano = numeroTransacao.substring(9);

        System.out.println(numeroTransacao);
        System.out.println(identificador);
        System.out.println(ano);
    }    
}
