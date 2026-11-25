public class Troco {
    public static void main() {
        int total = 25;
        int valorMoeda = 25;
        int qtdMoedas;
        int centavosRestantes;

        qtdMoedas = total / valorMoeda;
        centavosRestantes = total % valorMoeda;

        System.out.println("Quantidades de moedas de " + valorMoeda + " centavos necessária: " + qtdMoedas);
        System.out.println("Centavos restantes: " + centavosRestantes);

    }
}