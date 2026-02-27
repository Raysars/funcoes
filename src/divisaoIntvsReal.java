import java.util.Scanner;

public class divisaoIntvsReal {

    public static void main(String args[]){
        int divisaoint = divisaoInteira(5,20);
        System.out.println(divisaoint);

        double divisaodouble = divisaoReal(5, 4);
        System.out.println(divisaodouble);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um numero inteiro: ");
        int divisaoIntA = scanner.nextInt();

        System.out.println("Digite um número inteiro:");
        int divisaoIntB = scanner.nextInt();

        System.out.println(divisaoInteira(divisaoIntA, divisaoIntB));
    }

    public static int divisaoInteira(int a, int b){
        return (a + b - 1) / b;
    }

    public static double divisaoReal(double a, double b){
        return a/b;
    }
}
