public class SaldoAposMovimentacoes {
    public static void main(String[] args) {
        System.out.println("O saldo atual da conta é: " + accountBalance(1000, 50, 100));
        System.out.println("O saldo atual da conta é: " + accountBalance(1000, 50, 100000000));
        System.out.println("O saldo atual da conta é: " + accountBalance(1000, 50, -1));
    }

    public static int accountBalance(int openingBalance, int deposit, int withdrawal) {
        if (withdrawal > (openingBalance + deposit)) {
            return -1;
        }

        if (withdrawal < 0) {
            return -2;
        }

        return (openingBalance + deposit) - withdrawal;
    }
}