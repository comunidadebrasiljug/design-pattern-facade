import loja.facade.LojaFacade;

public class Main {
    public static void main(String[] args) {
        LojaFacade loja = new LojaFacade();

        loja.comprarProduto(
                "Renato Nobrega",
                "Notebook Dell",
                3500.00,
                "Rua Java, 123 - São Paulo/SP"
        );

        loja.comprarProduto(
                "Maria Silva",
                "Mouse Gamer",
                150.00,
                "Av. Spring, 456 - Rio de Janeiro/RJ"
        );
    }
}
