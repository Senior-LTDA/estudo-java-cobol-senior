public class Deposito {
    public static void main(String[] args) {
        long deposito = 100;
        long limite = 100;

        boolean igual = deposito == limite;
        deposito += 1;
        boolean acima = deposito > limite;
        deposito -= 2;
        boolean abaixo = deposito < limite;

        System.out.println(igual);
        System.out.println(abaixo);
        System.out.println(acima);
    }
}
