import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o nome do " + (i + 1) + "º aluno: ");
            nomes[i] = sc.nextLine();
        }

        System.out.print("Digite um nome para buscar: ");
        String busca = sc.nextLine();

        boolean encontrado = false;
        for (int i = 0; i < 10; i++) {
            if (nomes[i].equalsIgnoreCase(busca)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado)
            System.out.println("O nome está na lista!");
        else
            System.out.println("O nome NÃO está na lista!");
    }
}
