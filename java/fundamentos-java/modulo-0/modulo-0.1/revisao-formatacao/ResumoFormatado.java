import java.util.Locale;

public class ResumoFormatado {
    public static void main(String[] args) {
        String nome = "Daniel";
        int quantidadeMovimentacao = 5;
        long centavos = 100;
        Locale brasil = Locale.of("pt", "BR");
        double temperatura = 30;

        String nomeEMovimentacao = String.format("Nome: %s Movimentação: %d", nome, quantidadeMovimentacao);
        System.out.println(nomeEMovimentacao);

        System.out.printf("Saldo em centavos: %d %n", centavos);

        System.out.printf(brasil, "Temperatura: %.1f ºC %n", temperatura);
    }
}
