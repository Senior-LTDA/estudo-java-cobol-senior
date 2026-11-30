import java.util.Scanner;

public class IdadeAproximada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int anoBase = 2026;

        System.out.print("Digite o seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o ano do seu nascimento: ");
        int ano = scanner.nextInt();

        int idadeAproximada = anoBase - ano;

        System.out.println("Seu nome é: " + nome + " e você tem aproximadamente " + idadeAproximada + " anos");
    }
}
