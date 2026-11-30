public class DescreverMovimentacao {
    public static void main(String[] args) {
        System.out.println(descreverMovimentacao(40));
        System.out.println(descreverMovimentacao(40, "saque"));
    }
    
    public static String descreverMovimentacao(int valor) {
        return "O valor da movimentação é de " + valor + " centavos";
    }

    public static String descreverMovimentacao(int valor, String descricaoMovimentacao) {
        return "Foi feita a movimentação de " + descricaoMovimentacao + " no valor de " + valor + " centavos";
    }
}
