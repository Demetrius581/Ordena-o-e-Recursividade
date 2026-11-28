import java.util.Scanner;

public class Questao11 {
    public static long tribonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("N deve ser nao negativo.");
        long[] memoria = new long[n + 1];
        boolean[] calculado = new boolean[n + 1];
        return tribonacciRec(n, memoria, calculado);
    }

    private static long tribonacciRec(int n, long[] memoria, boolean[] calculado) {
        if (n == 0 || n == 1) return 0;
        if (n == 2) return 1;
        if (calculado[n]) return memoria[n];

        memoria[n] = tribonacciRec(n - 1, memoria, calculado)
                   + tribonacciRec(n - 2, memoria, calculado)
                   + tribonacciRec(n - 3, memoria, calculado);
        calculado[n] = true;
        return memoria[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(tribonacci(n));
        sc.close();
    }
}
