public class LimparEspacos {
    public static void main(String[] args) {
        String nome = " Daniel Sobral ";
        String nomeLimpo = nome.strip();

        System.out.println("[" + nome + "]");
        System.out.println("[" + nomeLimpo + "]");
    }    
}
