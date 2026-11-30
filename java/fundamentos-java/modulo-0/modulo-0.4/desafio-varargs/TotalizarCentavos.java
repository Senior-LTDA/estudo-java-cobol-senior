public class TotalizarCentavos {
    public static void main(String[] args) {
        long valorTotal = totalCentavos(100,300,600,456,333333,843423);
        long nenhumValorTotal = totalCentavos();
        long valorUnicoTotal = totalCentavos(100);

        System.out.println("Valor total em centavos: " + valorTotal);
        System.out.println("Valor total em centavos: " + nenhumValorTotal);
        System.out.println("Valor total em centavos: " + valorUnicoTotal);
    }

    public static long totalCentavos(long... centavos) {
        long valorTotalCentavos = 0;

        ////// Se não tiver nenhum centavo o retorno é zero
        if (centavos.length <= 0) {
            return valorTotalCentavos;
        }

        for(long centavo : centavos) {
            valorTotalCentavos += centavo;
        }

        return valorTotalCentavos;
    }
}
