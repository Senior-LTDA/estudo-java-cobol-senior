public class main {
    public static void main(String[] args) {
        System.out.println(somarAte(4));
    }

    public static int somarAte(int numero) {
        if (numero == 0) {
            return 0;
        }

        return numero + somarAte(numero -1);
    }
}
