import java.util.Scanner;

public class Questao12 {
    public static long pell(int n) {
        if (n < 0) throw new IllegalArgumentException("N deve ser nao negativo.");
        long[] memoria = new long[n + 1];
        boolean[] calculado = new boolean[n + 1];
        return pellRec(n, memoria, calculado);
    }

    private static long pellRec(int n, long[] memoria, boolean[] calculado) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        if (calculado[n]) return memoria[n];

        memoria[n] = 2 * pellRec(n - 1, memoria, calculado)
                   + pellRec(n - 2, memoria, calculado);
        calculado[n] = true;
        return memoria[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(pell(n));
        sc.close();
    }
}
