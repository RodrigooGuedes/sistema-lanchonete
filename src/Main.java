import dominio.Carrinho;
import dominio.Item;

public class Main {

    public static void main(String[] args) {
        Item item1 = new Item("X-Burger", 15.00, 101);
        Item item2 = new Item("Coca-Cola 350ml", 5.50, 102);
        Item item3 = new Item("Batata Frita", 7.25, 103);

        Carrinho carrinho = new Carrinho();

        carrinho.adicionarItem(item1);
        carrinho.adicionarItem(item2);
        carrinho.adicionarItem(item3);

        carrinho.removerItem(102);

        carrinho.imprimir();
    }
}