import java.time.LocalDate;
import java.util.Scanner;
public class Desafio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anoNasc;
        String nome;
        LocalDate date = LocalDate.now();
        int year = date.getYear();
        System.out.print("Digite seu nome: ");
        nome = sc.nextLine();
        System.out.print("\n Digite o ano em que nasceu: ");
        anoNasc = sc.nextInt();
        System.out.println("\n Olá " + nome + " você tem " + (year - anoNasc) + " anos !");
    }
}