public class SobrecargaCentavos {
    public static void main(String[] args) {
        int tresValores = 0;
        int doisValores = 0;

        doisValores = somarCentavos(30, 30);
        tresValores = somarCentavos(30, 30, 30);

        System.out.println("O valor da soma de dois valores é: " + doisValores);
        System.out.println("O valor da soma de tres valores é: " + tresValores);
    }

    public static int somarCentavos(int valor1, int valor2) {
        return valor1 + valor2;
    }

    public static int somarCentavos(int valor1, int valor2, int valor3) {
        return valor1 + valor2 + valor3;
    }
}
