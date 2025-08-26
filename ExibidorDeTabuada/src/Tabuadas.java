import java.util.Scanner;

public class Tabuadas {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite um numero: ");
        int numero = leitura.nextInt();

        System.out.println("Tabuada do " + numero + ":");
        for (int i = 1; i <11; i++) {
            System.out.println(numero + "x" + i + "=" + (numero * i));
        }
    }
}
