public class OverFlowCentavosNegativo {
    public static void main(String[] args) {
        int totalCentavos = Integer.MAX_VALUE - 1;

        System.out.println("Total centavos: " + totalCentavos);

        for (int i = 0; i < 2; i++) {
            totalCentavos ++;
            System.out.println("Total centavos adicionando +1: " + totalCentavos);
        }
        
    }    
}
