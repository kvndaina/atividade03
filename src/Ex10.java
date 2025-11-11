import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor1 = new int[5];
        int[] vetor2 = new int[5];
        int[] vetor3 = new int[10];

        System.out.println("Digite os 5 números do primeiro vetor:");
        for (int i = 0; i < 5; i++) {
            vetor1[i] = sc.nextInt();
        }

        System.out.println("Digite os 5 números do segundo vetor:");
        for (int i = 0; i < 5; i++) {
            vetor2[i] = sc.nextInt();
        }

        // junta os dois vetores
        for (int i = 0; i < 5; i++) {
            vetor3[i] = vetor1[i];
            vetor3[i + 5] = vetor2[i];
        }

        System.out.println("Vetor resultante:");
        for (int i = 0; i < 10; i++) {
            System.out.println(vetor3[i]);
        }
    }
}
