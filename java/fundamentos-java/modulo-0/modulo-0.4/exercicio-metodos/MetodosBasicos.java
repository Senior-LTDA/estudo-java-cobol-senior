public class MetodosBasicos {
    public static void main(String[] args) {
        boolean isEven;
        boolean isEven2;
        boolean isEven3;
        int theBiggerOne;
        int theBiggerOne2;
        int theBiggerOne3;
        double fahrenheitTemperature;
        double fahrenheitTemperature2;
        double fahrenheitTemperature3;

        isEven = ehPar(3);
        isEven2 = ehPar(4);
        isEven3 = ehPar(39);

        theBiggerOne = maiorDeTres(5, 10, 5);
        theBiggerOne2 = maiorDeTres(50, 50, 5);
        theBiggerOne3 = maiorDeTres(5, 51, 50);

        assert maiorDeTres(5, 10, 5) == 10 : "O resultado deve ser 10";
        assert maiorDeTres(15, 10, 5) == 15 : "O resultado deve ser 15";
        assert maiorDeTres(5, 10, 55) == 55 : "O resultado deve ser 55";
        
        fahrenheitTemperature = celsiusParaFahrenheit(18);
        fahrenheitTemperature2 = celsiusParaFahrenheit(28);
        fahrenheitTemperature3 = celsiusParaFahrenheit(68);



        System.out.println("O número é par: " + isEven);
        System.out.println("O número2 é par: " + isEven2);
        System.out.println("O número3 é par: " + isEven3);
        System.out.println("O maior número é: " + theBiggerOne);
        System.out.println("O maior número2 é: " + theBiggerOne2);
        System.out.println("O maior número3 é: " + theBiggerOne3);
        System.out.println("A temperatura em fahrenheit é: " + fahrenheitTemperature);
        System.out.println("A temperatura em fahrenheit2 é: " + fahrenheitTemperature2);
        System.out.println("A temperatura em fahrenheit3 é: " + fahrenheitTemperature3);
    }
    
    public static boolean ehPar(int number) {
        return number % 2 == 0;
    }

    public static int maiorDeTres(int number1, int number2, int number3) {
        if (number1 >= number2 && number1 >= number3) {
            return number1;
        } else if(number2 >= number1 && number2 >= number3) {
            return number2;
        } else {
            return number3;
        }
    }

    public static double celsiusParaFahrenheit(double temperature) {
        return (temperature * 1.8) + 32;
    }
}
