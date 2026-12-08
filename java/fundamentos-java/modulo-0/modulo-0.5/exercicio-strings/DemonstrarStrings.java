public class DemonstrarStrings {
    public static void main(String[] args) {
        String saldo = "saldo";
        StringBuilder relatorio = new StringBuilder();

        saldo.concat("disponível");
        System.out.println(saldo);

        String descricao = saldo.concat(" disponível");
        System.out.println(descricao);

        relatorio.append("Transferência feita no valor de: ");
        relatorio.append(1200);
        relatorio.append(" centavos");

        System.out.println(relatorio.toString());
    }
}
