public class DesafioConversaoWidening {
    public static void main(String[] args) {
        int centavos = 100;

        // A chamada é retornada sem cast porque os tipos primitivos são compatíveis
        System.out.println("Valor retornado: " + retornaLong(centavos));
    }   
    
    public static long retornaLong(long numero) {
        return numero;
    }
}
