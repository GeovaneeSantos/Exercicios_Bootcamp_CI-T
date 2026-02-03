import java.util.Scanner;
public class Desafio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float b, h;
        System.out.print("Digite a base do retângulo: ");
        b = sc.nextFloat();
        System.out.print("\nDigite a altura do retângulo: ");
        h = sc.nextFloat();
        System.out.print("\nA área é igual a: " + b * h);
    }
}
