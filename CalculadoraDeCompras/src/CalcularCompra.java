public class CalcularCompra {
    public static void main(String[] args) {
        double precoProduto = 67.99;
        int quantidadeProduto = 5;

        double totalCompra = precoProduto * quantidadeProduto;

        String mensagem = "O valor total da compra sera de R$" + totalCompra;

        System.out.println(mensagem);
    }
}
