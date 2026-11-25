public class ValidarSaque {
    public static void main(String[] args) {
        boolean accountIsActive = true;
        int accountBalance = 1000;
        int withdraw = 100000;
        boolean withdrawIsNotValid = withdraw > accountBalance || withdraw == 0 || withdraw < 0;

        if (!accountIsActive || withdrawIsNotValid) {
            System.out.println("Saque recusado");
        } else {
            System.out.println("Saque permitido");
        }
    }
}
