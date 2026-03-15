package dominio;

import java.util.ArrayList;

public class Carrinho {
    // passaporte e coca
    private ArrayList<Item> itens;

    public Carrinho() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        itens.add(item);
        System.out.println(item.getNome() + " Foi adicionado no carrinho!");
    }

    public void removerItem(int codigo) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getCodigo() == codigo) {
                System.out.println(itens.get(i).getNome() + " Foi removido do carrinho!");
                itens.remove(i);
            }
        }
    }

    public double calcularPreco() {
        double valor = 0;
        for (int i = 0; i < itens.size(); i++) {
            valor += itens.get(i).getPreco();
        }
        return valor;
    }

    public void imprimir() {
        System.out.println("-------- Itens dentro do carrinho --------");
        for (Item item : itens) {
            System.out.println("Nome: " +item.getNome() + ", Preço: " + item.getPreco() + ", Código: " + item.getCodigo());        
        }
        System.out.println("Total a ser pago: R$" + calcularPreco());
    }

}
