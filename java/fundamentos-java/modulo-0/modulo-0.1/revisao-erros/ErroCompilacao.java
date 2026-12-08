public class ErroCompilacao {
    public static void main(String[] args) {
        int idade = 30;

        idade = "30";

        System.out.println(idade);

//         ErroCompilacao.java:5: error: incompatible types: String cannot be converted to int
//         idade = "30";
//                 ^
//         1 error
    }
}
