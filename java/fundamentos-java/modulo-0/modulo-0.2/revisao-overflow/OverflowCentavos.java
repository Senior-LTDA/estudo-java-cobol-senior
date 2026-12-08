public class OverflowCentavos {
    public static void main(String[] args) {
        int totalCentavos = Integer.MAX_VALUE;
        int totalMaisUm = totalCentavos + 1;

        System.out.println("Total centavos: " + totalCentavos);
        System.out.println("Total centavos + 1: " + totalMaisUm);
    }    
}
