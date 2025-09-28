package loja.facade;

import loja.subsistemas.Entrega;
import loja.subsistemas.Estoque;
import loja.subsistemas.Pagamento;

public class LojaFacade {

    private Estoque estoque;
    private Pagamento pagamento;
    private Entrega entrega;

    public LojaFacade() {
        this.estoque = new Estoque();
        this.pagamento = new Pagamento();
        this.entrega = new Entrega();
    }

    public void comprarProduto(String cliente, String produto, double valor, String endereco) {
        System.out.println("\n=== Iniciando compra ===");

        if (estoque.verificarDisponibilidade(produto)) {
            if (pagamento.processarPagamento(cliente, valor)) {
                entrega.agendarEntrega(produto, endereco);
                System.out.println("Compra concluída com sucesso!");
            } else {
                System.out.println("Falha no pagamento.");
            }
        } else {
            System.out.println("Produto indisponivel no estoque.");
        }
    }
}
