import java.util.Scanner;

public class Questao09 {
    public static double somaInversos(int n) {
        if (n <= 0) return 0.0;
        return 1.0 / n + somaInversos(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(somaInversos(n));
        sc.close();
    }
}
