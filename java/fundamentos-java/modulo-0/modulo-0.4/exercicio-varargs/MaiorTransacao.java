public class MaiorTransacao {
    public static void main(String[] args) {
        int maiorNumero = maiorValor(4,56,8,3,77,90,2,1);
        int maiorNumero2 = maiorValor(4,100,77,90,2,100);
        int maiorNumero3 = maiorValor(1);
        int testeNegativos = maiorValor(-2,-1,-3);

        System.out.println("O maior valor da transação é: " + maiorNumero);
        System.out.println("O maior valor da transação é: " + maiorNumero2);
        System.out.println("O maior valor da transação é: " + maiorNumero3);
        System.out.println("O maior valor da transação é: " + testeNegativos);
    }

    public static int maiorValor(int... valores) {
        // O método tem que ser chamado com pelomenos 1 valor
        if (valores.length <= 0) {
            System.out.println("Chamda inválida, você precisa passar um argumento. O retorno será zero mas é um retorno inválido");
            return 0;
        }
        
        int maiorvalor = valores[0];
        
        if (valores.length == 1) {
            return maiorvalor = valores[0];
        }
        
        for(int i = 0; i < valores.length; i++) {
            if ((i + 1) < valores.length) {
                if (valores[i] >= valores[i+1] && valores[i] >= maiorvalor) {
                   maiorvalor = valores[i];
                } else if (valores[i+1] >= valores[i] && valores[i+1] >= maiorvalor) {
                    maiorvalor = valores[i+1];
                }
            }
        }

        return maiorvalor;
    }
}
