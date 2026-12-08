public class ConsultarReferencia {
    public static void main(String[] args) {
        String pagamento = "Pagamento 0934 concluído com sucesso";
        int tamanhoString = pagamento.length();
        char primeiroCaractere = pagamento.charAt(0);
        char ultimoCaractere = pagamento.charAt(pagamento.length() - 1);

        System.out.println(pagamento);
        System.out.println(tamanhoString);
        System.out.println(primeiroCaractere);
        System.out.println(ultimoCaractere);
    }    
}
