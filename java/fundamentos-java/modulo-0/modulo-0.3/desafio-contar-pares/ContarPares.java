public class ContarPares {
    public static void main(String[] args) {
        int pares = 0;
        int somaImpares = 0;

        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                pares += 1;
            } else {
                somaImpares += i;
            }
        }

        System.out.println("quantidade de numeros pares é: " + pares);
        System.out.println("a soma dos valores impares é: " + somaImpares);
    }
}
