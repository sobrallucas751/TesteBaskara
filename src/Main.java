import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Informe o valor de A:");
        int A=scanner.nextInt();
        System.out.println("Informe o valor de B:");
        int B=scanner.nextInt();
        System.out.println("Informe o valor de C:");
        int C =scanner.nextInt();
        int delta = (B*B)- (4 * A * C);
        if (delta < 0) {
            System.out.println("O valor de delta é menor que zero e não pode ser calculado.");
        }
        if  (delta > 0) {
            double x1 = (-B + Math.sqrt(delta)) / (2 * A);
            double x2 = (-B - Math.sqrt(delta)) / (2 * A);
            System.out.println("x1 é: " +x1);
            System.out.println("x2 é: " +x2);
        }
        if  (delta == 0) {
            double x1 = -B / (2 * A);
            System.out.println("x1 é: " + x1);
        }

    }
}

