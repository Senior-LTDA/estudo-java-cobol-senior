public class FatorialRecursivo {
    public static void main(String[] args) {
        System.out.println(calculoFatorial(4));
        System.out.println(calculoFatorial(1));
        System.out.println(calculoFatorial(0));
    }

    public static int calculoFatorial(int numero) {
        if (numero < 0) {
            return 0;
        }

        if (numero == 1 || numero == 0) {
            return 1;
        }

        return numero * calculoFatorial(numero - 1);
    }
}