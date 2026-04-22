public class Main {
    public static void main (String[] args) {
        //valor do produto sem desconto
        double precoOriginal = 200;

        //valor com desconto
        double percentualDesconto = 10;
        double valorDesconto = (percentualDesconto / 100) * precoOriginal;
        double novoPreco = precoOriginal - valorDesconto;

        System.out.println("O valor original do produto é R$ " + precoOriginal);
        System.out.println("O valor do desconto é de R$: " + valorDesconto);
        System.out.println("o novo preço com desconto é R$ " + novoPreco);
    }
}


