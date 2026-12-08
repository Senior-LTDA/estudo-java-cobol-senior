public class ConversaoWidening {
    public static void main(String[] args) {
        int valorInt = 1000; // Mantem o valor original
        long valorLong = valorInt; // converte mas mantem o valor original
        double valorDouble = valorInt; // converte para double

        System.out.println("Valor inteiro: " + valorInt);
        System.out.println("Widening para long: " + valorLong);
        System.out.println("Widening para double: " + valorDouble);
    }
}
