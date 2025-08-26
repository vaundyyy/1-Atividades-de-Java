import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int escolha = 0;

        while (escolha !=3) {
            System.out.println("-----Menu-----");
            System.out.println("1. Calcular area do quadrado");
            System.out.println("2. Calcular area do circulo");
            System.out.println("3. Sair");
            System.out.println("Escolha uma opcao: ");
            escolha = input.nextInt();

            if (escolha == 1) {
                System.out.println("Digite o valor do quadrado: ");
                double lado = input.nextDouble();
                double areaQuadrado = lado * lado;
                System.out.println("Area do quadrado: " + areaQuadrado);
            } else if (escolha == 2) {
                System.out.println("Digite o valor do circulo: ");
                double raio = input.nextDouble();
                double areaCirculo = raio * raio;
                System.out.println("Area do Circulo: " + areaCirculo);
            } else if (escolha == 3) {
                System.out.println("Programa finalizado");
            } else {
                System.out.println("Opcao invalida. Tente novamente");
            }
        }
    }
}
