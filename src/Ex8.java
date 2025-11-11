import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];
        int[] dobro = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
            dobro[i] = numeros[i] * 2;
        }

        System.out.println("Número | Dobro");
        for (int i = 0; i < 5; i++) {
            System.out.println(numeros[i] + " | " + dobro[i]);
        }
    }
}

