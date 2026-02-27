import java.util.Scanner;

public class conversaoTemperatura {
    public static void main(String args []){

        double tempC = 0;
        double tempF = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma temperatura em Celsius: ");
        tempC = celsiusParaFahrenheit(scanner.nextDouble());
        System.out.println("Temperatura formatada para Fahrenheit é:" + tempC);


        System.out.println("Digite uma temperatura em Fahrenheit: ");
        tempF = fahrenheitParaCelius(scanner.nextDouble());
        System.out.println("Temperatura formatada para Celsius é:" + tempF);

    }

    public static double celsiusParaFahrenheit (double c) {
        return 9.0/5.0 * c + 32;
    }

    public static double fahrenheitParaCelius (double f) {
        return (double) 5/9*(f-32);
    }
}




