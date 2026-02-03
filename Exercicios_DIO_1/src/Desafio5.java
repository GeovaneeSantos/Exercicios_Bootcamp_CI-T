import java.util.Scanner;
public class Desafio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int idadePessoa1, idadePessoa2;
        String nomePessoa1, nomePessoa2;
        System.out.print("Digite o nome da pessoa 1: ");
        nomePessoa1 = sc.nextLine();
        System.out.print("\nDigite o ano em que a pessoa 1 nasceu: ");
        idadePessoa1 = sc.nextInt();
        System.out.print("Digite o nome da pessoa 2: ");
        nomePessoa2 = sc.nextLine();
        System.out.print("\nDigite o ano em que a pessoa 2 nasceu: ");
        idadePessoa2 = sc.nextInt();
        System.out.print("\nA diferença de idade entre elas é de " + (idadePessoa1 - idadePessoa2) + " anos !");

    }
}
