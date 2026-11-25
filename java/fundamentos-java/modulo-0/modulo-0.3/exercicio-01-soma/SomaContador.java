public class SomaContador {
    public static void main(String[] args) {
        
        int soma = 0;
        int iterator = 5;

        for (int i = 1; i < iterator; i++) {
            soma +=i;
        }

        System.out.println(soma);
    }
}
