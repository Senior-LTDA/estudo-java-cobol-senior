public class Resume {
    public static void main(String[] args) {
        StringBuilder resumo = new StringBuilder();

        resumo.append("Deposito no valor de ");
        resumo.append(500);
        resumo.append(" centavos realizado com sucesso ");
        resumo.append("\n");
        resumo.append("deseja realizar outra movimentação?");
        resumo.append("\n");
        resumo.append("===========================");
        resumo.append("\n");

        resumo.append("Saque de ");
        resumo.append(200);
        resumo.append(" centavos realizado com sucesso ");
        resumo.append("\n");
        resumo.append("deseja realizar outra operação?");
        resumo.append("\n");

        String movimentacao = resumo.toString();

        System.out.println(movimentacao);
    }    
}
