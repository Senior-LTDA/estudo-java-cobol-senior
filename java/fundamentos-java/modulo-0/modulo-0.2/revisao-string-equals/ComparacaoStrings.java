public class ComparacaoStrings {
    public static void main(String[] args) {
        String modalidadeEsperada = "PIX";
        String entradaBruta = "  pix  ";
        String modalidadeNormalizada = entradaBruta.toUpperCase().strip();

        System.out.println(modalidadeNormalizada == modalidadeEsperada);
        System.out.println(modalidadeNormalizada.equals(modalidadeEsperada));
        System.out.println("pix".equals(modalidadeEsperada));
    }
}
