import java.util.Scanner;

public class Questao10 {
    public static long potenciaMultiplicacao(int x, int k) {
        if (k < 0) throw new IllegalArgumentException("Expoente deve ser nao negativo.");
        if (k == 0) return 1;
        return x * potenciaMultiplicacao(x, k - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int k = sc.nextInt();
        System.out.println(potenciaMultiplicacao(x, k));
        sc.close();
    }
}
