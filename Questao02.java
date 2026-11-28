import java.util.Scanner;

public class Questao02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int secoes = sc.nextInt();

        for (int secao = 1; secao <= secoes; secao++) {
            int n = sc.nextInt();
            double[] precos = new double[n];
            for (int i = 0; i < n; i++) precos[i] = sc.nextDouble();

            // Selection Sort
            for (int i = 0; i < n - 1; i++) {
                int menor = i;
                for (int j = i + 1; j < n; j++) {
                    if (precos[j] < precos[menor]) menor = j;
                }
                double temp = precos[i];
                precos[i] = precos[menor];
                precos[menor] = temp;
            }

            System.out.print("Precos ordenados da secao " + secao + ":");
            for (double preco : precos) System.out.printf(" %.2f", preco);
            System.out.println();
            System.out.printf("Preco mais barato da secao %d: %.2f%n", secao, precos[0]);
            System.out.printf("Preco mais caro da secao %d: %.2f%n", secao, precos[n - 1]);
        }
        sc.close();
    }
}
