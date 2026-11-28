import java.util.Scanner;

public class Questao08 {
    public static int somaAteN(int n) {
        if (n <= 0) return 0;
        return n + somaAteN(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(somaAteN(n));
        sc.close();
    }
}
