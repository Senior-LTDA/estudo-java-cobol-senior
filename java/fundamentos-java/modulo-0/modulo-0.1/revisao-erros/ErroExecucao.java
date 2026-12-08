public class ErroExecucao {
    public static void main(String[] args) {
        System.out.println("média é: " + 10/0);

//          java ErroExecucao
// Exception in thread "main" java.lang.ArithmeticException: / by zero
//         at ErroExecucao.main(ErroExecucao.java:3)
    }
}
