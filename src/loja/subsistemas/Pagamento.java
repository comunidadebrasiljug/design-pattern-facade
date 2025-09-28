package loja.subsistemas;

public class Pagamento {
    public boolean processarPagamento(String cliente, double valor) {
        System.out.println("Processando pagamento de R$" + valor + " para o cliente: " + cliente);
        return true; // Simula que o pagamento foi aprovado
    }
}
