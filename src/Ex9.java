import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Números positivos:");
        for (int i = 0; i < 10; i++) {
            if (numeros[i] > 0)
                System.out.println(numeros[i]);
        }
    }
}
