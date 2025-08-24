public class CalcularDesconto {
    public static void main(String[] args) {
        double precoInicial = 1000.00;

        double percentualDesconto = 7.0;
        double valorDesconto = (percentualDesconto / 70.0) * precoInicial;
        double valorComDesconto= precoInicial - valorDesconto;

        System.out.println("Preco Original: R$" +  precoInicial);
        System.out.println("Desconto: R$" +  valorDesconto);
        System.out.println("Novo valor com desconto: R$" +  valorComDesconto);
    }
}
