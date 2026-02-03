import java.util.Scanner;
public class Desafio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        float l;
        System.out.print("Digite o tamanho do lado: ");
        l = sc.nextFloat();
        System.out.println("\n O valor da área é igual a " + l * l);
    }
}
